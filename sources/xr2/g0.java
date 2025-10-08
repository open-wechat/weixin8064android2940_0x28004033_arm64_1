package xr2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import h21.m3;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l0 f427241d;

    /* renamed from: e */
    public final /* synthetic */ yr2.j f427242e;

    public g0(l0 l0Var, yr2.j jVar) {
        this.f427241d = l0Var;
        this.f427242e = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l0 l0Var = this.f427241d;
        l0Var.getClass();
        yr2.j notifyInfo = this.f427242e;
        kotlin.jvm.internal.o.g(notifyInfo, "notifyInfo");
        yr2.n nVarA = yr2.n.f438968c.a();
        nVarA.getClass();
        if (nVarA.f438971b.contains(notifyInfo.field_ForcePushId)) {
            m2.j("ForceNotifyItemMgr", "add info failed, historyIdSet contains " + notifyInfo.field_ForcePushId, null);
        } else if (notifyInfo.field_Type == 0) {
            yr2.m mVar = new yr2.m(nVarA);
            String field_ForcePushId = notifyInfo.field_ForcePushId;
            kotlin.jvm.internal.o.f(field_ForcePushId, "field_ForcePushId");
            if (wk5.i0.l(field_ForcePushId, "@miniapp", false)) {
                ((m3) ((z4) bv4.n0.c(z4.class))).fa(notifyInfo.field_UserName, new cs2.c(notifyInfo, mVar));
            } else {
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(notifyInfo.field_UserName, true);
                StringBuilder sb6 = new StringBuilder("transformMsgItem, forcePushId:");
                sb6.append(notifyInfo.field_ForcePushId);
                sb6.append(" username:");
                sb6.append(notifyInfo.field_UserName);
                sb6.append(" nickname:");
                String strL2 = d3VarN != null ? d3VarN.l2() : null;
                if (strL2 == null) {
                    strL2 = "";
                }
                sb6.append(strL2);
                m2.j("ForceNotifyUtil", sb6.toString(), null);
                String str = notifyInfo.field_ForcePushId;
                String str2 = notifyInfo.field_UserName;
                String strL22 = d3VarN != null ? d3VarN.l2() : null;
                String str3 = strL22 == null ? "" : strL22;
                long j16 = notifyInfo.field_CreateTime;
                String string = a3.f181960a.getString(R.string.fev);
                kotlin.jvm.internal.o.d(str);
                kotlin.jvm.internal.o.d(str2);
                kotlin.jvm.internal.o.d(string);
                mVar.invoke(new yr2.p(str, str2, str3, string, j16, null));
            }
        }
        if (l0Var.sa()) {
            l0Var.Na(false);
        } else {
            l0Var.Pa();
        }
    }
}
