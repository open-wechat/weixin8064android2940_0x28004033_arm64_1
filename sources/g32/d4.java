package g32;

import wq4.a94;
import wq4.al2;
import wq4.w84;
import wq4.z84;

/* loaded from: classes2.dex */
public final class d4 extends qp2.j {

    /* renamed from: t */
    public final long f235422t;

    public /* synthetic */ d4(long j16, String str, String str2, int i16, al2 al2Var, int i17, kotlin.jvm.internal.i iVar) {
        this(j16, str, str2, (i17 & 8) != 0 ? 0 : i16, al2Var);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        a94 resp = (a94) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(long j16, String username, String videoNonceId, int i16, al2 al2Var) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(videoNonceId, "videoNonceId");
        this.f235422t = j16;
        z84 z84Var = new z84();
        w84 w84Var = new w84();
        w84Var.set(0, Integer.valueOf(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_USER_VERSION_INT_SYNC, 0)));
        if (al2Var != null) {
            w84Var.set(1, Integer.valueOf(al2Var.getInteger(5)));
        }
        z84Var.set(1, w84Var);
        z84Var.set(2, Long.valueOf(j16));
        z84Var.set(3, username);
        z84Var.set(4, videoNonceId);
        z84Var.set(6, Integer.valueOf(i16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/megavideodetail";
        lVar.f66577d = 4195;
        lVar.f66574a = z84Var;
        lVar.f66575b = new a94();
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("CgiMegaVideoGetDetail", "videoId " + j16 + " username " + username, null);
    }
}
