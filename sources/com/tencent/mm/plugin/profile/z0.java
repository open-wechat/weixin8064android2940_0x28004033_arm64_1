package com.tencent.mm.plugin.profile;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f145536d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f145537e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(kotlin.jvm.internal.h0 h0Var, MMActivity mMActivity) {
        super(0);
        this.f145536d = h0Var;
        this.f145537e = mMActivity;
    }

    @Override // di5.a
    public Object invoke() {
        kotlin.jvm.internal.h0 h0Var = this.f145536d;
        if (h0Var.f292782d == null) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(this.f145537e);
            b4Var.f198357g = 2;
            b4Var.d(R.string.gga);
            b4Var.f198356f = true;
            h0Var.f292782d = b4Var.c();
        }
        return oh5.f0.f319900a;
    }
}
