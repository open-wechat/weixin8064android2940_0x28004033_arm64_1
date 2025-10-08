package com.tencent.mm.plugin.lite.jsapi.comms;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class q5 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ r5 f135160d;

    public q5(r5 r5Var) {
        this.f135160d = r5Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String key, int i16, dm.f fVar, dm.g gVar, boolean z16) throws JSONException {
        if (fVar != null) {
            long j16 = fVar.field_finishedLength;
            HashMap map = s03.a.f351338a;
            kotlin.jvm.internal.o.g(key, "key");
            dm.l lVar = (dm.l) s03.a.f351338a.get(key);
            if (lVar != null) {
                lVar.f214963r1 = j16;
            }
        }
        r5 r5Var = this.f135160d;
        if (gVar != null) {
            int i17 = gVar.field_retCode;
            if (i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("UploadToCommonCDN", "cdn upload failed, retCode:%d sceneResult[%s]", Integer.valueOf(i17), gVar);
                if (gVar.field_retCode != -10008 || fVar == null) {
                    r5Var.f134947f.a("fail:cdn com upload error");
                } else {
                    r5Var.f134947f.a("fail:cancel cdn com upload cancel: " + fVar.field_finishedLength);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("UploadToCommonCDN", "cdn upload success, media id : %s  file url=%s   thumb url=%s", key, gVar.field_fileUrl, gVar.field_thumbUrl);
                HashMap map2 = new HashMap();
                map2.put("fileUrl", gVar.field_fileUrl);
                map2.put("thumbUrl", gVar.field_thumbUrl);
                r5Var.f134947f.c(map2);
            }
            HashMap map3 = s03.a.f351338a;
            kotlin.jvm.internal.o.g(key, "key");
            s03.a.f351338a.remove(key);
        }
        if (i16 == 0) {
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("UploadToCommonCDN", "cdn upload failed, startRet : %d", Integer.valueOf(i16));
        r5Var.f134947f.a("fail:cdn com call error");
        HashMap map4 = s03.a.f351338a;
        kotlin.jvm.internal.o.g(key, "key");
        s03.a.f351338a.remove(key);
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
