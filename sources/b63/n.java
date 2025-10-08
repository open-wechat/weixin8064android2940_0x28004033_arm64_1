package b63;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.OpenimDimissionSucceedStruct;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mx0.b0;
import ox0.i2;
import p53.h1;
import r53.i3;
import wq4.b4;
import yy0.j1;

/* loaded from: classes7.dex */
public class n extends a63.q implements h1 {

    /* renamed from: d */
    public static final Map f12795d = new ConcurrentHashMap();

    public static boolean l(long j16) {
        return ((m) ((ConcurrentHashMap) f12795d).get(Long.valueOf(j16))) != null;
    }

    public static void o(long j16, int i16) {
        m mVar = (m) ((ConcurrentHashMap) f12795d).get(Long.valueOf(j16));
        if (mVar == null) {
            m2.e("MicroMsg.SysMsgTemp.HandlerNewSuccedContactWindowReceived", "openImDimissionSucceedReport info is null.(msgId:%s action:%s)", Long.valueOf(j16), Integer.valueOf(i16));
        } else {
            p(mVar, i16);
        }
    }

    public static void p(m mVar, int i16) {
        if (mVar == null) {
            m2.e("MicroMsg.SysMsgTemp.HandlerNewSuccedContactWindowReceived", "openImDimissionSucceedReport info is null.(action:%s)", Integer.valueOf(i16));
            return;
        }
        OpenimDimissionSucceedStruct openimDimissionSucceedStruct = new OpenimDimissionSucceedStruct();
        openimDimissionSucceedStruct.f56896d = openimDimissionSucceedStruct.b("ResignationWorkUsername", mVar.f12790a, true);
        openimDimissionSucceedStruct.f56897e = openimDimissionSucceedStruct.b("TakeOverWorkUsername", mVar.f12791b, true);
        openimDimissionSucceedStruct.f56898f = openimDimissionSucceedStruct.b("WorkEnterpriseDescId", mVar.f12792c, true);
        openimDimissionSucceedStruct.f56899g = openimDimissionSucceedStruct.b("WorkEnterpriseName", mVar.f12793d, true);
        openimDimissionSucceedStruct.f56900h = openimDimissionSucceedStruct.b("SessionId", mVar.f12794e, true);
        openimDimissionSucceedStruct.f56901i = i16;
        openimDimissionSucceedStruct.k();
    }

    @Override // p53.h1
    public void I9(String str, Map map, p0 p0Var) {
        n(str, map, p0Var);
    }

    @Override // a63.q, p53.h1
    public void Nd(String str, Map map, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        super.Nd(str, map, bundle, weakReference, weakReference2);
    }

    @Override // a63.q
    public void f(String str, Map map, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        String strB = b(map, "new_link_succeed_contact");
        if (x8.K0(strB)) {
            m2.e("MicroMsg.SysMsgTemp.HandlerNewSuccedContactWindowReceived", "onClickLinkImp head is null.", null);
            return;
        }
        long j16 = bundle.getLong("msg_id");
        m mVarQ = (m) ((ConcurrentHashMap) f12795d).get(Long.valueOf(j16));
        if (mVarQ == null) {
            mVarQ = q(j16, map, strB);
        }
        if (x8.D0(str, "link_profile")) {
            p(mVarQ, 2);
        } else if (x8.D0(str, "new_link_succeed_contact")) {
            p(mVarQ, 5);
        }
    }

    public void n(String str, Map map, p0 p0Var) {
        b4 b4Var = p0Var.f66635a;
        String strG = j1.g(b4Var.f395284e);
        i8 i8VarH2 = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().H2(strG, b4Var.f395294r);
        String strB = b(map, "new_link_succeed_contact");
        if (x8.K0(strB)) {
            m2.e("MicroMsg.SysMsgTemp.HandlerNewSuccedContactWindowReceived", "onReceivedImp head is null.(%s %s)", strG, Long.valueOf(i8VarH2.P0()));
        } else {
            p(q(i8VarH2.getMsgId(), map, strB), 1);
        }
    }

    public m q(long j16, Map map, String str) {
        String str2 = (String) map.get(str + ".origin_username");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get(str + ".heir_username");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) map.get(str + ".succeed_ticket");
        String str5 = str4 != null ? str4 : "";
        m mVar = new m();
        mVar.f12790a = str2;
        mVar.f12791b = str3;
        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(str2, true);
        mVar.f12792c = d3VarN.O0();
        mVar.f12793d = ((i2) ((b0) n0.c(b0.class))).Na(d3VarN.V0(), d3VarN.O0());
        mVar.f12794e = str5;
        ((ConcurrentHashMap) f12795d).put(Long.valueOf(j16), mVar);
        return mVar;
    }
}
