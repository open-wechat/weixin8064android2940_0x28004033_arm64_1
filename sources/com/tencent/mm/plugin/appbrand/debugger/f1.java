package com.tencent.mm.plugin.appbrand.debugger;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.od3;

/* loaded from: classes8.dex */
public class f1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f73316a;

    public f1(g1 g1Var) {
        this.f73316a = g1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        od3 od3Var = (od3) obj;
        if (od3Var == null) {
            m2.e("MicroMsg.RemoteDebugJsEngine", "getsubbusinessinfo cgi failed, null response", null);
        } else {
            int i16 = od3Var.BaseResponse.f403044d;
            if (i16 != 0) {
                m2.e("MicroMsg.RemoteDebugJsEngine", "getsubbusinessinfo cgi failed, errCode = %d, errMsg = %s, rr.resp = %b", Integer.valueOf(i16), od3Var.BaseResponse.f403045e, Boolean.FALSE);
            } else {
                a1 a1Var = this.f73316a.f73325d;
                String str = od3Var.f406492d;
                synchronized (a1Var) {
                    a1Var.f73176c = str;
                }
                m2.j("MicroMsg.RemoteDebugJsEngine", "loginTicket %s", od3Var.f406492d);
                kd1.c cVar = this.f73316a.f73328g.f73416a;
                if (cVar == null ? false : cVar.isOpen()) {
                    if (TextUtils.isEmpty(this.f73316a.f73325d.f73197x)) {
                        g1.v(this.f73316a);
                    } else {
                        m2.j("MicroMsg.RemoteDebugJsEngine", "connect with wsEndpoint", null);
                    }
                }
            }
        }
        return null;
    }
}
