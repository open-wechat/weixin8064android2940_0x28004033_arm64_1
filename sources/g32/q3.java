package g32;

import android.content.Context;
import wq4.at2;
import wq4.kd;
import wq4.oh5;
import wq4.zs2;
import wq4.zt0;

/* loaded from: classes7.dex */
public final class q3 extends qp2.j {

    /* renamed from: t */
    public final String f235656t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(String wxUsername, int i16, String posterFinderusername, int i17, String str, zt0 zt0Var) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(wxUsername, "wxUsername");
        kotlin.jvm.internal.o.g(posterFinderusername, "posterFinderusername");
        this.f235656t = "Finder.CgiFinderUserPagePreview";
        zs2 zs2Var = new zs2();
        zs2Var.set(1, i4.f235504a.b(6611, this.f338750n));
        zs2Var.set(2, wxUsername);
        zs2Var.set(3, Integer.valueOf(i16));
        zs2Var.set(6, posterFinderusername);
        zs2Var.set(5, Integer.valueOf(i17));
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        zs2Var.set(4, np2.c.e(context));
        zs2Var.set(7, str);
        zs2Var.set(8, zt0Var);
        A(zs2Var);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderUserPagePreview", "init wxUsername " + wxUsername + "\uff0c " + posterFinderusername + ", scene: " + i17, null);
    }

    public final void A(com.tencent.mm.protobuf.f fVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = fVar;
        at2 at2Var = new at2();
        at2Var.set(0, new kd());
        kd kdVar = (kd) at2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = at2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderuserpagepreview";
        lVar.f66577d = 6611;
        k(lVar.a());
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357892f;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        at2 resp = (at2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235656t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }

    public /* synthetic */ q3(String str, int i16, String str2, int i17, String str3, zt0 zt0Var, int i18, kotlin.jvm.internal.i iVar) {
        this(str, i16, str2, (i18 & 8) != 0 ? 0 : i17, (i18 & 16) != 0 ? null : str3, (i18 & 32) != 0 ? null : zt0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(String username, int i16) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(username, "username");
        this.f235656t = "Finder.CgiFinderUserPagePreview";
        zs2 zs2Var = new zs2();
        zs2Var.set(1, i4.f235504a.b(6611, this.f338750n));
        zs2Var.set(5, Integer.valueOf(i16));
        zs2Var.set(4, username);
        A(zs2Var);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderUserPagePreview", "scene: " + i16, null);
    }
}
