package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class rd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusOtherTopicFriendsActivity f164302d;

    public rd(TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity) {
        this.f164302d = textStatusOtherTopicFriendsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusOtherTopicFriendsActivity$onCreate$4$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusOtherTopicFriendsActivity.L6(this.f164302d, 15L);
        f64.o.f(f64.o.f226133a, 36L, null, null, 0L, null, 0L, 62, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusOtherTopicFriendsActivity$onCreate$4$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
