package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class p1 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f196338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f196339e;

    public p1(BaseActivity baseActivity, s1 s1Var) {
        this.f196339e = baseActivity;
        this.f196338d = s1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/BaseActivity$6", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        int i16 = BaseActivity.f184991z;
        this.f196339e.getClass();
        View.OnLongClickListener onLongClickListener = this.f196338d.f196571i;
        boolean zOnLongClick = onLongClickListener != null ? onLongClickListener.onLongClick(view) : false;
        ie0.a.i(zOnLongClick, this, "com/tencent/mm/ui/BaseActivity$6", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zOnLongClick;
    }
}
