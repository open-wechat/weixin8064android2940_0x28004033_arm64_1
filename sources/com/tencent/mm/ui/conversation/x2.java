package com.tencent.mm.ui.conversation;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;

/* loaded from: classes7.dex */
public final class x2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y2 f195286d;

    public x2(y2 y2Var) {
        this.f195286d = y2Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        y2 y2Var = this.f195286d;
        u2 u2Var = y2Var.f195317f;
        if (!((y2Var.f195313b == null && y2Var.f195315d == null) ? false : true)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationWithCacheAdapter", "is not need dismissClickStatus", null);
            return;
        }
        ValueAnimator valueAnimator = y2Var.f195312a;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationWithCacheAdapter", "[dismissClickStatus] animation is running! %s", y2Var.f195313b);
            return;
        }
        View view = y2Var.f195315d;
        if (view == null) {
            y2Var.f195313b = null;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationWithCacheAdapter", "[dismissClickStatus] %s username:%s", Integer.valueOf(view.hashCode()), y2Var.f195313b);
        int color = view.getContext().getResources().getColor(R.color.FG_3);
        int color2 = view.getContext().getResources().getColor((u2Var == null || !u2Var.a()) ? R.color.c : R.color.vw);
        y2Var.f195314c = new ColorDrawable(gk.b(color, color2));
        ae1.a aVar = new ae1.a(gk.b(color, color2), color2);
        view.setBackgroundColor(gk.b(color, color2));
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("ratio", 0.0f, 1.0f));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new v2(aVar, view, y2Var));
        valueAnimatorOfPropertyValuesHolder.addListener(new w2(u2Var, y2Var, view));
        valueAnimatorOfPropertyValuesHolder.setDuration(60L);
        if (y2Var.f195314c != null) {
            y2Var.f195316e = y2Var.f195315d;
            valueAnimatorOfPropertyValuesHolder.start();
            y2Var.f195312a = valueAnimatorOfPropertyValuesHolder;
        }
    }
}
