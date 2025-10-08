package com.tencent.mm.plugin.finder.activity.uic;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.qa;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import md2.k4;

/* loaded from: classes.dex */
public final class b1 implements com.tencent.mm.ui.widget.picker.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f96347a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f96348b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ oh5.l f96349c;

    public b1(com.tencent.mm.ui.widget.picker.b0 b0Var, c1 c1Var, oh5.l lVar) {
        this.f96347a = b0Var;
        this.f96348b = c1Var;
        this.f96349c = lVar;
    }

    @Override // com.tencent.mm.ui.widget.picker.y
    public final void a(boolean z16, Object obj, Object obj2, Object obj3) {
        this.f96347a.d();
        if (z16) {
            oh5.l lVar = this.f96349c;
            List list = (List) lVar.f319907d;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.CharSequence");
            int iA0 = ph5.n0.a0(list, (CharSequence) obj);
            c1 c1Var = this.f96348b;
            c1Var.f96371y = iA0;
            Object obj4 = ((ArrayList) lVar.f319908e).get(c1Var.f96371y);
            kotlin.jvm.internal.o.f(obj4, "get(...)");
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.CharSequence");
            c1Var.f96372z = ((List) obj4).indexOf((CharSequence) obj2);
            ((f12.a1) ((qa) bv4.n0.c(qa.class))).getClass();
            Date date = new Date(k4.f304092a.P0());
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(5, calendar.get(5) + c1Var.f96371y);
            calendar.set(11, (24 - ((List) ((ArrayList) lVar.f319908e).get(c1Var.f96371y)).size()) + c1Var.f96372z);
            calendar.set(12, 0);
            calendar.set(13, 0);
            m2.j("FinderActivityPostUIC", "chosen time:" + calendar.getTime() + ",timeInMills:" + calendar.getTimeInMillis(), null);
            c1Var.f96369w = calendar.getTimeInMillis() / ((long) 1000);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(obj);
            sb6.append(' ');
            sb6.append(obj2);
            c1Var.f96370x = sb6.toString();
            TextView textView = c1Var.f96360n;
            if (textView != null) {
                textView.setText(c1Var.f96370x);
            } else {
                kotlin.jvm.internal.o.o("selectTimeText");
                throw null;
            }
        }
    }
}
