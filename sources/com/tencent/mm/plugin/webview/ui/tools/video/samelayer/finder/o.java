package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes6.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ze.f f176800d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ze.f fVar) {
        super(1);
        this.f176800d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IPCVoid result = (IPCVoid) obj;
        kotlin.jvm.internal.o.g(result, "result");
        m2.j("MicroMsg.WebViewVideoFinderActionHandler", "enterFinderFullScreen callback", null);
        this.f176800d.e("ok");
        return f0.f319900a;
    }
}
