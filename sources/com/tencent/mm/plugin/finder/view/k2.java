package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.dt0;
import wq4.wo0;

/* loaded from: classes3.dex */
public final class k2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f124470d;

    public k2(l2 l2Var) {
        this.f124470d = l2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow$initSecondPage$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l2 l2Var = this.f124470d;
        List list = l2Var.f124547n;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            Integer numValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof dt0) {
                numValueOf = Integer.valueOf(((dt0) next).getInteger(0));
            } else if (next instanceof wo0) {
                numValueOf = Integer.valueOf(((wo0) next).getInteger(0));
            }
            if (numValueOf != null) {
                arrayList2.add(numValueOf);
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.L0(l2Var.f124547n)) {
            Context context = l2Var.f124536c;
            tw4.u7.h(context, context.getResources().getString(R.string.f47228cp1));
            i16 = 3;
        } else {
            Context context2 = l2Var.f124536c;
            tw4.u7.h(context2, context2.getResources().getString(R.string.f47230cp3));
            i16 = 2;
        }
        di5.a aVar = l2Var.f124548o;
        if (aVar != null) {
            aVar.invoke();
        }
        Context context3 = l2Var.f124536c;
        kotlin.jvm.internal.o.g(context3, "context");
        jz jzVar = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context3).a(jz.class) : null;
        rg0.j1.d().g(new g32.x4(i16, arrayList2, l2Var.f124537d, l2Var.f124539f, l2Var.f124540g, l2Var.f124541h, l2Var.f124542i, jzVar != null ? jzVar.J3() : null));
        l2Var.f124543j = 2;
        l2Var.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow$initSecondPage$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
