package com.tencent.mm.plugin.appbrand.pip;

import android.graphics.Point;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/pip/z0;", "Lcom/tencent/mm/plugin/appbrand/pip/f1;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Landroid/graphics/Point;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class z0 extends f1 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        Point point = null;
        if (iPCString == null || rVar == null) {
            m2.s("MicroMsg.AppBrand.AppBrandPipStablePosLogicWC", "GetStablePosTask#invoke, data: " + iPCString + ", callback: " + rVar, null);
            return;
        }
        b1 b1Var = (b1) ((oh5.n) this.f82363d).getValue();
        String value = iPCString.f64406d;
        kotlin.jvm.internal.o.f(value, "value");
        d1 d1Var = (d1) b1Var;
        d1Var.getClass();
        h21.u uVar = d1Var.f82353a;
        String strG0 = uVar != null ? uVar.G0(value.concat("#PipStablePos"), null) : null;
        if (strG0 == null) {
            m2.s("MicroMsg.AppBrand.AppBrandPipStablePosLogicWC", "PipStablePosStorage#get, pointStr is null", null);
        } else {
            List listB0 = wk5.n0.b0(strG0, new String[]{","}, false, 0, 6, null);
            if (2 != listB0.size()) {
                m2.s("MicroMsg.AppBrand.AppBrandPipStablePosLogicWC", "PipStablePosStorage#unmarshalPoint, size is not 2", null);
            } else {
                Integer numG = wk5.h0.g((String) listB0.get(0));
                Integer numG2 = wk5.h0.g((String) listB0.get(1));
                if (numG == null || numG2 == null) {
                    m2.s("MicroMsg.AppBrand.AppBrandPipStablePosLogicWC", "PipStablePosStorage#unmarshalPoint, x: " + numG + ", y: " + numG2, null);
                } else {
                    point = new Point(numG.intValue(), numG2.intValue());
                }
            }
        }
        Objects.toString(point);
        rVar.a(point);
    }
}
