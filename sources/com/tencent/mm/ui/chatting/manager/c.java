package com.tencent.mm.ui.chatting.manager;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c f189729d = new c();

    public c() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        if (a3.q()) {
            h hVar = h.f189734a;
            m2.j("MicroMsg.ActivityStatusManager", "clearAll", null);
            h.f189735b.d();
        }
        return f0.f319900a;
    }
}
