package com.tencent.mm.ui;

import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class o1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f196267d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f196268e;

    public o1(BaseActivity baseActivity, s1 s1Var) {
        this.f196268e = baseActivity;
        this.f196267d = s1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/BaseActivity$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MenuItem menuItem = this.f196268e.f185004t;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f196267d.f196570h;
        if (onMenuItemClickListener != null) {
            onMenuItemClickListener.onMenuItemClick(menuItem);
        }
        ie0.a.h(this, "com/tencent/mm/ui/BaseActivity$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
