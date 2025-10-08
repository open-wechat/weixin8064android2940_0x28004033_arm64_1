package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import kotlin.Metadata;
import org.json.JSONObject;
import wq4.vi2;
import wq4.zg0;
import wq4.zx3;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/zh;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes3.dex */
public final class zh implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        String string;
        IPCString iPCString = (IPCString) obj;
        if (iPCString == null || com.tencent.mm.sdk.platformtools.x8.K0(iPCString.f64406d)) {
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareProductWxaCoverWidget", "createWidget data:" + iPCString.f64406d, null);
            JSONObject jSONObject = new JSONObject(iPCString.f64406d);
            String string2 = jSONObject.getString("feedId");
            String string3 = jSONObject.getString("nonceId");
            long jY = ah0.v.Y(string2);
            String strOptString = jSONObject.optString("lastGMsgId");
            String str = "";
            if (strOptString == null) {
                strOptString = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareProductWxaCoverWidget", "feedId:" + ah0.v.t(jY) + ", nonceId:" + string3 + ", lastGMsgId:" + strOptString, null);
            String strLc = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).lc(2, 3, 65);
            Intent intent = new Intent();
            intent.putExtra("key_enter_live_param_visitor_enter_scene", 1);
            md2.w wVar = md2.w.f304256a;
            vi2 vi2Var = md2.w.f304258c;
            if (vi2Var != null && (string = vi2Var.getString(17)) != null) {
                intent.putExtra("key_enter_live_param_ecsource", string);
            }
            zx3 zx3Var = new zx3();
            zx3Var.set(0, Long.valueOf(jY));
            zx3Var.set(1, 0L);
            zx3Var.set(2, string3);
            zx3Var.set(3, "");
            zx3Var.set(4, "");
            zx3Var.set(5, "");
            zx3Var.set(6, null);
            zg0 zg0Var = new zg0();
            zg0Var.set(0, strLc);
            zg0Var.set(1, "");
            zg0Var.set(3, -1);
            zg0Var.set(4, -1);
            zg0Var.set(5, 1);
            zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((v52.f1) e0Var).sa(context, intent, zx3Var, true, zg0Var, new yh(intent, strOptString));
            vi2 vi2Var2 = md2.w.f304258c;
            if (vi2Var2 != null) {
                String string4 = vi2Var2.getString(0);
                if (string4 != null) {
                    str = string4;
                }
                wVar.i(vi2Var2, "enter_live", wVar.b(vi2Var2, str, 1));
            }
        } catch (Throwable unused) {
        }
        if (rVar != null) {
            rVar.a(new IPCVoid());
        }
    }
}
