package com.tencent.mm.plugin.finder.convert;

import android.view.ViewConfiguration;

/* loaded from: classes2.dex */
public final class of extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final of f98504d = new of();

    public of() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(ViewConfiguration.get(com.tencent.mm.sdk.platformtools.a3.f181960a).getScaledTouchSlop());
    }
}
