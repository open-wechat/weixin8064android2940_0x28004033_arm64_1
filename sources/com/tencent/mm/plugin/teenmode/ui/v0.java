package com.tencent.mm.plugin.teenmode.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BindGuardianMsgUI f163256d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(BindGuardianMsgUI bindGuardianMsgUI) {
        super(0);
        this.f163256d = bindGuardianMsgUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f163256d.findViewById(R.id.aiw);
    }
}
