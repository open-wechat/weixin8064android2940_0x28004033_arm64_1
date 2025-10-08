package com.tencent.mm.plugin.teenmode.ui;

import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationRequestUI f163086d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(AuthorizationRequestUI authorizationRequestUI) {
        super(0);
        this.f163086d = authorizationRequestUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (RelativeLayout) this.f163086d.findViewById(R.id.oxb);
    }
}
