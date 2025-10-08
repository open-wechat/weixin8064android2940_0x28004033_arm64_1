package com.tencent.mm.plugin.wear.model;

import java.util.HashMap;

/* loaded from: classes10.dex */
public class b0 {

    /* renamed from: b, reason: collision with root package name */
    public static int f171379b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f171380a = new HashMap();

    public synchronized a0 a(String str) {
        if (this.f171380a.containsKey(str)) {
            return (a0) ((a0) this.f171380a.get(str)).clone();
        }
        int i16 = f171379b + 1;
        f171379b = i16;
        a0 a0Var = new a0();
        a0Var.f171373a = str;
        a0Var.f171374b = i16;
        a0Var.f171377e = z.INIT;
        this.f171380a.put(str, a0Var);
        return (a0) a0Var.clone();
    }
}
