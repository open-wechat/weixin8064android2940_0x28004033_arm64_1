package com.tencent.mm.pluginsdk.model;

import java.util.HashMap;

/* loaded from: classes14.dex */
public final class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f179004d;

    /* renamed from: e */
    public final /* synthetic */ int f179005e;

    /* renamed from: f */
    public final /* synthetic */ long f179006f;

    public f0(String str, int i16, long j16) {
        this.f179004d = str;
        this.f179005e = i16;
        this.f179006f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = g0.f179012b;
        String str = this.f179004d;
        c0 c0Var = (c0) map.get(str);
        if (c0Var == null) {
            c0Var = new c0(str);
            map.put(str, c0Var);
        }
        HashMap map2 = c0Var.f178964f;
        int i16 = this.f179005e;
        b0 b0Var = (b0) map2.get(Integer.valueOf(i16));
        if (b0Var == null) {
            b0Var = new b0(c0Var.f178963e, i16);
            map2.put(Integer.valueOf(i16), b0Var);
        }
        if (b0Var.f178953a == 0) {
            b0Var.f178953a = 1;
        }
        long j16 = this.f179006f;
        if (i16 == 1 || i16 == 2) {
            b0Var.a(j16);
        } else {
            b0Var.a(j16);
        }
    }
}
