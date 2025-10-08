package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ya implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ab f61641d;

    public ya(ab abVar) {
        this.f61641d = abVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f61641d.f61105o.R6(view, ((bb) view.getTag()).f61131i, view.getId());
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
