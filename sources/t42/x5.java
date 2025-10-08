package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class x5 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f361369a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b52.h f361370b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f361371c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f361373e;

    public x5(y42.l0 l0Var, b52.h hVar, String str, c75.s0 s0Var, long j16) {
        this.f361369a = l0Var;
        this.f361370b = hVar;
        this.f361371c = str;
        this.f361372d = s0Var;
        this.f361373e = j16;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f361373e;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (j16 == -1 && j17 == -1) {
            return;
        }
        y42.l0 l0Var = this.f361369a;
        y42.k0 k0Var = l0Var.f429618h;
        boolean z17 = true;
        boolean z18 = (k0Var == null || k0Var.a()) ? false : true;
        b52.h hVar = this.f361370b;
        if (!z18) {
            String wording = l0Var.f429607a.getWording();
            if (wording != null && wording.length() != 0) {
                z17 = false;
            }
            if (z17 && !hVar.l(l0Var)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", "[onViewExposed] isExposed=" + z16 + ", jumper info is invalid, feedId=" + this.f361371c, null);
                return;
            }
        }
        hVar.t(z16, this.f361372d, view, l0Var);
    }
}
