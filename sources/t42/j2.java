package t42;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;
import wq4.as;

/* loaded from: classes2.dex */
public final class j2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k2 f361005d;

    /* renamed from: e */
    public final /* synthetic */ y42.l0 f361006e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f361007f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f361008g;

    /* renamed from: h */
    public final /* synthetic */ View f361009h;

    /* renamed from: i */
    public final /* synthetic */ String f361010i;

    public j2(k2 k2Var, y42.l0 l0Var, BaseFinderFeed baseFinderFeed, c75.s0 s0Var, View view, String str) {
        this.f361005d = k2Var;
        this.f361006e = l0Var;
        this.f361007f = baseFinderFeed;
        this.f361008g = s0Var;
        this.f361009h = view;
        this.f361010i = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, Resources.NotFoundException {
        k2 k2Var = this.f361005d;
        y42.l0 l0Var = k2Var.f12658g;
        y42.l0 l0Var2 = this.f361006e;
        y42.l0 l0Var3 = l0Var == null ? l0Var2 : l0Var;
        k2Var.J(this.f361007f, this.f361008g, this.f361009h, l0Var3, this.f361010i, k2Var.O(l0Var3), true);
        z7 z7Var = l0Var2.f429606J;
        if (z7Var != null) {
            z7Var.f361406c = 2;
        }
        k2 k2Var2 = this.f361005d;
        as asVarM = k2Var2.M(l0Var3);
        as asVarO = k2Var2.O(l0Var3);
        View view = this.f361009h;
        k2Var2.H(view, asVarM, asVarO);
        k2Var2.V(this.f361008g, view, l0Var3, "tryDelayExpand");
        y42.u2 u2Var = k2Var2.f12662n;
        y42.b bVar = u2Var instanceof y42.b ? (y42.b) u2Var : null;
        if (bVar == null || l0Var3.f429633w != 0 || bVar.f429481n <= 0) {
            return;
        }
        l0Var3.f429633w = (int) Math.abs((SystemClock.uptimeMillis() - bVar.f429481n) / 1000);
    }
}
