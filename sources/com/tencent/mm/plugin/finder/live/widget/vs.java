package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.R;
import wq4.aj1;

/* loaded from: classes.dex */
public final class vs extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zs f113469d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs(zs zsVar) {
        super(1);
        this.f113469d = zsVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        aj1 it = (aj1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f113469d.f198375d;
        View viewFindViewById = (v1Var != null ? v1Var.C : null).findViewById(R.id.exd);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        new vd(viewFindViewById, null, null, null, 14, null).c(7, it, 0, us.f113344d);
        return oh5.f0.f319900a;
    }
}
