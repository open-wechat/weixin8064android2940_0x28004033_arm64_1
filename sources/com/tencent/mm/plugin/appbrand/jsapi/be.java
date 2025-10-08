package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class be implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f75394d;

    public be(ce ceVar, com.tencent.mm.ipcinvoker.r rVar) {
        this.f75394d = rVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String key, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        Bundle bundle;
        if (fVar != null) {
            long j16 = fVar.field_finishedLength;
            HashMap map = f21.f.f225712a;
            kotlin.jvm.internal.o.g(key, "key");
            dm.l lVar = (dm.l) f21.f.f225712a.get(key);
            if (lVar != null) {
                lVar.f214963r1 = j16;
            }
        }
        com.tencent.mm.ipcinvoker.r rVar = this.f75394d;
        if (gVar != null) {
            int i17 = gVar.field_retCode;
            if (i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadToCommonCDN", "cdn upload failed, retCode:%d sceneResult[%s]", Integer.valueOf(i17), gVar);
                if (gVar.field_retCode == -10008) {
                    bundle = new Bundle();
                    bundle.putInt("ret", 4);
                    bundle.putLong("progress", fVar.field_finishedLength);
                } else {
                    bundle = new Bundle();
                    bundle.putInt("ret", 1);
                }
                rVar.a(bundle);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadToCommonCDN", "cdn upload success, media id : %s  file url=%s   thumb url=%s", key, gVar.field_fileUrl, gVar.field_thumbUrl);
                Bundle bundle2 = new Bundle();
                bundle2.putInt("ret", 0);
                bundle2.putString("fileUrl", gVar.field_fileUrl);
                bundle2.putString("thumbUrl", gVar.field_thumbUrl);
                rVar.a(bundle2);
            }
            HashMap map2 = f21.f.f225712a;
            kotlin.jvm.internal.o.g(key, "key");
            f21.f.f225712a.remove(key);
        }
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadToCommonCDN", "cdn upload failed, startRet : %d", Integer.valueOf(i16));
            Bundle bundle3 = new Bundle();
            bundle3.putInt("ret", 1);
            rVar.a(bundle3);
            HashMap map3 = f21.f.f225712a;
            kotlin.jvm.internal.o.g(key, "key");
            f21.f.f225712a.remove(key);
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
