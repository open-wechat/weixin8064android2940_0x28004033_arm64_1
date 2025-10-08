package com.tencent.mm.plugin.finder.live.widget;

import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f113171d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(d0 d0Var) {
        super(0);
        this.f113171d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) this.f113171d.v().findViewById(R.id.fki);
    }
}
