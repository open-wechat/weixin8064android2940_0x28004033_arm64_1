package com.tencent.mm.modelavatar;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;

/* loaded from: classes9.dex */
public final class o0 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ rt.i0 f66398d;

    /* renamed from: e */
    public final /* synthetic */ p0 f66399e;

    public o0(rt.i0 i0Var, p0 p0Var) {
        this.f66398d = i0Var;
        this.f66399e = p0Var;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        if (i16 == -21005) {
            return 0;
        }
        rt.i0 i0Var = this.f66398d;
        if (gVar == null || gVar.field_retCode != 0) {
            if (gVar != null && gVar.field_retCode != 0) {
                m2.j("MicroMsg.KidsWatch.KidsWatchHeadImageUploader", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", mediaId, Integer.valueOf(i16), fVar, gVar);
                i0Var.j(3, -1, "doScene failed");
                return 0;
            }
            if (i16 != 0) {
                m2.j("MicroMsg.KidsWatch.KidsWatchHeadImageUploader", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", mediaId, Integer.valueOf(i16), fVar, gVar);
                i0Var.j(3, -1, "doScene failed");
            }
            return 0;
        }
        m2.j("MicroMsg.KidsWatch.KidsWatchHeadImageUploader", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s], aesKey:" + gVar.field_aesKey, mediaId, Integer.valueOf(i16), fVar, gVar);
        String field_fileId = gVar.field_fileId;
        kotlin.jvm.internal.o.f(field_fileId, "field_fileId");
        String field_aesKey = gVar.field_aesKey;
        kotlin.jvm.internal.o.f(field_aesKey, "field_aesKey");
        i0Var.X(field_fileId, field_aesKey);
        m2.j("MicroMsg.KidsWatch.KidsWatchHeadImageUploader", "uploadsns cdndone pass: " + (System.currentTimeMillis() - this.f66399e.f66406c) + ' ' + gVar.field_filemd5, null);
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(inbuf, "inbuf");
        return null;
    }
}
