package com.tencent.mm.pluginsdk.ui.chat;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes3.dex */
public final class d5 extends n7 {
    public final oh5.g D;
    public final oh5.g E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(ChatFooter chatFooter, d55.g oriEdt) {
        super(chatFooter, oriEdt);
        kotlin.jvm.internal.o.g(chatFooter, "chatFooter");
        kotlin.jvm.internal.o.g(oriEdt, "oriEdt");
        this.D = oh5.h.a(new c5(this));
        this.E = oh5.h.a(new b5(this, chatFooter));
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.n7
    public void b(boolean z16) {
        SwipeBackLayout swipeBackLayout;
        Activity activityF = f();
        MMFragmentActivity mMFragmentActivity = activityF instanceof MMFragmentActivity ? (MMFragmentActivity) activityF : null;
        if (mMFragmentActivity == null || (swipeBackLayout = mMFragmentActivity.getSwipeBackLayout()) == null) {
            return;
        }
        swipeBackLayout.setEnableGesture(z16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.n7
    public View d() {
        Object value = ((oh5.n) this.E).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.n7
    public Activity f() {
        Activity activity = this.f180120b.getActivity();
        kotlin.jvm.internal.o.f(activity, "getActivity(...)");
        return activity;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.n7
    public View i() {
        Object value = ((oh5.n) this.D).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }
}
