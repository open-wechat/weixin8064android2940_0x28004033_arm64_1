package vk5;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class k implements l {

    /* renamed from: a, reason: collision with root package name */
    public final di5.a f384143a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f384144b;

    public k(di5.a getInitialValue, di5.l getNextValue) {
        kotlin.jvm.internal.o.g(getInitialValue, "getInitialValue");
        kotlin.jvm.internal.o.g(getNextValue, "getNextValue");
        this.f384143a = getInitialValue;
        this.f384144b = getNextValue;
    }

    @Override // vk5.l
    public Iterator iterator() {
        return new j(this);
    }
}
