package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ln implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f191739d;

    public ln(FinderJumpInfo finderJumpInfo) {
        this.f191739d = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemFinderLiveSubscriptionNotifyTmpl$filling$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo info = this.f191739d;
        if (info != null) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            kotlin.jvm.internal.o.g(info, "info");
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(info);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemFinderLiveSubscriptionNotifyTmpl$filling$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
