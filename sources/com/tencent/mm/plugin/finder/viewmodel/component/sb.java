package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.autogen.events.FinderEnhanceActionEvent;

/* loaded from: classes2.dex */
public final class sb {

    /* renamed from: a, reason: collision with root package name */
    public final long f127753a;

    /* renamed from: b, reason: collision with root package name */
    public long f127754b;

    /* renamed from: c, reason: collision with root package name */
    public long f127755c;

    /* renamed from: d, reason: collision with root package name */
    public long f127756d;

    /* renamed from: e, reason: collision with root package name */
    public long f127757e;

    /* renamed from: f, reason: collision with root package name */
    public long f127758f;

    /* renamed from: g, reason: collision with root package name */
    public long f127759g;

    /* renamed from: h, reason: collision with root package name */
    public long f127760h;

    /* renamed from: i, reason: collision with root package name */
    public int f127761i;

    public sb(long j16) {
        this.f127753a = j16;
    }

    public final void a(int i16) {
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119109l5).getValue()).p()).intValue() != 1) {
            return;
        }
        FinderEnhanceActionEvent finderEnhanceActionEvent = new FinderEnhanceActionEvent();
        dl.db dbVar = finderEnhanceActionEvent.f51619g;
        dbVar.f212588b = i16;
        dbVar.f212587a = this.f127753a;
        dbVar.f212589c = this.f127759g - this.f127754b;
        dbVar.f212590d = this.f127756d - this.f127755c;
        dbVar.f212591e = this.f127758f - this.f127757e;
        dbVar.f212592f = this.f127761i;
        finderEnhanceActionEvent.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sb) && this.f127753a == ((sb) obj).f127753a;
    }

    public int hashCode() {
        return Long.hashCode(this.f127753a);
    }

    public String toString() {
        return "{allCost=" + (this.f127759g - this.f127754b) + "ms, cgi=" + (this.f127756d - this.f127755c) + "ms, preload=" + (this.f127758f - this.f127757e) + "ms, ui=" + (this.f127759g - this.f127760h) + "ms}";
    }
}
