package com.tencent.mm.ui.chatting.component;

import android.content.Context;
import java.util.Map;

/* loaded from: classes7.dex */
public class dh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f187267d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f187268e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f187269f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f187270g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f187271h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f187272i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f187273m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f187274n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f187275o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Map f187276p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ r53.l3 f187277q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Context f187278r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ ch f187279s;

    public dh(ch chVar, boolean z16, String str, com.tencent.mm.storage.d3 d3Var, String str2, boolean z17, String str3, String str4, String str5, int i16, Map map, r53.l3 l3Var, Context context) {
        this.f187279s = chVar;
        this.f187267d = z16;
        this.f187268e = str;
        this.f187269f = d3Var;
        this.f187270g = str2;
        this.f187271h = z17;
        this.f187272i = str3;
        this.f187273m = str4;
        this.f187274n = str5;
        this.f187275o = i16;
        this.f187276p = map;
        this.f187277q = l3Var;
        this.f187278r = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        r53.l3 l3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SendTextComponent", "doSendMessage begin send txt msg", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f187279s.f186947d == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUI.SendTextComponent", "NULL == mChattingContext", null);
            return;
        }
        com.tencent.mm.plugin.report.service.f0.a(20);
        boolean z16 = this.f187267d;
        String str = this.f187270g;
        if (z16) {
            nt0.n8.e().g(new pu0.b(this.f187268e, this.f187269f.h1(), str));
            return;
        }
        if (this.f187271h) {
            nt0.ub.d().a(10076, 1);
        }
        String str2 = this.f187272i;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.SendTextComponent", "toUser is null or nil!", null);
            return;
        }
        int iA = nt0.b2.A(str2);
        String str3 = this.f187273m;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUI.SendTextComponent", "tempUser is null", null);
            return;
        }
        boolean zA = dv0.v1.a(str3);
        Map map = this.f187276p;
        int i16 = this.f187275o;
        String str4 = this.f187274n;
        if (zA) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SendTextComponent", "use ppc send Msg", null);
            dv0.t1 t1VarA = dv0.u1.a(str3);
            t1VarA.f216434e = iA;
            t1VarA.f216435f = i16;
            t1VarA.e(str4);
            t1VarA.h(str3);
            t1VarA.f216437h = map;
            t1VarA.b();
        } else {
            dv0.t1 t1VarA2 = dv0.u1.a(str3);
            t1VarA2.f216434e = iA;
            t1VarA2.f216435f = i16;
            t1VarA2.e(str4);
            t1VarA2.h(str3);
            t1VarA2.f216437h = map;
            t1VarA2.f216438i = 5;
            dv0.o1 o1VarA = t1VarA2.a();
            com.tencent.mm.modelbase.n1 n1Var = o1VarA.f216394a;
            if ((n1Var instanceof dv0.t0) && (l3Var = this.f187277q) != null) {
                ((dv0.t0) n1Var).f216429q = l3Var;
            }
            o1VarA.a();
        }
        if (com.tencent.mm.storage.d3.c4(str2)) {
            nt0.n8.e().g(new lp3.f0(vn.w0.l(), str + " key " + com.tencent.mm.storage.i9.e0() + " local key " + com.tencent.mm.storage.i9.s0() + "NetType:" + com.tencent.mm.sdk.platformtools.w4.l(this.f187278r) + " hasNeon: " + vn.t.e() + " isArmv6: " + vn.t.f() + " isArmv7: " + vn.t.g(), 0));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SendTextComponent", "doSendMessage end cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
