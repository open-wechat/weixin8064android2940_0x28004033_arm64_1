package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;

/* loaded from: classes6.dex */
final class ce implements com.tencent.mm.ipcinvoker.j {
    private ce() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        dm.j jVar;
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt("appType", 0);
        int i17 = bundle.getInt("fileType", 0);
        String key = bundle.getString("fileKey", "");
        String string = bundle.getString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "");
        if (bundle.getBoolean("isCancel")) {
            if (CdnLogic.cancelUploadTaskWithResult(key, new CdnLogic.C2CUploadResult()) == 0) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("ret", 3);
                rVar.a(bundle2);
                HashMap map = f21.f.f225712a;
                kotlin.jvm.internal.o.g(key, "key");
                HashMap map2 = f21.f.f225712a;
                dm.l lVar = (dm.l) map2.get(key);
                if (lVar != null && (jVar = lVar.f214949f) != null) {
                    dm.f fVar = new dm.f();
                    fVar.field_finishedLength = lVar.f214963r1;
                    dm.g gVar = new dm.g();
                    gVar.field_retCode = -10008;
                    jVar.N5(key, 0, fVar, gVar, false);
                }
                map2.remove(key);
                return;
            }
            return;
        }
        byte[] byteArray = TextUtils.isEmpty(bundle.getString("fileDataKey", "")) ? bundle.getByteArray("fileData") : v31.b.f377998a.a(bundle.getString("fileDataKey"), true);
        String string2 = bundle.getString("thumbFilePath", "");
        byte[] byteArray2 = TextUtils.isEmpty(bundle.getString("thumbFileDataKey", "")) ? bundle.getByteArray("thumbFileData") : v31.b.f377998a.a(bundle.getString("thumbFileDataKey"), true);
        boolean z16 = bundle.getBoolean("isStorageMode", true);
        bundle.getInt("snsUploadVersion", 1);
        dm.l lVar2 = new dm.l();
        lVar2.f214947d = "task_JsApiUploadToCommonCDN";
        lVar2.field_fileType = i17;
        lVar2.field_bzScene = 2;
        lVar2.field_appType = i16;
        lVar2.field_mediaId = key;
        lVar2.field_fullpath = string;
        lVar2.field_thumbpath = string2;
        lVar2.field_needStorage = z16;
        if (byteArray != null) {
            lVar2.f214954m = byteArray;
        }
        if (byteArray2 != null) {
            lVar2.f214956o = byteArray2;
        }
        lVar2.f214949f = new be(this, rVar);
        if (!((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar2)) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("ret", 2);
            rVar.a(bundle3);
        } else {
            HashMap map3 = f21.f.f225712a;
            String field_mediaId = lVar2.field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            map3.put(field_mediaId, lVar2);
        }
    }
}
