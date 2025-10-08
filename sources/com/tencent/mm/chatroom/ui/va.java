package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class va implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bb f61585d;

    public va(ab abVar, bb bbVar) {
        this.f61585d = bbVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f61585d.f61128f.performClick();
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
