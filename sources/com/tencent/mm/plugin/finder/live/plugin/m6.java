package com.tencent.mm.plugin.finder.live.plugin;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class m6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n6 f107407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f107408e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(n6 n6Var, long j16) {
        super(0);
        this.f107407d = n6Var;
        this.f107408e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        n6 n6Var = this.f107407d;
        n6Var.f107520r.setText(md2.k4.f304092a.T(this.f107408e, 4));
        TextView textView = n6Var.f107520r;
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        return oh5.f0.f319900a;
    }
}
