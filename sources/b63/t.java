package b63;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.lang.ref.WeakReference;
import java.util.Map;
import p53.h1;
import r53.i3;
import r53.t3;
import wq4.b4;
import yy0.j1;

/* loaded from: classes7.dex */
public class t extends a63.q implements h1 {
    @Override // p53.h1
    public void I9(String str, Map map, p0 p0Var) {
        l(str, map, p0Var);
    }

    @Override // a63.q, p53.h1
    public void Nd(String str, Map map, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        super.Nd(str, map, bundle, weakReference, weakReference2);
    }

    @Override // a63.q
    public void f(String str, Map map, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        if (x8.K0(b(map, "link_history"))) {
            m2.e("MicroMsg.SysMsgTemp.HandlerProfileWithRevokeReceived", "onClickLinkImp head is null.", null);
        }
    }

    public void l(String str, Map map, p0 p0Var) {
        b4 b4Var = p0Var.f66635a;
        String strG = j1.g(b4Var.f395284e);
        i8 i8VarH2 = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().H2(strG, b4Var.f395294r);
        String strB = b(map, "link_history");
        if (x8.K0(strB)) {
            m2.e("MicroMsg.SysMsgTemp.HandlerProfileWithRevokeReceived", "onReceivedImp head(LINK_TYPE_HISTORY) is null.(%s %s)", strG, Long.valueOf(i8VarH2.P0()));
            return;
        }
        ((ap3.e) ((t3) n0.c(t3.class))).getClass();
        fp3.f.g(i8VarH2, map, strB, "tmpl_type_profilewithrevoke", null);
        String str2 = (String) map.get(strB + ".historyid");
        if (str2 == null) {
            str2 = "";
        }
        i8VarH2.l1(str2);
        ((u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(i8VarH2.getMsgId(), i8VarH2, true);
        ((ap3.e) ((t3) n0.c(t3.class))).da(str2, i8VarH2.getMsgId(), i8VarH2.V0());
        m2.j("MicroMsg.SysMsgTemp.HandlerProfileWithRevokeReceived", "onReceivedImp msgId:%s historyId:%s", Long.valueOf(i8VarH2.getMsgId()), str2);
    }
}
