package com.tencent.mm.plugin.webview.ui.tools.floatball;

import com.tencent.mm.ipcinvoker.type.IPCVoid;

/* loaded from: classes6.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f174132d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(y yVar) {
        super(1);
        this.f174132d = yVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IPCVoid it = (IPCVoid) obj;
        kotlin.jvm.internal.o.g(it, "it");
        h0.f174149d.put(this.f174132d.f174186c, Boolean.TRUE);
        return oh5.f0.f319900a;
    }
}
