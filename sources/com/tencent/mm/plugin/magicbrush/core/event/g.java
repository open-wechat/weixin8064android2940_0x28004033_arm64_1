package com.tencent.mm.plugin.magicbrush.core.event;

import b43.v0;
import b43.w0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f139182a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static p f139183b;

    public final void a(p cb6) {
        o.g(cb6, "cb");
        m2.j("MagicBrushServerEvent", "start", null);
        f139183b = cb6;
        if (!w0.f11921a.a(v0.f11918d)) {
            df0.a.b(new IPCVoid(), e.f139180d, null);
            return;
        }
        p pVar = a.f139177a;
        m2.j("MagicBrushMainProcessEvent", "start", null);
        a.f139178b.alive();
        a.f139177a = cb6;
    }

    public final void b() {
        m2.j("MagicBrushServerEvent", "stop", null);
        if (!w0.f11921a.a(v0.f11918d)) {
            df0.a.b(new IPCVoid(), f.f139181d, null);
            return;
        }
        p pVar = a.f139177a;
        m2.j("MagicBrushMainProcessEvent", "stop", null);
        a.f139178b.dead();
    }
}
