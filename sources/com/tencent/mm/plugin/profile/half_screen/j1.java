package com.tencent.mm.plugin.profile.half_screen;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k1 f144712d;

    /* renamed from: e */
    public final /* synthetic */ String f144713e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(k1 k1Var, String str) {
        super(0);
        this.f144712d = k1Var;
        this.f144713e = str;
    }

    @Override // di5.a
    public Object invoke() {
        k1 k1Var = this.f144712d;
        AppCompatActivity activity = k1Var.getActivity();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(activity);
        b4Var.f198353c = this.f144713e;
        b4Var.f198356f = false;
        b4Var.c();
        k1Var.f144724g.invoke(k1Var.f144723f);
        return oh5.f0.f319900a;
    }
}
