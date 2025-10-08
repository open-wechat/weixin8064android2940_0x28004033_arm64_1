package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.sdk.platformtools.m2;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes5.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f173282d = new q0();

    public q0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = XWalkEnvironment.k() != 0;
        m2.j("MicroMsg.WebViewPreloadRenderProcessHelper", "isMulti:" + z16, null);
        return Boolean.valueOf(z16);
    }
}
