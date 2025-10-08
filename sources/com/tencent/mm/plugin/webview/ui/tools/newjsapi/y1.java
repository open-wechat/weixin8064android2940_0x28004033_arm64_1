package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class y1 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final y1 f176522d = new y1();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, IPCVoid.f64407d, w1.class, new x1(new HashMap(), env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 413;
    }

    @Override // gj4.q2
    public String c() {
        return "getUserConfig";
    }
}
