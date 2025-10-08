package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.KeyEvent;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes2.dex */
public final class a6 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e32.b f125709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e32.c f125710e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ uo.a f125711f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f125712g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f125713h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e32.l0 f125714i;

    public a6(e32.b bVar, e32.c cVar, uo.a aVar, c75.s0 s0Var, FinderBulletUIC finderBulletUIC, e32.l0 l0Var) {
        this.f125709d = bVar;
        this.f125710e = cVar;
        this.f125711f = aVar;
        this.f125712g = s0Var;
        this.f125713h = finderBulletUIC;
        this.f125714i = l0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        e32.b bVar = this.f125709d;
        this.f125710e.f218146a.getInteger(6);
        bVar.f218137d.setBackground(null);
        this.f125711f.f374546x = true;
        KeyEvent.Callback callbackN = (FinderFullSeekBarLayout) this.f125712g.n(R.id.ghd);
        if (callbackN == null) {
            callbackN = this.f125712g.n(R.id.frt);
        }
        if (callbackN != null) {
            ((xm2.n9) callbackN).v("exitBulletInput");
        }
        FinderBulletUIC finderBulletUIC = this.f125713h;
        w5 w5Var = FinderBulletUIC.B;
        finderBulletUIC.U3(false);
        this.f125709d.g(this.f125710e);
        this.f125714i.c().d(this.f125711f, this.f125709d);
    }
}
