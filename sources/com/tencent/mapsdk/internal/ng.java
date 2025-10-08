package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.internal.ni;

/* loaded from: classes11.dex */
public abstract class ng<T extends ni> {

    /* renamed from: a */
    protected int f32002a;

    /* renamed from: b */
    protected long f32003b;

    /* renamed from: c */
    protected nh<T> f32004c;

    /* renamed from: d */
    public T f32005d;

    public ng(nh<T> nhVar, T t16) {
        this.f32004c = nhVar;
        this.f32005d = t16;
    }

    private T c() {
        return this.f32005d;
    }

    public final void a(T t16) {
        nh<T> nhVar = this.f32004c;
        if (nhVar == null || t16 == null) {
            return;
        }
        this.f32005d = t16;
        nhVar.a(this);
    }

    public final int b() {
        return this.f32002a;
    }

    public final long e_() {
        return this.f32003b;
    }

    public String getId() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f32002a);
        return sb6.toString();
    }

    public void remove() {
        nh<T> nhVar = this.f32004c;
        if (nhVar == null) {
            return;
        }
        nhVar.b(this);
    }

    public void a(long j16) {
        this.f32003b = j16;
    }
}
