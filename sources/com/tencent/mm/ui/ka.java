package com.tencent.mm.ui;

import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class ka implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MenuItem.OnMenuItemClickListener f195866d;

    /* renamed from: e */
    public final /* synthetic */ y9 f195867e;

    public ka(y9 y9Var, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f195867e = y9Var;
        this.f195866d = onMenuItemClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MMActivityController$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        view.setSelected(false);
        view.setPressed(false);
        view.clearFocus();
        view.invalidate();
        view.post(new ja(this));
        ie0.a.h(this, "com/tencent/mm/ui/MMActivityController$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
