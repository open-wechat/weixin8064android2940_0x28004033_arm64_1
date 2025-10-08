package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class a6 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f179867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f179868e;

    public a6(n7 n7Var, ViewPropertyAnimator viewPropertyAnimator) {
        this.f179867d = n7Var;
        this.f179868e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        n7 n7Var = this.f179867d;
        ChatFooter chatFooter = n7Var.f180120b;
        ChatFooterPanel chatFooterPanel = chatFooter.getChatFooterPanel();
        if (chatFooterPanel != null) {
            chatFooterPanel.setVisibleChangeListener(null);
        }
        n7Var.f180119a = false;
        View viewI = n7Var.i();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewI, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "closeFullScreenEdt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewI, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "closeFullScreenEdt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        d55.g gVar = n7Var.f180121c;
        gVar.getSizeAnimController().a(false);
        Object value = ((oh5.n) n7Var.f180135q).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        n7Var.r((LinearLayout) value);
        gVar.k().post(new n6(n7Var));
        ChatFooterPanel chatFooterPanel2 = chatFooter.getChatFooterPanel();
        if (chatFooterPanel2 != null) {
            chatFooterPanel2.f(false);
        }
        chatFooter.j1();
        n7Var.b(true);
        n7Var.t();
        this.f179868e.setListener(null);
        n7Var.h().setTranslationY(0.0f);
        n7Var.h().setTranslationX(0.0f);
    }
}
