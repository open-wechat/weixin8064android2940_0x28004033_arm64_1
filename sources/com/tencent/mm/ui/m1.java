package com.tencent.mm.ui;

import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class m1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuItem.OnMenuItemClickListener f195940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f195941e;

    public m1(BaseActivity baseActivity, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f195941e = baseActivity;
        this.f195940d = onMenuItemClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/BaseActivity$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f195940d.onMenuItemClick(new tw4.h4(this.f195941e.f184998n, 0, 0));
        ie0.a.h(this, "com/tencent/mm/ui/BaseActivity$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
