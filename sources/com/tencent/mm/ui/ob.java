package com.tencent.mm.ui;

import android.view.View;
import android.widget.Button;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ob implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f196279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Button f196280e;

    public ob(di5.l lVar, Button button) {
        this.f196279d = lVar;
        this.f196280e = button;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MMBottomButtonList$addBottomButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f196279d.invoke(this.f196280e);
        ie0.a.h(this, "com/tencent/mm/ui/MMBottomButtonList$addBottomButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
