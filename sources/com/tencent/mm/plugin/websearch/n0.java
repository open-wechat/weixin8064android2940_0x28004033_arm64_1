package com.tencent.mm.plugin.websearch;

import com.tencent.mm.sdk.platformtools.v9;
import mh4.l2;
import wq4.sv3;
import yb0.g3;

/* loaded from: classes.dex */
public class n0 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f171573d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f171574e;

    public n0(r0 r0Var, int i16) {
        this.f171574e = r0Var;
        this.f171573d = i16;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        if (v9.f182561c) {
            ((rd5.t0) rd5.t0.f344539d).B(new m0(this));
        }
        sv3 sv3VarI = l2.i();
        if (sv3VarI != null) {
            ((cj4.e) ((g3) bv4.n0.c(g3.class))).fa(this.f171573d, this.f171574e.h(sv3VarI).toString());
            return false;
        }
        ((cj4.e) ((g3) bv4.n0.c(g3.class))).fa(this.f171573d, "");
        return false;
    }
}
