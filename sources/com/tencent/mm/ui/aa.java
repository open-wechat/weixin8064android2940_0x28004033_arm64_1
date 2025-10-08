package com.tencent.mm.ui;

import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class aa implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuItem f185538d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wa f185539e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y9 f185540f;

    public aa(y9 y9Var, MenuItem menuItem, wa waVar) {
        this.f185540f = y9Var;
        this.f185538d = menuItem;
        this.f185539e = waVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MMActivityController$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f185540f.l(this.f185538d, this.f185539e);
        ie0.a.h(this, "com/tencent/mm/ui/MMActivityController$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
