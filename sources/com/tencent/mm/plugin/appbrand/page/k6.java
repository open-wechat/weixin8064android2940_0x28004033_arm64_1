package com.tencent.mm.plugin.appbrand.page;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class k6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f81714d;

    public k6(p5 p5Var) {
        this.f81714d = p5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 p5Var = this.f81714d;
        rd1.b bVar = (rd1.b) p5Var.X.a(p5Var.getF139119d(), rd1.b.class);
        p5Var.H = bVar;
        bVar.getActionView().setId(p5Var.f81886z);
        p5Var.H.setBackButtonClickListener(new l6(p5Var));
        p5Var.H.setCloseButtonClickListener(new m6(p5Var));
        rd1.b bVar2 = p5Var.H;
        bVar2.E.add(new n6(p5Var));
        bVar2.h(com.tencent.mm.plugin.appbrand.utils.d.f85163e.isEnable(), bVar2.getMainTitle());
        p5Var.H.setOptionButtonClickListener(new r6(p5Var));
        rd1.l lVar = (rd1.l) p5Var.X.a(p5Var.getF139119d(), rd1.l.class);
        p5Var.G = lVar;
        lVar.setId(R.id.f39824w9);
        p5Var.G.setActuallyVisible(false);
        p5Var.G.setDeferStatusBarHeightChange(false);
        p5Var.G.addView(p5Var.H, new ViewGroup.LayoutParams(-1, -2));
        p5Var.x(p5Var.G);
        p5Var.A(p5Var.H);
        p5Var.x(p5Var.H);
        p5Var.G.G(p5Var.getF139119d());
        p5Var.F.addView(p5Var.G, -1, new ViewGroup.LayoutParams(-1, -2));
        p5Var.Y0().q(p5Var.H);
        if (p5Var.H.getParent() != p5Var.G) {
            throw new IllegalAccessError("You should not modify actionbar's view hierarchy");
        }
    }
}
