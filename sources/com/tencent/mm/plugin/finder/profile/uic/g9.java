package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import wq4.r61;

/* loaded from: classes.dex */
public final class g9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f116815e;

    public g9(lb lbVar, j2 j2Var) {
        this.f116814d = lbVar;
        this.f116815e = j2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleUserTagLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z17 = true;
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (!z16) {
            a20 a20Var = a20.f118939a;
            int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119188q9).getValue()).p()).intValue();
            lb lbVar = this.f116814d;
            if (iIntValue == 1) {
                ((lj2.j) ((oh5.n) lbVar.L1).getValue()).i();
            } else {
                ij2.b bVar = lbVar.K1;
                Activity context = lbVar.getContext();
                bVar.getClass();
                kotlin.jvm.internal.o.g(context, "context");
                j2 info = this.f116815e;
                kotlin.jvm.internal.o.g(info, "info");
                com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(context);
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.f45135b74, (ViewGroup) null);
                kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                v1Var.k(viewInflate);
                com.tencent.mm.ui.oj.n0(((TextView) v1Var.f198618f.findViewById(R.id.obc)).getPaint());
                r61 r61Var = info.f116972o;
                String string = r61Var != null ? r61Var.getString(0) : null;
                if (!(string == null || string.length() == 0)) {
                    ((TextView) v1Var.f198618f.findViewById(R.id.o4i)).setText(string);
                }
                r61 r61Var2 = info.f116974q;
                String string2 = r61Var2 != null ? r61Var2.getString(0) : null;
                if (string2 != null && string2.length() != 0) {
                    z17 = false;
                }
                if (!z17) {
                    TextView textView = (TextView) v1Var.f198618f.findViewById(R.id.o5b);
                    r61 r61Var3 = info.f116974q;
                    textView.setText(r61Var3 != null ? r61Var3.getString(0) : null);
                }
                v1Var.f198618f.findViewById(R.id.bys).setOnClickListener(new ij2.a(v1Var));
                v1Var.q();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleUserTagLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
