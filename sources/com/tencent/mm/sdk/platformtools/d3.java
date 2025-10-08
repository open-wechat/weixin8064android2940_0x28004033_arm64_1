package com.tencent.mm.sdk.platformtools;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class d3 extends o {

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f182027f;

    public d3() {
        super(60L, 0, 2, null);
        this.f182027f = oh5.h.b(oh5.i.f319903d, c3.f182002d);
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public void b(long j16, Object obj) {
        b3 slot = (b3) obj;
        kotlin.jvm.internal.o.g(slot, "slot");
        slot.f181986b.clear();
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public boolean c(Object obj, String key) {
        b3 slot = (b3) obj;
        kotlin.jvm.internal.o.g(slot, "slot");
        kotlin.jvm.internal.o.g(key, "key");
        return slot.f181986b.contains(key);
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public Object g(String slotKey, long j16) {
        b3 b3Var;
        synchronized (this) {
            kotlin.jvm.internal.o.g(slotKey, "slotKey");
            b3Var = (b3) ((ConcurrentHashMap) this.f182027f.getValue()).get(slotKey);
            if (b3Var == null) {
                b3Var = new b3();
                ((ConcurrentHashMap) this.f182027f.getValue()).put(slotKey, b3Var);
            }
        }
        return b3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public void j(String slotKey, long j16) {
        kotlin.jvm.internal.o.g(slotKey, "slotKey");
        b3 b3Var = (b3) ((ConcurrentHashMap) this.f182027f.getValue()).get(slotKey);
        if (b3Var == null) {
            return;
        }
        b3Var.f181985a = j16;
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public boolean l(String slotKey, long j16) {
        kotlin.jvm.internal.o.g(slotKey, "slotKey");
        b3 b3Var = (b3) ((ConcurrentHashMap) this.f182027f.getValue()).get(slotKey);
        return b3Var != null && b3Var.f181985a == j16;
    }

    public final void m(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        ((b3) i()).f181986b.add(key);
    }

    public final boolean n(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        return d(key) != null;
    }
}
