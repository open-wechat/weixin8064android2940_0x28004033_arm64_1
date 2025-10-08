package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y6 f188070d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(y6 y6Var) {
        super(0);
        this.f188070d = y6Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewI0 = y6.i0(this.f188070d);
        if (viewI0 != null) {
            return viewI0.findViewById(R.id.u5n);
        }
        return null;
    }
}
