package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import kotlin.Result;

/* loaded from: classes10.dex */
public final class x1 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f200661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f200662e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f200663f;

    public x1(String str, kotlinx.coroutines.q qVar, String str2) {
        this.f200661d = str;
        this.f200662e = qVar;
        this.f200663f = str2;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        z1 z1Var = z1.f200684a;
        StringBuilder sb6 = new StringBuilder("cdncallback, mediaId:");
        sb6.append(mediaId);
        sb6.append(", startRet:");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(gVar != null ? Integer.valueOf(gVar.field_retCode) : null);
        m2.j("MicroMsg.WalletPagDownloader", sb6.toString(), null);
        if (gVar == null) {
            return 0;
        }
        int i17 = gVar.field_retCode;
        String str = this.f200663f;
        kotlinx.coroutines.q qVar = this.f200662e;
        if (i17 == 0) {
            String str2 = this.f200661d;
            if (w6.k(str2)) {
                m2.j("MicroMsg.WalletPagDownloader", "success download\uff1a".concat(mediaId), null);
                Result.Companion companion = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(new r1(str2)));
            } else {
                m2.j("MicroMsg.WalletPagDownloader", "failed download\uff1afile not Exist", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, str, 3);
                Result.Companion companion2 = Result.INSTANCE;
                z1 z1Var2 = z1.f200684a;
                qVar.resumeWith(Result.m311constructorimpl(new q1(10002)));
            }
        } else {
            m2.j("MicroMsg.WalletPagDownloader", "failed download, " + gVar.field_retCode, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, str, 3);
            Result.Companion companion3 = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(new q1(gVar.field_retCode)));
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(inbuf, "inbuf");
        return new byte[0];
    }
}
