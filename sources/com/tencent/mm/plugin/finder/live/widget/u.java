package com.tencent.mm.plugin.finder.live.widget;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f113249d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(d0 d0Var) {
        super(0);
        this.f113249d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f113249d.v().findViewById(R.id.fkk);
    }
}
