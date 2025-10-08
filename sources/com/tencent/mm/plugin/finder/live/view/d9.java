package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONObject;
import wq4.cu2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/d9;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class d9 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        cu2 cu2Var;
        tb2.e eVar;
        bh0.a aVar;
        Object next;
        IPCString iPCString = (IPCString) obj;
        if (iPCString == null || com.tencent.mm.sdk.platformtools.x8.K0(iPCString.f64406d)) {
            return;
        }
        qb2.nc ncVar = qb2.nc.f334681a;
        k0 k0Var = qb2.nc.f334687d;
        cu2 cu2Var2 = null;
        Context context = k0Var != null ? k0Var.getContext() : null;
        if (md2.k4.f304092a.A1()) {
            if (context != null) {
                tw4.u7.makeText(context, context.getResources().getString(R.string.day), 0).show();
                return;
            }
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveProductRecordPlayWidget", "createWidget data:" + iPCString.f64406d, null);
            JSONObject jSONObject = new JSONObject(iPCString.f64406d);
            long j16 = jSONObject.getLong("productId");
            long j17 = jSONObject.getLong("replayId");
            String string = jSONObject.getString("session");
            String string2 = jSONObject.getString("jumpId");
            zd2.c6 c6Var = (zd2.c6) ncVar.i(zd2.c6.class);
            if (c6Var == null || (aVar = c6Var.f443652o) == null) {
                cu2Var = null;
            } else {
                List listB = aVar.b(c9.f109831d);
                ArrayList arrayList = new ArrayList(ph5.d0.q(listB, 10));
                Iterator it = ((ArrayList) listB).iterator();
                while (it.hasNext()) {
                    sf2.j5 j5Var = (sf2.j5) it.next();
                    kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.ShopWindowShelfProductItem");
                    arrayList.add(((qd2.m0) j5Var).f335606v);
                }
                Iterator it5 = arrayList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it5.next();
                        if (((cu2) next).getLong(0) == j16) {
                            break;
                        }
                    }
                }
                cu2Var = (cu2) next;
            }
            String string3 = jSONObject.getString("product_info");
            kotlin.jvm.internal.o.d(string3);
            if (string3.length() > 0) {
                cu2 cu2Var3 = new cu2();
                byte[] bArrC = vc5.e.c(string3);
                if (bArrC != null) {
                    try {
                        cu2Var3.parseFrom(bArrC);
                        cu2Var2 = cu2Var3;
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
                cu2Var = cu2Var2;
            }
            if (cu2Var != null && (eVar = qb2.nc.E) != null && context != null) {
                md2.k4 k4Var = md2.k4.f304092a;
                kotlin.jvm.internal.o.d(string);
                kotlin.jvm.internal.o.d(string2);
                k4Var.l1(context, eVar, j17, cu2Var, 2, string, string2);
            }
        } catch (Throwable unused) {
        }
        if (rVar != null) {
            rVar.a(new IPCVoid());
        }
    }
}
