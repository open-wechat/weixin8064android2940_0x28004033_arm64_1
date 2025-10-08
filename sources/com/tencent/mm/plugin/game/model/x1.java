package com.tencent.mm.plugin.game.model;

import java.io.IOException;
import vv2.w5;

/* loaded from: classes9.dex */
public class x1 extends t1 {

    /* renamed from: a, reason: collision with root package name */
    public final vv2.a2 f132078a;

    /* renamed from: b, reason: collision with root package name */
    public vv2.j3 f132079b;

    /* renamed from: c, reason: collision with root package name */
    public w1 f132080c;

    /* renamed from: d, reason: collision with root package name */
    public vv2.c1 f132081d;

    /* renamed from: e, reason: collision with root package name */
    public w5 f132082e;

    /* renamed from: f, reason: collision with root package name */
    public vv2.h1 f132083f;

    public x1(vv2.a2 a2Var, boolean z16) {
        if (a2Var == null) {
            this.f132078a = new vv2.a2();
        } else {
            this.f132078a = a2Var;
            b(z16);
        }
    }

    public final void b(boolean z16) {
        vv2.h hVar;
        vv2.h hVar2;
        vv2.a2 a2Var = this.f132078a;
        if (a2Var != null) {
            this.f132079b = a2Var.f386267g;
            vv2.z0 z0Var = a2Var.f386264d;
            if (z0Var != null && (hVar2 = z0Var.f386928d) != null) {
                w1 w1Var = new w1();
                this.f132080c = w1Var;
                w1Var.f132066a = t1.a(hVar2);
                w1 w1Var2 = this.f132080c;
                b bVar = w1Var2.f132066a;
                if (bVar != null) {
                    bVar.f131774c2 = a2Var.f386264d.f386931g;
                    bVar.f131779h2 = 10;
                    bVar.f131780i2 = 1002;
                    bVar.f131781j2 = 1;
                }
                vv2.z0 z0Var2 = a2Var.f386264d;
                w1Var2.f132067b = z0Var2.f386930f;
                w1Var2.f132068c = z0Var2.f386929e;
                w1Var2.f132069d = a2Var.f386266f;
            }
            this.f132081d = a2Var.f386265e;
            this.f132082e = a2Var.f386268h;
            this.f132083f = a2Var.f386269i;
        }
        if (a2Var == null || !z16) {
            return;
        }
        vv2.z0 z0Var3 = a2Var.f386264d;
        if (z0Var3 != null && (hVar = z0Var3.f386928d) != null) {
            aw2.n.b(t1.a(hVar));
        }
        ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).aa().a(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }

    public x1(byte[] bArr, boolean z16) {
        vv2.a2 a2Var = new vv2.a2();
        this.f132078a = a2Var;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        try {
            a2Var.parseFrom(bArr);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GamePBDataIndex4", "Parsing Failed: %s", e16.getMessage());
        }
        b(z16);
    }
}
