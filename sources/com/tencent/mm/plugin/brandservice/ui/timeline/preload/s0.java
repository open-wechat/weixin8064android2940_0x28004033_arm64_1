package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f89057d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(com.tencent.mm.ipcinvoker.r rVar) {
        super(1);
        this.f89057d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bundle it = (Bundle) obj;
        kotlin.jvm.internal.o.g(it, "it");
        try {
            this.f89057d.a(it);
        } catch (Exception e16) {
            p1 p1Var = p1.f89025a;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PreloadLogic", e16, "ipc invoke callback", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
