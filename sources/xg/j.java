package xg;

import dh.t0;

/* loaded from: classes11.dex */
public class j implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f423288a;

    public j(t tVar, u uVar) {
        this.f423288a = uVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        yg.v vVarK = ((yg.w) obj).k(0L);
        u uVar = this.f423288a;
        uVar.c("run_time");
        uVar.h("time", (((Long) vVarK.f436508d.f436542a).longValue() / 60000) + "(min)");
        uVar.h("fg", String.valueOf(vVarK.f436509e.f436542a));
        uVar.h("bg", String.valueOf(vVarK.f436510f.f436542a));
        uVar.h("fgSrv", String.valueOf(vVarK.f436511g.f436542a));
        uVar.h("float", String.valueOf(vVarK.f436512h.f436542a));
    }
}
