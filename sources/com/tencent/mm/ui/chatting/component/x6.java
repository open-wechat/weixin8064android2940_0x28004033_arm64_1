package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;

/* loaded from: classes3.dex */
public final class x6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y6 f188330d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(y6 y6Var) {
        super(0);
        this.f188330d = y6Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewI0 = y6.i0(this.f188330d);
        if (viewI0 != null) {
            return (SpeechInputLayout) viewI0.findViewById(R.id.ty0);
        }
        return null;
    }
}
