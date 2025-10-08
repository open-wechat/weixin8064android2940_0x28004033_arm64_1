package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.Animator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class q implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f130860d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f130861e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f130862f;

    public q(u uVar, View view, String str) {
        this.f130862f = uVar;
        this.f130860d = view;
        this.f130861e = str;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        View view = this.f130860d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/ChatMemberListView$ChatMemberAdapter$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/ChatMemberListView$ChatMemberAdapter$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        u uVar = this.f130862f;
        HashMap map = (HashMap) uVar.f130897e.f130474e2;
        String str = this.f130861e;
        v vVar = (v) map.get(str);
        if (vVar != null) {
            vVar.f130902a = 2;
            ((HashMap) uVar.f130897e.f130474e2).put(str, vVar);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        View view = this.f130860d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/ChatMemberListView$ChatMemberAdapter$2", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/ChatMemberListView$ChatMemberAdapter$2", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
