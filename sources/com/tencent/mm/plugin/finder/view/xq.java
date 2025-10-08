package com.tencent.mm.plugin.finder.view;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes2.dex */
public final class xq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SimpleTouchableLayout f125351d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq(SimpleTouchableLayout simpleTouchableLayout) {
        super(0);
        this.f125351d = simpleTouchableLayout;
    }

    @Override // di5.a
    public Object invoke() {
        SimpleTouchableLayout simpleTouchableLayout = this.f125351d;
        return new r0(simpleTouchableLayout.getContext(), simpleTouchableLayout, new Handler(Looper.getMainLooper()), "MicroMsg.TouchableLayout#touchDetector");
    }
}
