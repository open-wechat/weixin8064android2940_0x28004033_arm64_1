package g32;

import wq4.kd;
import wq4.oh5;
import wq4.sa;
import wq4.ta;

/* loaded from: classes2.dex */
public final class a extends qp2.j {

    /* renamed from: t */
    public final String f235355t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(long j16, long j17, com.tencent.mm.protobuf.g liveCookies, String comment_msg, String finderUsername) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(liveCookies, "liveCookies");
        kotlin.jvm.internal.o.g(comment_msg, "comment_msg");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        this.f235355t = "Finder.CgiAudienceSendCommentToReserveGame";
        sa saVar = new sa();
        saVar.set(1, i4.f235504a.a(4226));
        saVar.set(3, Long.valueOf(j16));
        saVar.set(4, Long.valueOf(j17));
        saVar.set(6, liveCookies);
        saVar.set(5, comment_msg);
        saVar.set(2, finderUsername);
        saVar.set(7, 2);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = saVar;
        ta taVar = new ta();
        taVar.set(0, new kd());
        kd kdVar = (kd) taVar.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = taVar;
        lVar.f66576c = "/cgi-bin/micromsg-bin/audiencesendcommenttoreservegame";
        lVar.f66577d = 4226;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiAudienceSendCommentToReserveGame", "init feedId:" + j16 + ", liveId:" + j17 + ", comment_msg:" + comment_msg + ", liveCookies size:" + liveCookies.f181696a.length, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ta resp = (ta) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235355t, "ljd [onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
