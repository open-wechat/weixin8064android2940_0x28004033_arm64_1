package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.rq0;

/* loaded from: classes.dex */
public final class g8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m8 f109969d;

    /* renamed from: e */
    public final /* synthetic */ View f109970e;

    /* renamed from: f */
    public final /* synthetic */ View f109971f;

    public g8(m8 m8Var, View view, View view2) {
        this.f109969d = m8Var;
        this.f109970e = view;
        this.f109971f = view2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveMultiNoticeWidget$initView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m8 m8Var = this.f109969d;
        FinderContact finderContact = m8Var.f110126J;
        if (finderContact != null) {
            rq0 rq0VarA = g32.i4.f235504a.a(5874);
            View view2 = this.f109970e;
            Context context = view2.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            rb2.p1 p1Var = new rb2.p1(rq0VarA, np2.c.e(context), null, 0L, 0L, 0, 0L, 2, null, 120, null);
            Context context2 = view2.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            qp2.j.r(p1Var, context2, null, 0L, 6, null);
            ma5.g gVarJ = p1Var.j();
            Context context3 = view2.getContext();
            kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) context3).s(new f8(m8Var, this.f109971f, finderContact, view2));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveMultiNoticeWidget$initView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
