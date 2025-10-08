package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f107380d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(l3 l3Var) {
        super(2);
        this.f107380d = l3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        Integer num = (Integer) obj;
        String str = (String) obj2;
        l3 l3Var = this.f107380d;
        if (num != null && num.intValue() == 0) {
            String string = l3Var.f3734d.getContext().getResources().getString(R.string.nn9);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            Context context = l3Var.f3734d.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = string;
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
            l3.w1(l3Var, 7);
        } else {
            if (str == null || str.length() == 0) {
                String string2 = l3Var.f3734d.getContext().getResources().getString(R.string.nn7);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                Context context2 = l3Var.f3734d.getContext();
                int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context2);
                b4Var2.f198353c = string2;
                b4Var2.c();
            }
        }
        return oh5.f0.f319900a;
    }
}
