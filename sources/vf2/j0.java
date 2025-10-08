package vf2;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes9.dex */
public final class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f381335d;

    /* renamed from: e */
    public final /* synthetic */ m0 f381336e;

    /* renamed from: f */
    public final /* synthetic */ View f381337f;

    public j0(String str, m0 m0Var, View view) {
        this.f381335d = str;
        this.f381336e = m0Var;
        this.f381337f = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar;
        ea.i iVarK;
        String str = this.f381335d;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m0 m0Var = this.f381336e;
        TabLayout tabLayoutE3 = m0Var.E3();
        if (tabLayoutE3 == null || (iVarK = tabLayoutE3.k(0)) == null) {
            qVar = null;
        } else {
            Object obj = iVarK.f219935a;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.NearbyActionBarUIC.NearbyTab");
            qVar = (q) obj;
        }
        TextView textView = qVar != null ? qVar.f381368c : null;
        if (textView != null) {
            textView.setText(str);
        }
        if (str.length() != 2) {
            int length = (str.length() - 2) * wi0.h.a(m0Var.getActivity(), 15.0f);
            View view = this.f381337f;
            if (view.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin -= length;
                view.setLayoutParams(layoutParams2);
            }
        }
    }
}
