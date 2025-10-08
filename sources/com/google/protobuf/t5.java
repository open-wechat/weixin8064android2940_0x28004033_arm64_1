package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes14.dex */
public class t5 {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f27162a;

    /* renamed from: b, reason: collision with root package name */
    public Map.Entry f27163b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f27164c;

    public t5(u5 u5Var, boolean z16, o5 o5Var) {
        Iterator itR = u5Var.f27194d.r();
        this.f27162a = itR;
        if (itR.hasNext()) {
            this.f27163b = (Map.Entry) itR.next();
        }
        this.f27164c = z16;
    }

    public void a(int i16, k0 k0Var) {
        while (true) {
            Map.Entry entry = this.f27163b;
            if (entry == null || ((b4) entry.getKey()).f26525e.f27179f >= i16) {
                return;
            }
            b4 b4Var = (b4) this.f27163b.getKey();
            if (this.f27164c && b4Var.s0() == vb.MESSAGE && !b4Var.l1()) {
                Map.Entry entry2 = this.f27163b;
                boolean z16 = entry2 instanceof b7;
                u1 u1Var = b4Var.f26525e;
                if (z16) {
                    int i17 = u1Var.f27179f;
                    s.e.a(((b7) entry2).f26542d.getValue());
                    throw null;
                }
                k0Var.M(u1Var.f27179f, (k8) entry2.getValue());
            } else {
                b5.y(b4Var, this.f27163b.getValue(), k0Var);
            }
            Iterator it = this.f27162a;
            if (it.hasNext()) {
                this.f27163b = (Map.Entry) it.next();
            } else {
                this.f27163b = null;
            }
        }
    }
}
