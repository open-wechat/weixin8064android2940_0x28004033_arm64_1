package com.google.gson.internal;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes11.dex */
public abstract class a0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public b0 f26326d;

    /* renamed from: e, reason: collision with root package name */
    public b0 f26327e = null;

    /* renamed from: f, reason: collision with root package name */
    public int f26328f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c0 f26329g;

    public a0(c0 c0Var) {
        this.f26329g = c0Var;
        this.f26326d = c0Var.f26434h.f26334g;
        this.f26328f = c0Var.f26433g;
    }

    public final b0 a() {
        b0 b0Var = this.f26326d;
        c0 c0Var = this.f26329g;
        if (b0Var == c0Var.f26434h) {
            throw new NoSuchElementException();
        }
        if (c0Var.f26433g != this.f26328f) {
            throw new ConcurrentModificationException();
        }
        this.f26326d = b0Var.f26334g;
        this.f26327e = b0Var;
        return b0Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f26326d != this.f26329g.f26434h;
    }

    @Override // java.util.Iterator
    public final void remove() {
        b0 b0Var = this.f26327e;
        if (b0Var == null) {
            throw new IllegalStateException();
        }
        c0 c0Var = this.f26329g;
        c0Var.d(b0Var, true);
        this.f26327e = null;
        this.f26328f = c0Var.f26433g;
    }
}
