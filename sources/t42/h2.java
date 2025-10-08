package t42;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import wq4.pt4;

/* loaded from: classes2.dex */
public final class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f360957d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f360958e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f360959f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f360960g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f360961h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f360962i;

    public h2(i2 i2Var, BaseFinderFeed baseFinderFeed, c75.s0 s0Var, View view, y42.l0 l0Var, String str) {
        this.f360957d = i2Var;
        this.f360958e = baseFinderFeed;
        this.f360959f = s0Var;
        this.f360960g = view;
        this.f360961h = l0Var;
        this.f360962i = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i2 i2Var = this.f360957d;
        BaseFinderFeed baseFinderFeed = this.f360958e;
        c75.s0 s0Var = this.f360959f;
        View view = this.f360960g;
        y42.l0 l0Var = this.f360961h;
        i2Var.H(baseFinderFeed, s0Var, view, l0Var, this.f360962i, i2Var.L(l0Var), true);
        i2 i2Var2 = this.f360957d;
        y42.l0 l0Var2 = this.f360961h;
        pt4 pt4VarO = i2Var2.O(l0Var2);
        pt4 pt4VarL = i2Var2.L(l0Var2);
        View view2 = this.f360960g;
        i2Var2.F(view2, pt4VarO, pt4VarL);
        i2Var2.X(this.f360959f, view2, "tryDelayExpand");
        y42.u2 u2Var = i2Var2.f12662n;
        y42.b bVar = u2Var instanceof y42.b ? (y42.b) u2Var : null;
        if (bVar == null || l0Var2.f429633w != 0 || bVar.f429481n <= 0) {
            return;
        }
        l0Var2.f429633w = (int) Math.abs((SystemClock.uptimeMillis() - bVar.f429481n) / 1000);
    }
}
