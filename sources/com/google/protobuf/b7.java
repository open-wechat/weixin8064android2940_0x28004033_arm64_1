package com.google.protobuf;

import java.util.Map;

/* loaded from: classes14.dex */
public class b7 implements Map.Entry {

    /* renamed from: d, reason: collision with root package name */
    public final Map.Entry f26542d;

    public b7(Map.Entry entry, a7 a7Var) {
        this.f26542d = entry;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f26542d.getKey();
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        d7 d7Var = (d7) this.f26542d.getValue();
        if (d7Var == null) {
            return null;
        }
        return d7Var.a();
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        if (!(obj instanceof o8)) {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
        d7 d7Var = (d7) this.f26542d.getValue();
        o8 o8Var = d7Var.f26677a;
        d7Var.getClass();
        d7Var.getClass();
        d7Var.f26677a = (o8) obj;
        return o8Var;
    }
}
