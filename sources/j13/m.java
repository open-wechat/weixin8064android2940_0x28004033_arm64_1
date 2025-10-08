package j13;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.app.l2;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.luckymoney.model.f6;
import com.tencent.mm.plugin.luckymoney.model.o0;
import com.tencent.mm.plugin.luckymoney.model.t3;
import com.tencent.mm.plugin.luckymoney.model.v4;
import com.tencent.mm.plugin.luckymoney.model.x3;
import com.tencent.mm.plugin.luckymoney.model.y0;
import com.tencent.mm.plugin.luckymoney.model.y3;
import com.tencent.mm.plugin.luckymoney.model.z3;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.app.o5;
import com.tencent.mm.pluginsdk.res.downloader.checkresupdate.k0;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import cs.u0;
import ds.s0;
import java.util.ArrayList;
import rd5.t0;
import rg0.j1;
import rw.r;

@cv4.b
/* loaded from: classes10.dex */
public class m extends w implements l2 {

    /* renamed from: q */
    public static int f276047q = -1;

    /* renamed from: d */
    public y0 f276048d;

    /* renamed from: e */
    public v4 f276049e;

    /* renamed from: f */
    public y3 f276050f;

    /* renamed from: g */
    public x3 f276051g;

    /* renamed from: h */
    public z3 f276052h;

    /* renamed from: i */
    public f6 f276053i;

    /* renamed from: m */
    public final ma5.i f276054m = new ma5.i(new e(this));

    /* renamed from: n */
    public final ma5.i f276055n = new ma5.i(new f(this));

    /* renamed from: o */
    public final ma5.i f276056o = new ma5.i(new g(this));

    /* renamed from: p */
    public final ma5.i f276057p = new ma5.i(new h(this));

    public m() {
        z7 z7VarA = z7.a(Ca());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            return;
        }
        z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
        if (z2VarO2.a()) {
            z2VarO2.f199952a.t(z2VarO2.f199953b);
        }
    }

    public static m ma() {
        return (m) n0.c(m.class);
    }

    public f23.b Ba() {
        return (f23.b) this.f276055n.a();
    }

    public String Ca() {
        if (!j1.a()) {
            return "";
        }
        return py2.a.a() + "luckymoney";
    }

    public f23.d Fa() {
        return (f23.d) this.f276056o.a();
    }

    public void Ia(String str) {
        ((t0) t0.f344539d).h(new j(this, str), "update_hb_red_flag");
    }

    public y0 aa() {
        m2.j("MicroMsg.SubCoreLuckyMoney", "getConfigMgr()", null);
        j1.b().c();
        if (ma().f276048d == null) {
            ma().f276048d = new y0();
        }
        return ma().f276048d;
    }

    public x3 da() {
        m2.j("MicroMsg.SubCoreLuckyMoney", "getConfigMgrHK()", null);
        j1.b().c();
        if (ma().f276051g == null) {
            ma().f276051g = new x3();
        }
        return ma().f276051g;
    }

    public y3 fa() {
        m2.j("MicroMsg.SubCoreLuckyMoney", "getConfigMgrLive()", null);
        j1.b().c();
        if (ma().f276050f == null) {
            ma().f276050f = new y3();
        }
        return ma().f276050f;
    }

    public v4 ga() {
        m2.j("MicroMsg.SubCoreLuckyMoney", "getConfigMgrUnion()", null);
        j1.b().c();
        if (ma().f276049e == null) {
            ma().f276049e = new v4();
        }
        return ma().f276049e;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        String str = t3.f136910d;
        g0 g0Var = g0.INSTANCE;
        g0Var.y(991, 18);
        ((qw.a) ((r) n0.c(r.class))).aa(58);
        g0Var.y(991, 24);
        ((qw.a) ((r) n0.c(r.class))).aa(104);
        ArrayList arrayList = new ArrayList();
        arrayList.add(182);
        arrayList.add(193);
        ((qw.a) ((r) n0.c(r.class))).getClass();
        j1.n().f345592b.g(new k0(arrayList));
        x.INSTANCE.a(this);
        try {
            oh5.g gVar = t13.g.f360236a;
        } catch (Exception e16) {
            m2.e("MicroMsg.SubCoreLuckyMoney", "[onAccountInitialized] pay db inital failed \uff1a %s ", e16.getMessage());
        }
        j1.i();
        boolean z16 = System.currentTimeMillis() - j1.u().d().s(352276, 0L) >= 43200000;
        boolean z17 = j1.b().f345548f.f345561a;
        m2.j("MicroMsg.SubCoreLuckyMoney", "isTime=" + z16 + ", isUpdate=" + z17, null);
        if (z17 || z16) {
            m2.j("MicroMsg.SubCoreLuckyMoney", "get service applist", null);
            s0 s0Var = (s0) n0.c(s0.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ((u0) s0Var).getClass();
            o5.c().e(context2);
        }
        this.f276053i = new f6();
        IListener iListener = o0.f136815a;
        r6 r6Var = new r6(vj0.b.D() + "wallet/luckyMoneyEffect/");
        if (r6Var.w() && r6Var.m()) {
            m2.j("MicroMsg.LuckMoneyEffectResourceMgr", "delete unused files: %s", Boolean.valueOf(w6.g(r6Var.t(), true)));
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        ((u0) ((s0) n0.c(s0.class))).getClass();
        o5 o5VarC = o5.c();
        o5VarC.getClass();
        if (j1.a()) {
            o5VarC.f178761a = false;
            o5VarC.f178762b = false;
        }
        x.INSTANCE.p(this);
        synchronized (this) {
            this.f276052h = null;
        }
        f6 f6Var = this.f276053i;
        if (f6Var != null) {
            f6Var.f136650h.dead();
            if (f6Var.f136647e != null) {
                j1.i();
                j1.n().f345592b.d(f6Var.f136647e);
                f6Var.f136647e = null;
            }
            if (f6Var.f136648f != null) {
                j1.i();
                j1.n().f345592b.d(f6Var.f136648f);
                f6Var.f136648f = null;
            }
        }
        IListener iListener = o0.f136815a;
        m2.j("MicroMsg.LuckMoneyEffectResourceMgr", "unInit", null);
        o0.f136815a.dead();
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        ((t0) t0.f344539d).h(new k(this), "check_hb_red_flag_background");
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
    }

    public f23.f sa() {
        return (f23.f) this.f276057p.a();
    }

    public synchronized z3 ya() {
        if (this.f276052h == null) {
            this.f276052h = new z3();
        }
        return this.f276052h;
    }
}
