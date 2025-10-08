package com.tencent.mm.ui.conversation;

import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public final class y2 {

    /* renamed from: a, reason: collision with root package name */
    public ValueAnimator f195312a;

    /* renamed from: b, reason: collision with root package name */
    public String f195313b;

    /* renamed from: c, reason: collision with root package name */
    public ColorDrawable f195314c;

    /* renamed from: d, reason: collision with root package name */
    public View f195315d;

    /* renamed from: e, reason: collision with root package name */
    public View f195316e;

    /* renamed from: f, reason: collision with root package name */
    public u2 f195317f;

    public final void a(String username, View view, u2 u2Var) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(view, "view");
        this.f195313b = username;
        this.f195315d = view;
        this.f195317f = u2Var;
        int color = view.getContext().getResources().getColor(R.color.FG_3);
        int color2 = view.getContext().getResources().getColor((u2Var == null || !u2Var.a()) ? R.color.f35332c : R.color.f36145vw);
        if (oj.y()) {
            color2 = view.getContext().getResources().getColor((u2Var == null || !u2Var.a()) ? R.color.f35691j5 : R.color.f35672ik);
        }
        ColorDrawable colorDrawable = new ColorDrawable(gk.b(color, color2));
        this.f195314c = colorDrawable;
        view.setBackground(colorDrawable);
    }

    public final void b(int i16) {
        if (!((this.f195313b == null && this.f195315d == null) ? false : true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationWithCacheAdapter", "[requestDismissClickStatus] pass!", null);
            return;
        }
        rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
        t0Var.getClass();
        t0Var.z(new x2(this), i16, false);
    }
}
