package com.tencent.mm.ui.conversation;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class d5 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.p3 f194738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o5 f194739e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b4 f194740f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f194741g;

    public d5(com.tencent.mm.storage.p3 p3Var, o5 o5Var, b4 b4Var, ViewGroup.LayoutParams layoutParams) {
        this.f194738d = p3Var;
        this.f194739e = o5Var;
        this.f194740f = b4Var;
        this.f194741g = layoutParams;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.storage.p3 p3Var = this.f194738d;
        if (p3Var != null) {
            p3Var.M1 = 2;
        }
        o5 o5Var = this.f194739e;
        int i16 = o5Var.f195058x;
        if (i16 > 0) {
            o5Var.f195058x = i16 - 1;
        }
        ConversationListView conversationListView = o5Var.f195043f;
        if (conversationListView != null) {
            conversationListView.g(false);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.storage.p3 p3Var = this.f194738d;
        if (p3Var != null) {
            p3Var.M1 = 2;
        }
        String strL1 = p3Var != null ? p3Var.l1() : null;
        o5 o5Var = this.f194739e;
        com.tencent.mm.storage.p3 p3VarL = o5Var.l(strL1);
        if (p3VarL != null) {
            p3VarL.M1 = 2;
        }
        b4 b4Var = this.f194740f;
        View view = b4Var.f194572t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/FolderHelper$getExpandAnimators$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/conversation/FolderHelper$getExpandAnimators$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        b4Var.f194571s.setLayoutParams(this.f194741g);
        b4Var.f194569q = o5Var.f195048n;
        b4Var.f194571s.requestLayout();
        int i16 = o5Var.f195058x;
        if (i16 > 0) {
            o5Var.f195058x = i16 - 1;
        }
        ConversationListView conversationListView = o5Var.f195043f;
        if (conversationListView != null) {
            conversationListView.g(false);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.storage.p3 p3Var = this.f194738d;
        if (p3Var != null) {
            p3Var.M1 = 66;
        }
        b4 b4Var = this.f194740f;
        View view = b4Var.f194572t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/FolderHelper$getExpandAnimators$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/conversation/FolderHelper$getExpandAnimators$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = b4Var.f194571s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/conversation/FolderHelper$getExpandAnimators$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/conversation/FolderHelper$getExpandAnimators$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
