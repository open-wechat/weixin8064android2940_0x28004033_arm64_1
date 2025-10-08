package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import java.util.LinkedList;
import wq4.lx6;
import wq4.nz2;
import wq4.oz2;

/* loaded from: classes6.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oz2 f88997d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(oz2 oz2Var) {
        super(0);
        this.f88997d = oz2Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList<nz2> ReqInfo = this.f88997d.f406913n;
        kotlin.jvm.internal.o.f(ReqInfo, "ReqInfo");
        for (nz2 nz2Var : ReqInfo) {
            lx6 lx6Var = new lx6();
            lx6Var.f404499d = nz2Var.f406145e;
            lx6Var.f404501f = nz2Var.f406151n;
            sj4.n nVar = sj4.n.f356857a;
            lx6Var.f404500e = ((Number) ((oh5.n) sj4.n.f356860d).getValue()).intValue();
            lx6Var.f404506n = nz2Var instanceof u ? ((u) nz2Var).f89067v : "";
            byte[] byteArray = lx6Var.toByteArray();
            y3 y3Var = sj4.n.f356858b;
            ((r4) y3Var.i()).D(lx6Var.f404499d, byteArray);
            String str = lx6Var.f404506n;
            if (!(str == null || str.length() == 0)) {
                ((r4) y3Var.i()).D(lx6Var.f404506n, byteArray);
            }
        }
        return oh5.f0.f319900a;
    }
}
