package com.tencent.mm.plugin.webview.webcompt;

import java.net.URL;

/* loaded from: classes6.dex */
public final class i1 {
    public i1(kotlin.jvm.internal.i iVar) {
    }

    public static final String a(URL url) {
        kotlin.jvm.internal.o.f(url.getRef(), "getRef(...)");
        if (!wk5.n0.K(r0)) {
            return "#" + url.getRef();
        }
        String ref = url.getRef();
        kotlin.jvm.internal.o.f(ref, "getRef(...)");
        return ref;
    }
}
