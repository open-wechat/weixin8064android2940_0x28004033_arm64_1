package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes3.dex */
public final class ht {

    /* renamed from: a, reason: collision with root package name */
    public final int f191440a;

    /* renamed from: b, reason: collision with root package name */
    public final int f191441b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f191442c;

    /* renamed from: d, reason: collision with root package name */
    public final Class f191443d;

    /* renamed from: e, reason: collision with root package name */
    public final int f191444e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f191445f;

    public ht(int i16, int i17, boolean z16, Class clazz, int i18, di5.l isSupport) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        kotlin.jvm.internal.o.g(isSupport, "isSupport");
        this.f191440a = i16;
        this.f191441b = i17;
        this.f191442c = z16;
        this.f191443d = clazz;
        this.f191444e = i18;
        this.f191445f = isSupport;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ht)) {
            return false;
        }
        ht htVar = (ht) obj;
        return this.f191440a == htVar.f191440a && this.f191441b == htVar.f191441b && this.f191442c == htVar.f191442c && kotlin.jvm.internal.o.b(this.f191443d, htVar.f191443d) && this.f191444e == htVar.f191444e && kotlin.jvm.internal.o.b(this.f191445f, htVar.f191445f);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f191440a) * 31) + Integer.hashCode(this.f191441b)) * 31) + Boolean.hashCode(this.f191442c)) * 31) + this.f191443d.hashCode()) * 31) + Integer.hashCode(this.f191444e)) * 31) + this.f191445f.hashCode();
    }

    public String toString() {
        return "ChattingItemTypeWrapper(msgType=" + this.f191440a + ", subType=" + this.f191441b + ", isFrom=" + this.f191442c + ", clazz=" + this.f191443d + ", conditionIndex=" + this.f191444e + ", isSupport=" + this.f191445f + ')';
    }
}
