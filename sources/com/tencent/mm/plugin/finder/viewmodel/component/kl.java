package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.xlog.app.XLogSetup;

/* loaded from: classes6.dex */
public final class kl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final kl f126907d = new kl();

    public kl() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeUIC", "buildInfo=" + com.tencent.mm.sdk.platformtools.z.a() + ", LogSync=" + XLogSetup.appendIsSync + " isExDeviceEnv=" + nt0.w1.y() + " inTabletEnv=" + com.tencent.mm.ui.oj.A(), null);
        return oh5.f0.f319900a;
    }
}
