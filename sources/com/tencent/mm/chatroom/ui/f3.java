package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class f3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LargeTouchableAreasItemView f61228d;

    public f3(LargeTouchableAreasItemView largeTouchableAreasItemView) {
        this.f61228d = largeTouchableAreasItemView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/LargeTouchableAreasItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LargeTouchableAreasItemView largeTouchableAreasItemView = this.f61228d;
        largeTouchableAreasItemView.setItemViewSelected(!largeTouchableAreasItemView.f60846h);
        largeTouchableAreasItemView.getClass();
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/LargeTouchableAreasItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
