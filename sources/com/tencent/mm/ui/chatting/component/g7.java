package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import java.util.List;

/* loaded from: classes11.dex */
public final class g7 extends a implements ym.e, androidx.lifecycle.y {

    /* renamed from: g, reason: collision with root package name */
    public static final List f187424g = ph5.c0.i(new r75.c0("com.tencent.mm.ui.base.EllipsizeTextView", null, 5, null, 10, null), new r75.c0("com.tencent.mm.ui.widget.MMPinProgressBtn", null, 20, null, 10, null), new r75.c0("com.tencent.mm.ui.widget.MMTextView", null, 20, null, 10, null), new r75.c0("com.tencent.mm.ui.MMImageView", null, 20, null, 10, null), new r75.c0("com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", null, 20, null, 10, null), new r75.c0("com.tencent.mm.ui.base.MaskLayout", null, 20, null, 10, null), new r75.c0("com.tencent.mm.ui.base.AnimImageView", null, 20, null, 10, null));

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.b0 f187425e = new f7(this);

    /* renamed from: f, reason: collision with root package name */
    public boolean f187426f = true;

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        this.f187425e.i(androidx.lifecycle.n.DESTROYED);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c context) {
        kotlin.jvm.internal.o.g(context, "context");
        androidx.lifecycle.b0 b0Var = this.f187425e;
        b0Var.i(androidx.lifecycle.n.INITIALIZED);
        b0Var.i(androidx.lifecycle.n.CREATED);
        for (r75.c0 cache : f187424g) {
            if (r75.q0.f343063a.b().a() != null) {
                kotlin.jvm.internal.o.g(cache, "cache");
                ah0.v.M("X2C_VIEW_THREAD", false, new r75.p1(cache, this));
            }
        }
        if (r75.q0.f343063a.b().a() != null) {
            ah0.v.M("X2C_VIEW_THREAD", false, r75.m1.f343057d);
        }
        super.I(context);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        if (this.f187426f) {
            r75.z zVarB = r75.q0.f343063a.b().b();
            Activity activityG = this.f186947d.g();
            kotlin.jvm.internal.o.f(activityG, "getContext(...)");
            zVarB.d(activityG, this, "ChattingFragment");
            this.f187426f = false;
        }
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f187425e;
    }
}
