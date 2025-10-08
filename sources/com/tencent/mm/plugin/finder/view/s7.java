package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class s7 extends z22.z {

    /* renamed from: d */
    public final /* synthetic */ FinderDrawerLayout f124992d;

    /* renamed from: e */
    public final /* synthetic */ int f124993e;

    public s7(FinderDrawerLayout finderDrawerLayout, int i16) {
        this.f124992d = finderDrawerLayout;
        this.f124993e = i16;
    }

    @Override // z22.z, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f124992d.f123206o = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderDrawerLayout finderDrawerLayout = this.f124992d;
        finderDrawerLayout.f123206o = false;
        finderDrawerLayout.getClass();
        if (this.f124993e == (-finderDrawerLayout.f123208q)) {
            finderDrawerLayout.setOpen(true);
            di5.a openCallback = finderDrawerLayout.getOpenCallback();
            if (openCallback != null) {
                openCallback.invoke();
            }
            Iterator it = finderDrawerLayout.f123212u.iterator();
            while (it.hasNext()) {
                ((w65.d) it.next()).c(true, false, 0);
            }
            return;
        }
        finderDrawerLayout.setOpen(false);
        di5.a closeCallback = finderDrawerLayout.getCloseCallback();
        if (closeCallback != null) {
            closeCallback.invoke();
        }
        Iterator it5 = finderDrawerLayout.f123212u.iterator();
        while (it5.hasNext()) {
            ((w65.d) it5.next()).c(false, false, 0);
        }
    }
}
