package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.app.ActivityManager;

/* loaded from: classes6.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n1 f89013d = new n1();

    public n1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ActivityManager.RunningAppProcessInfo it = (ActivityManager.RunningAppProcessInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String str = it.processName;
        p1 p1Var = p1.f89025a;
        return Boolean.valueOf(kotlin.jvm.internal.o.b(str, (String) ((oh5.n) p1.f89027c).getValue()));
    }
}
