package com.tencent.mm.plugin.messenger.foundation;

import com.tencent.mm.autogen.mmdata.rpt.AndroidMsgDelayMonitorStruct;
import nt0.kc;
import wq4.b4;
import wq4.d66;

/* loaded from: classes14.dex */
public class m1 extends de5.n {

    /* renamed from: d */
    public final /* synthetic */ Object f139899d;

    /* renamed from: e */
    public final /* synthetic */ int f139900e;

    /* renamed from: f */
    public final /* synthetic */ b4 f139901f;

    public m1(n1 n1Var, Object obj, int i16, b4 b4Var) {
        this.f139899d = obj;
        this.f139900e = i16;
        this.f139901f = b4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b4 b4Var = this.f139901f;
        String username = yy0.j1.g(b4Var.f395284e);
        long j16 = b4Var.f395294r;
        long j17 = b4Var.f395291o;
        int i16 = b4Var.f395286g;
        kotlin.jvm.internal.o.g(username, "username");
        ss4.f fVarCa = ((mo3.h) ((ss4.e) bv4.n0.c(ss4.e.class))).Ca();
        if (kc.c() - w53.a.f389059a < 600000) {
            return;
        }
        Object obj = this.f139899d;
        if (!(obj instanceof dv0.x) || kotlin.jvm.internal.o.b(username, nt0.w1.s()) || nt0.b2.E(username) || kotlin.jvm.internal.o.b(username, "weixin") || nt0.e2.h(username) || i16 > 100) {
            return;
        }
        dv0.x xVar = (dv0.x) obj;
        String str = xVar.f216453d.f397198m;
        char c16 = 0;
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        String str2 = w53.a.f389060b;
        d66 d66Var = xVar.f216453d;
        if (kotlin.jvm.internal.o.b(str2, d66Var.f397198m)) {
            return;
        }
        String str3 = d66Var.f397198m;
        if (str3 == null) {
            str3 = "";
        }
        w53.a.f389060b = str3;
        long jE = kc.e() - j17;
        if (jE > 1800) {
            c16 = 1;
        } else if (jE > 900) {
            c16 = 2;
        } else if (jE > 300) {
            c16 = 3;
        }
        if (c16 == 0) {
            return;
        }
        AndroidMsgDelayMonitorStruct androidMsgDelayMonitorStruct = new AndroidMsgDelayMonitorStruct();
        androidMsgDelayMonitorStruct.f52396d = i16;
        androidMsgDelayMonitorStruct.f52410r = androidMsgDelayMonitorStruct.b("MsgSvrId", String.valueOf(j16), true);
        androidMsgDelayMonitorStruct.f52398f = androidMsgDelayMonitorStruct.b("MsgTalker", username, true);
        androidMsgDelayMonitorStruct.f52397e = jE;
        androidMsgDelayMonitorStruct.f52400h = fVarCa.y();
        androidMsgDelayMonitorStruct.f52401i = fVarCa.k();
        androidMsgDelayMonitorStruct.f52402j = fVarCa.r();
        androidMsgDelayMonitorStruct.f52404l = fVarCa.o();
        androidMsgDelayMonitorStruct.f52405m = fVarCa.s();
        androidMsgDelayMonitorStruct.f52403k = fVarCa.m();
        androidMsgDelayMonitorStruct.f52406n = fVarCa.p();
        androidMsgDelayMonitorStruct.f52407o = fVarCa.t();
        float f16 = 100;
        androidMsgDelayMonitorStruct.f52409q = fi5.d.b(fVarCa.x() * f16);
        androidMsgDelayMonitorStruct.f52408p = fi5.d.b(fVarCa.A() * f16);
        androidMsgDelayMonitorStruct.f52399g = 3L;
        androidMsgDelayMonitorStruct.f52411s = androidMsgDelayMonitorStruct.b("ExtInfo", w53.a.f389060b + ';' + this.f139900e + ';' + j17, true);
        androidMsgDelayMonitorStruct.k();
        androidMsgDelayMonitorStruct.o();
        w53.a.f389059a = kc.c();
    }
}
