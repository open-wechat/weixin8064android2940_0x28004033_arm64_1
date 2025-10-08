package t42;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;
import wq4.as;

/* loaded from: classes2.dex */
public final class f2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g2 f360906d;

    /* renamed from: e */
    public final /* synthetic */ y42.l0 f360907e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f360908f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f360909g;

    /* renamed from: h */
    public final /* synthetic */ View f360910h;

    /* renamed from: i */
    public final /* synthetic */ String f360911i;

    public f2(g2 g2Var, y42.l0 l0Var, BaseFinderFeed baseFinderFeed, c75.s0 s0Var, View view, String str) {
        this.f360906d = g2Var;
        this.f360907e = l0Var;
        this.f360908f = baseFinderFeed;
        this.f360909g = s0Var;
        this.f360910h = view;
        this.f360911i = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, Resources.NotFoundException {
        g2 g2Var = this.f360906d;
        y42.l0 l0Var = g2Var.f12658g;
        if (l0Var == null) {
            l0Var = this.f360907e;
        }
        y42.l0 l0Var2 = l0Var;
        g2Var.I(this.f360908f, this.f360909g, this.f360910h, l0Var2, this.f360911i, g2Var.L(l0Var2), true);
        g2 g2Var2 = this.f360906d;
        as asVarP = g2Var2.P(l0Var2);
        as asVarL = g2Var2.L(l0Var2);
        View view = this.f360910h;
        g2Var2.G(view, asVarP, asVarL);
        g2Var2.V(this.f360909g, view, l0Var2, "tryDelayExpand");
        y42.u2 u2Var = g2Var2.f12662n;
        y42.b bVar = u2Var instanceof y42.b ? (y42.b) u2Var : null;
        if (bVar == null || l0Var2.f429633w != 0 || bVar.f429481n <= 0) {
            return;
        }
        l0Var2.f429633w = (int) Math.abs((SystemClock.uptimeMillis() - bVar.f429481n) / 1000);
    }
}
