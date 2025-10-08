package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewConfiguration;

/* loaded from: classes2.dex */
public final class kj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final kj f107188d = new kj();

    public kj() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(ViewConfiguration.get(com.tencent.mm.sdk.platformtools.a3.f181960a).getScaledTouchSlop());
    }
}
