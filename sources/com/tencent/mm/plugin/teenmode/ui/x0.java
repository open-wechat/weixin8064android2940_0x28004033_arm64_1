package com.tencent.mm.plugin.teenmode.ui;

import android.widget.Button;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BindGuardianUI f163279d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(BindGuardianUI bindGuardianUI) {
        super(0);
        this.f163279d = bindGuardianUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (Button) this.f163279d.findViewById(R.id.bel);
    }
}
