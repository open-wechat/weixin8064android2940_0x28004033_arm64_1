package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f110109d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context) {
        super(0);
        this.f110109d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return new FrameLayout(this.f110109d);
    }
}
