package com.tencent.mm.plugin.finder.activity.uic;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f96452d;

    public q0(c1 c1Var) {
        this.f96452d = c1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c1 c1Var = this.f96452d;
        Object objClone = c1Var.getIntent().clone();
        kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type android.content.Intent");
        m2.j("FinderActivityPostUIC", "cancelActivity", null);
        AppCompatActivity activity = c1Var.getActivity();
        activity.setResult(-1, (Intent) objClone);
        if (!activity.isFinishing()) {
            activity.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
