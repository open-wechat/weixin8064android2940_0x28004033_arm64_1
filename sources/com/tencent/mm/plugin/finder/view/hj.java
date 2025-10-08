package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class hj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ij f124321d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj(ij ijVar) {
        super(0);
        this.f124321d = ijVar;
    }

    @Override // di5.a
    public Object invoke() {
        ij ijVar = this.f124321d;
        com.tencent.mm.ui.widget.dialog.x3 x3Var = new com.tencent.mm.ui.widget.dialog.x3(ijVar.f124360a, R.style.f49603xn);
        Context context = ijVar.f124360a;
        x3Var.setContentView(ijVar.f124362c, new FrameLayout.LayoutParams(context.getResources().getConfiguration().orientation == 2 ? com.tencent.mm.ui.qg.a(context).f196355b : com.tencent.mm.ui.qg.a(context).f196354a, -2));
        return x3Var;
    }
}
