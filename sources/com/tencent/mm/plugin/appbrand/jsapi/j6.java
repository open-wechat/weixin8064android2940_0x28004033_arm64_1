package com.tencent.mm.plugin.appbrand.jsapi;

import android.util.Pair;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;
import wq4.f96;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/j6;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/plugin/appbrand/jsapi/JsApiGetWeAppNewTipsInfo$NewTipInfo;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes8.dex */
public final class j6 implements com.tencent.mm.ipcinvoker.j {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        Pair pairC = jc3.i.ga().c(new nc3.c(iPCString != null ? iPCString.f64406d : null));
        f96 f96Var = (f96) pairC.second;
        if (f96Var == null) {
            if (rVar != null) {
                rVar.a(null);
                return;
            }
            return;
        }
        com.tencent.mm.plugin.newtips.model.q qVar = (com.tencent.mm.plugin.newtips.model.q) pairC.first;
        if (qVar == com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_NONE || f96Var == null) {
            if (rVar != null) {
                rVar.a(null);
            }
        } else if (rVar != null) {
            if (qVar != null) {
                int i16 = qVar.f143563e;
                String str = f96Var != null ? f96Var.f398895e : null;
                String str2 = str == null ? "" : str;
                String str3 = f96Var != null ? f96Var.f398896f : null;
                String str4 = str3 == null ? "" : str3;
                int i17 = f96Var != null ? f96Var.f398908u : 0;
                jsApiGetWeAppNewTipsInfo$NewTipInfo = f96Var != null ? f96Var.f398909v : null;
                jsApiGetWeAppNewTipsInfo$NewTipInfo = new JsApiGetWeAppNewTipsInfo$NewTipInfo(i16, str2, str4, i17, jsApiGetWeAppNewTipsInfo$NewTipInfo == null ? "" : jsApiGetWeAppNewTipsInfo$NewTipInfo);
            }
            rVar.a(jsApiGetWeAppNewTipsInfo$NewTipInfo);
        }
    }
}
