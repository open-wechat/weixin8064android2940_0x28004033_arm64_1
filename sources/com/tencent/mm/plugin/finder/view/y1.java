package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.dt0;

/* loaded from: classes3.dex */
public final class y1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f125355d;

    public y1(z1 z1Var) {
        this.f125355d = z1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow$initSecondPage$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = 2;
        z1 z1Var = this.f125355d;
        List list = z1Var.f125410m;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((dt0) it.next()).getInteger(0)));
        }
        long j16 = z1Var.f125401d;
        int i17 = z1Var.f125403f;
        String string = z1Var.f125404g.getString(3);
        String str = string == null ? "" : string;
        String string2 = z1Var.f125404g.getString(4);
        rg0.j1.d().g(new g32.x4(i16, arrayList2, j16, i17, str, string2 == null ? "" : string2, null, null, 192, null));
        di5.l lVar = z1Var.f125405h;
        if (lVar != null) {
            lVar.invoke(Long.valueOf(z1Var.f125402e));
        }
        if (com.tencent.mm.sdk.platformtools.x8.L0(z1Var.f125410m)) {
            Context context = z1Var.f125400c;
            tw4.u7.h(context, context.getResources().getString(R.string.f47228cp1));
        } else {
            Context context2 = z1Var.f125400c;
            tw4.u7.h(context2, context2.getResources().getString(R.string.f47230cp3));
        }
        z1Var.f125406i = 2;
        z1Var.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow$initSecondPage$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
