package com.tencent.mm.plugin.finder.live.widget;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f111200d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(d0 d0Var) {
        super(0);
        this.f111200d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f111200d.v().findViewById(R.id.f8x);
    }
}
