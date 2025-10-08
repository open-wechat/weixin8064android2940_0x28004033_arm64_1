package to2;

import com.tencent.mm.storage.y2;

/* loaded from: classes2.dex */
public final class h1 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a */
    public final /* synthetic */ o1 f366243a;

    public h1(o1 o1Var) {
        this.f366243a = o1Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        o1 o1Var = this.f366243a;
        o1Var.getClass();
        o1Var.f366320h = rg0.j1.u().d().r(y2.USERINFO_FINDER_SYNC_RED_DOT_SESSION_REPORT_SWITCH_INT, 0) > 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", "enter foreground isEnable=" + o1Var.f366320h, null);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", "exit foreground isEnable=" + this.f366243a.f366320h, null);
    }
}
