package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import wq4.th1;

/* loaded from: classes3.dex */
public final class kb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ th1 f124488d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f124489e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tw4.t4 f124490f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f124491g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f124492h;

    public kb(th1 th1Var, View view, tw4.t4 t4Var, boolean z16, qb2.fd fdVar) {
        this.f124488d = th1Var;
        this.f124489e = view;
        this.f124490f = t4Var;
        this.f124491g = z16;
        this.f124492h = fdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String username;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderIOSFlowWindowHelper$showFinderWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nb nbVar = nb.f124668a;
        th1 th1Var = this.f124488d;
        nbVar.d(2, th1Var.getInteger(7));
        int integer = th1Var.getInteger(7);
        View view2 = this.f124489e;
        if (integer == 3) {
            Intent intent = new Intent();
            FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            intent.putExtra("finder_username", username);
            dz0.na naVar = (dz0.na) bv4.n0.c(dz0.na.class);
            Context context = view2.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((com.tencent.mm.plugin.finder.assist.j0) naVar).pe(context, intent);
            tw4.d5 d5Var = nb.f124670c;
            if (d5Var != null) {
                d5Var.dismiss();
            }
        } else {
            this.f124490f.onMMMenuItemSelected(new tw4.h4(view2.getContext(), 163, 0), 0);
        }
        boolean z16 = this.f124491g;
        qb2.fd fdVar = this.f124492h;
        if (z16) {
            nbVar.c(9, null, fdVar);
        } else {
            nbVar.c(3, null, fdVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderIOSFlowWindowHelper$showFinderWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
