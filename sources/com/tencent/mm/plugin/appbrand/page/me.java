package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class me extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f81791d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f81792e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(f3 f3Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        super(1);
        this.f81791d = f3Var;
        this.f81792e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            View view = this.f81791d.f81377g;
            if (view instanceof AppBrandMenuHeader) {
                AppBrandMenuHeader appBrandMenuHeader = (AppBrandMenuHeader) view;
                appBrandMenuHeader.f81294e.findViewById(R.id.jgp).setPadding(appBrandMenuHeader.f81294e.getPaddingLeft(), appBrandMenuHeader.f81294e.getPaddingTop(), appBrandMenuHeader.f81294e.getPaddingRight(), 0);
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f81792e;
            if (i1Var.M.size() > 0 && i1Var.f198478u1 == null) {
                i1Var.g();
                i1Var.b(0);
            }
        }
        return oh5.f0.f319900a;
    }
}
