package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f164073d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(t1 t1Var) {
        super(0);
        this.f164073d = t1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (StatusIndicator) this.f164073d.getContentView$plugin_textstatus_release().findViewById(R.id.s7d);
    }
}
