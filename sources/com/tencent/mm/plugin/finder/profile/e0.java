package com.tencent.mm.plugin.finder.profile;

import cl2.l0;
import com.tencent.mm.plugin.finder.feed.ol;
import sf2.j5;
import wq4.d92;
import wq4.fx0;
import wq4.qg2;

/* loaded from: classes2.dex */
public final class e0 extends l0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(fx0 source) {
        super(source);
        kotlin.jvm.internal.o.g(source, "source");
    }

    @Override // cl2.l0
    public j5 a() {
        qg2 qg2Var;
        fx0 data = this.f24708a;
        kotlin.jvm.internal.o.g(data, "data");
        if (!(data.getInteger(5) == 3) || (qg2Var = (qg2) data.getCustom(7)) == null) {
            return null;
        }
        ol olVar = ol.f102801a;
        d92 d92Var = new d92();
        d92Var.set(0, 4);
        d92Var.set(4, qg2Var);
        return olVar.b(d92Var);
    }

    public e0(int i16, qg2 finderPoiInfo) {
        kotlin.jvm.internal.o.g(finderPoiInfo, "finderPoiInfo");
        fx0 fx0Var = this.f24708a;
        fx0Var.set(0, Integer.valueOf(i16));
        fx0Var.set(7, finderPoiInfo);
        fx0Var.set(5, 3);
    }
}
