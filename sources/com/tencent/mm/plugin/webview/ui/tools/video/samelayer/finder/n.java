package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n f176799d = new n();

    public n() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IPCVoid it = (IPCVoid) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.WebViewVideoFinderActionHandler", "onFinderVideoPluginForegroundEvent callback", null);
        return f0.f319900a;
    }
}
