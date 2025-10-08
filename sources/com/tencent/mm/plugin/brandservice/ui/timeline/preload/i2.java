package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i2 f88950d = new i2();

    public i2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(r4.H("__webview_command").n("prefetchTestMode", 0) == 1);
    }
}
