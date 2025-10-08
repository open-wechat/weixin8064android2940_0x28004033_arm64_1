package com.tencent.mm.plugin.scanner.model;

import java.util.Iterator;

/* loaded from: classes13.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f149681d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(l1 l1Var) {
        super(2);
        this.f149681d = l1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean z16;
        n1 decodeInfo = (n1) obj;
        kotlin.jvm.internal.o.g(decodeInfo, "decodeInfo");
        if (decodeInfo.f149668b == 0) {
            Iterator it = this.f149681d.f149647b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsResourceManager", "checkFinish finish", null);
                    z16 = true;
                    break;
                }
                if (((n1) it.next()).f149669c != 2) {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                l1 l1Var = this.f149681d;
                Iterator it5 = l1Var.f149647b.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        l1Var.f149648c = 0;
                        l1Var.f149649d = "ok";
                        break;
                    }
                    int i16 = ((n1) it5.next()).f149668b;
                    if (i16 != 0) {
                        l1Var.f149648c = i16;
                        l1Var.f149649d = i16 != 0 ? i16 == 2 ? "image not exist" : i16 == 3 ? "decode fail" : "unknown error" : "ok";
                    }
                }
                ((rd5.t0) rd5.t0.f344539d).B(new o1(this.f149681d));
            }
        }
        return oh5.f0.f319900a;
    }
}
