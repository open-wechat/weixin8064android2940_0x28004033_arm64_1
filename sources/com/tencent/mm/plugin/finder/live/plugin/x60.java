package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Vibrator;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class x60 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f108956d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x60(ViewGroup viewGroup) {
        super(0);
        this.f108956d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f108956d.getContext().getSystemService("vibrator");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        return (Vibrator) systemService;
    }
}
