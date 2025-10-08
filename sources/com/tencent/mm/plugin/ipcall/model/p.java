package com.tencent.mm.plugin.ipcall.model;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.network.s0;
import com.tencent.mm.plugin.ipcall.ui.IPCallTalkUI;
import com.tencent.mm.plugin.ipcall.ui.i5;
import com.tencent.mm.plugin.ipcall.ui.k6;
import com.tencent.mm.plugin.ipcall.ui.l6;
import com.tencent.mm.plugin.ipcall.ui.z5;
import com.tencent.mm.plugin.voip.model.b2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import nd4.d0;
import nt0.n8;
import tw4.e1;
import wq4.ac5;
import wq4.bc5;
import wq4.lo6;
import wq4.n25;
import wq4.o25;
import wq4.p25;
import wq4.q25;
import wq4.r25;
import wq4.w25;
import wq4.x25;
import wq4.y25;
import yy0.j1;

/* loaded from: classes13.dex */
public class p implements ty2.a, ty2.e {

    /* renamed from: i */
    public o f134019i;

    /* renamed from: u */
    public ty2.g f134028u;

    /* renamed from: d */
    public int f134014d = 0;

    /* renamed from: e */
    public int f134015e = 0;

    /* renamed from: f */
    public int f134016f = 0;

    /* renamed from: g */
    public boolean f134017g = false;

    /* renamed from: h */
    public boolean f134018h = false;

    /* renamed from: v */
    public boolean f134029v = false;

    /* renamed from: w */
    public boolean f134030w = false;

    /* renamed from: x */
    public boolean f134031x = false;

    /* renamed from: y */
    public final s0 f134032y = new n(this);

    /* renamed from: m */
    public final az2.d f134020m = new az2.d();

    /* renamed from: n */
    public final az2.i f134021n = new az2.i();

    /* renamed from: o */
    public final az2.a f134022o = new az2.a();

    /* renamed from: p */
    public final az2.h f134023p = new az2.h();

    /* renamed from: q */
    public final az2.c f134024q = new az2.c();

    /* renamed from: r */
    public final az2.e f134025r = new az2.e();

    /* renamed from: s */
    public final az2.g f134026s = new az2.g();

    /* renamed from: t */
    public final az2.f f134027t = new az2.f();

    @Override // ty2.a
    public void a(int i16, Object obj, int i17, int i18) {
        if (i(i16, obj, i17, i18)) {
            m2.j("MicroMsg.IPCallSvrLogic", "onServiceFailed different room ignore", null);
            return;
        }
        if (i16 == 1) {
            f(false);
            return;
        }
        if (i16 == 6) {
            h(false);
            return;
        }
        if (i16 == 8) {
            g(false);
        } else if (i16 == 3) {
            d(false, i18);
        } else {
            if (i16 != 4) {
                return;
            }
            l(false, i18);
        }
    }

    @Override // ty2.a
    public void b(int i16, Object obj, int i17, int i18) {
        if (i(i16, obj, i17, i18)) {
            m2.j("MicroMsg.IPCallSvrLogic", "onServiceResult different room ignore", null);
            return;
        }
        if (i16 == 1) {
            f(true);
            return;
        }
        if (i16 == 6) {
            h(true);
            return;
        }
        if (i16 == 8) {
            g(true);
        } else if (i16 == 3) {
            d(true, i18);
        } else {
            if (i16 != 4) {
                return;
            }
            l(true, i18);
        }
    }

    public void c() {
        if (this.f134028u.M) {
            m2.e("MicroMsg.IPCallSvrLogic", "cancelIPCall, already accept", null);
        }
        this.f134017g = true;
        m2.j("MicroMsg.IPCallSvrLogic", "cancelIPCall, roomId: %d, inviteId: %d", Integer.valueOf(this.f134028u.f368064a), Integer.valueOf(this.f134028u.f368067d));
        this.f134024q.p();
        this.f134021n.p();
        this.f134022o.j(this.f134028u);
        this.f134026s.j(this.f134028u);
    }

    public final void d(boolean z16, int i16) {
        int i17;
        m2.j("MicroMsg.IPCallSvrLogic", "handleCancel, success: %b", Boolean.valueOf(z16));
        if (z16 || i16 >= 0 || (i17 = this.f134016f) >= 1) {
            return;
        }
        int i18 = i17 + 1;
        this.f134016f = i18;
        m2.j("MicroMsg.IPCallSvrLogic", "cancel failed, retry count: %d", Integer.valueOf(i18));
        this.f134022o.j(this.f134028u);
    }

    public final void e(boolean z16) {
        o oVar;
        m2.j("MicroMsg.IPCallSvrLogic", "handleHeartbeat, success: %b", Boolean.valueOf(z16));
        if (z16) {
            this.f134014d = 0;
            return;
        }
        int i16 = this.f134014d + 1;
        this.f134014d = i16;
        if (i16 >= 2) {
            m2.e("MicroMsg.IPCallSvrLogic", "heartbeat failed twice!", null);
            this.f134024q.p();
            if (!r.Ia().c() || (oVar = this.f134019i) == null) {
                return;
            }
            com.tencent.mm.plugin.ipcall.j jVar = (com.tencent.mm.plugin.ipcall.j) oVar;
            jVar.getClass();
            m2.j("MicroMsg.IPCallManager", "onHeartbeatFailed", null);
            if (jVar.l(7, 29)) {
                jVar.k(7, null, a3.f181960a.getString(R.string.apy), 1);
            }
        }
    }

    public final void f(boolean z16) {
        String str;
        m2.j("MicroMsg.IPCallSvrLogic", "handleInvite, success: %b, isLaunchCancel: %b, isLaunchShutdown: %b", Boolean.valueOf(z16), Boolean.valueOf(this.f134017g), Boolean.valueOf(this.f134018h));
        if (this.f134017g || this.f134018h) {
            m2.j("MicroMsg.IPCallSvrLogic", "handleInvite, ignore this", null);
            return;
        }
        if (!z16) {
            o oVar = this.f134019i;
            if (oVar != null) {
                ty2.g gVar = this.f134028u;
                if (gVar.f368079p) {
                    ((com.tencent.mm.plugin.ipcall.j) oVar).e(gVar.f368070g, gVar.f368073j, gVar.f368071h, gVar.f368072i);
                    return;
                }
                if (gVar.f368080q) {
                    int i16 = gVar.f368070g;
                    String str2 = gVar.f368073j;
                    String str3 = gVar.f368071h;
                    int i17 = gVar.f368072i;
                    com.tencent.mm.plugin.ipcall.j jVar = (com.tencent.mm.plugin.ipcall.j) oVar;
                    jVar.getClass();
                    m2.j("MicroMsg.IPCallManager", "onCallRestricted, currentState: %s", r.Ia().a());
                    if (jVar.l(10, 0)) {
                        jVar.k(10, str2, str3, i17);
                        return;
                    }
                    return;
                }
                if (gVar.f368081r) {
                    ((com.tencent.mm.plugin.ipcall.j) oVar).g(gVar.f368070g, gVar.f368073j, gVar.f368071h, gVar.f368072i);
                    return;
                }
                if (!gVar.f368082s) {
                    ((com.tencent.mm.plugin.ipcall.j) oVar).j(gVar.f368070g, gVar.f368073j, gVar.f368071h, gVar.f368072i, gVar.f368078o);
                    return;
                }
                int i18 = gVar.f368070g;
                String str4 = gVar.f368073j;
                String str5 = gVar.f368071h;
                int i19 = gVar.f368072i;
                com.tencent.mm.plugin.ipcall.j jVar2 = (com.tencent.mm.plugin.ipcall.j) oVar;
                jVar2.getClass();
                m2.j("MicroMsg.IPCallManager", "onInviteFailed, currentState: %s", r.Ia().a());
                if (jVar2.l(2, 0)) {
                    jVar2.k(2, str4, str5, i19);
                    return;
                }
                return;
            }
            return;
        }
        o oVar2 = this.f134019i;
        if (oVar2 != null) {
            ty2.g gVar2 = this.f134028u;
            if (gVar2.f368082s) {
                com.tencent.mm.plugin.ipcall.j jVar3 = (com.tencent.mm.plugin.ipcall.j) oVar2;
                jVar3.getClass();
                m2.j("MicroMsg.IPCallManager", "onInviteSuccess", null);
                if (r.Ia().f(3)) {
                    vy2.d dVarCa = r.Ca();
                    if (dVarCa.f387195r == 0) {
                        dVarCa.f387195r = System.currentTimeMillis();
                    }
                    ty2.g gVar3 = r.Ka().f134028u;
                    vy2.d dVarCa2 = r.Ca();
                    int i26 = gVar3.f368067d;
                    String str6 = gVar3.I;
                    String str7 = gVar3.f368063J;
                    int i27 = gVar3.f368064a;
                    long j16 = gVar3.f368065b;
                    str = "MicroMsg.IPCallSvrLogic";
                    long j17 = gVar3.f368066c;
                    dVarCa2.f387188k = i26;
                    dVarCa2.f387194q = str6;
                    dVarCa2.f387192o = str7;
                    dVarCa2.f387189l = i27;
                    dVarCa2.f387190m = j16;
                    dVarCa2.f387191n = j17;
                    com.tencent.mm.plugin.ipcall.l lVar = jVar3.f133974d;
                    if (lVar != null) {
                        l6 l6Var = (l6) lVar;
                        m2.j("MicroMsg.TalkUIController", "onInviteSuccess", null);
                        String str8 = r.Ka().f134028u.f368063J;
                        String str9 = r.Ka().f134028u.K;
                        if (!x8.K0(str8) && !x8.K0(str9) && !str8.equals(str9)) {
                            m2.j("MicroMsg.TalkUIController", "toPhoneNumber:%s,serverRetPhoneNumber:%s", str8, str9);
                            l6Var.h(str9);
                        }
                        m2.j("MicroMsg.TalkUIController", "callFlag:" + r.Ka().f134028u.f368083t, null);
                        int i28 = r.Ka().f134028u.f368083t;
                        if ((i28 & 1) > 0 && (i28 & 2) > 0 && (i28 & 8) <= 0) {
                            m2.j("MicroMsg.TalkUIController", "isNotFree", null);
                            e1.k(l6Var.f134449w, R.string.g54, R.string.g55, R.string.g53, R.string.g52, true, null, new z5(l6Var));
                        }
                        l6Var.g(3);
                    }
                }
            } else {
                ((com.tencent.mm.plugin.ipcall.j) oVar2).j(gVar2.f368070g, gVar2.f368073j, gVar2.f368071h, gVar2.f368072i, gVar2.f368078o);
            }
            str = "MicroMsg.IPCallSvrLogic";
        } else {
            str = "MicroMsg.IPCallSvrLogic";
        }
        m2.j(str, "start sync", null);
        this.f134021n.j(this.f134028u);
    }

    public final void g(boolean z16) {
        m2.j("MicroMsg.IPCallSvrLogic", "handleNotify, success: %b", Boolean.valueOf(z16));
        if (z16 && r.ma().f387175d) {
            r.ma().b(this.f134028u.f368088y);
        }
        ty2.g gVar = this.f134028u;
        if (gVar == null || !z16) {
            return;
        }
        int iA = gVar.a();
        if (iA == 2 || iA == 1) {
            if (this.f134031x) {
                m2.j("MicroMsg.IPCallSvrLogic", "current status has jni accepted, ignore notify accept", null);
                return;
            } else {
                ty2.g gVar2 = this.f134028u;
                n8.e().g(new yy2.o(gVar2.f368064a, gVar2.f368065b, gVar2.b(), this.f134028u.f368066c, false));
            }
        }
        k(this.f134028u.a());
    }

    public final void h(boolean z16) {
        int iAddNewRelayConns;
        LinkedList linkedList;
        LinkedList linkedList2;
        LinkedList linkedList3;
        LinkedList linkedList4;
        m2.j("MicroMsg.IPCallSvrLogic", "handleRedirect, isSuccess: %b", Boolean.valueOf(z16));
        if (z16) {
            vy2.c cVarMa = r.ma();
            ty2.g gVar = this.f134028u;
            cVarMa.getClass();
            byte[] byteArray = null;
            m2.j("MicroMsg.IPCallEngineManager", "redirectSvrAddr", null);
            if (gVar != null && (linkedList4 = gVar.B) != null && linkedList4.size() > 0) {
                cz2.f.g(gVar.B);
            }
            if (gVar != null && (linkedList3 = gVar.C) != null && linkedList3.size() > 0) {
                cz2.f.g(gVar.C);
            }
            bc5 bc5Var = new bc5();
            ac5 ac5Var = new ac5();
            ac5Var.f394633d = 0;
            ac5Var.f394634e = "";
            ac5Var.f394635f = "";
            ac5Var.f394636g = 4;
            ac5Var.f394637h = 4;
            ac5Var.f394638i = 2;
            ac5Var.f394639m = new lo6();
            ac5Var.f394640n = new lo6();
            if (gVar != null && (linkedList2 = gVar.B) != null && linkedList2.size() > 0) {
                ac5Var.f394639m = cz2.f.g(gVar.B);
            }
            if (gVar != null && (linkedList = gVar.C) != null && linkedList.size() > 0) {
                ac5Var.f394640n = cz2.f.g(gVar.C);
            }
            bc5Var.f395452e.add(ac5Var);
            bc5Var.f395451d = 1;
            try {
                byteArray = bc5Var.toByteArray();
            } catch (Exception unused) {
                m2.e("MicroMsg.IPCallEngineManager", "conn info to byte array fail..", null);
            }
            if (byteArray == null || (iAddNewRelayConns = cVarMa.f387172a.AddNewRelayConns(byteArray, byteArray.length, 1, false)) == 0) {
                return;
            }
            d0.b("MicroMsg.IPCallEngineManager", "redirect relay conns fail ret:" + iAddNewRelayConns);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean i(int i16, Object obj, int i17, int i18) {
        ty2.g gVar = this.f134028u;
        if (gVar == null || obj == null) {
            m2.e("MicroMsg.IPCallSvrLogic", "callInfo = null or result = null", null);
            return true;
        }
        switch (i16) {
            case 1:
                if (!(obj instanceof yy2.i)) {
                    m2.e("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo invited result error", null);
                    return true;
                }
                yy2.i iVar = (yy2.i) obj;
                o25 o25Var = iVar.f440554f;
                int i19 = gVar.f368067d;
                n25 n25Var = iVar.f440553e;
                if (i19 != n25Var.f405332h) {
                    m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo invited finished but invite id not the same, now room inviteId:%d, before room inviteId:%d", Integer.valueOf(i19), Integer.valueOf(n25Var.f405332h));
                    return true;
                }
                m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo invited finished invite id:%d", Integer.valueOf(i19));
                vy2.d dVarCa = r.Ca();
                ty2.g gVar2 = this.f134028u;
                if (dVarCa.f387188k == gVar2.f368067d) {
                    dVarCa.f387193p = i18;
                }
                if (i17 != 0 || i18 != 0) {
                    m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo invite failed", null);
                    if (o25Var.BaseResponse != null) {
                        if (i18 == 433) {
                            m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo account overdue", null);
                            this.f134028u.f368079p = true;
                        } else if (i18 == 434) {
                            m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo restrict call", null);
                            this.f134028u.f368080q = true;
                        } else if (i18 == 435) {
                            m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo phonenumber invalid", null);
                            this.f134028u.f368081r = true;
                        }
                        int i26 = o25Var.f406202q;
                        if (i26 > 0) {
                            ty2.g gVar3 = this.f134028u;
                            gVar3.f368082s = false;
                            gVar3.f368078o = i26;
                        } else {
                            ty2.g gVar4 = this.f134028u;
                            gVar4.f368082s = true;
                            gVar4.f368078o = 0;
                        }
                        ty2.g gVar5 = this.f134028u;
                        gVar5.f368073j = o25Var.f406204s;
                        gVar5.f368072i = o25Var.f406203r;
                        gVar5.f368070g = i18;
                        if (o25Var.getBaseResponse() != null) {
                            ty2.g gVar6 = this.f134028u;
                            String strG = j1.g(o25Var.BaseResponse.f403045e);
                            boolean z16 = x8.f182599a;
                            gVar6.f368071h = strG != null ? strG : "";
                            String str = this.f134028u.f368071h;
                        }
                    } else {
                        ty2.g gVar7 = this.f134028u;
                        gVar7.f368073j = "";
                        gVar7.f368072i = 2;
                        gVar7.f368071h = a3.f181960a.getString(R.string.aq1);
                        this.f134028u.f368070g = i18;
                    }
                } else if (gVar2 != null) {
                    gVar2.f368064a = o25Var.f406192d;
                    gVar2.f368065b = o25Var.f406193e;
                    gVar2.f368066c = o25Var.f406199n;
                    gVar2.f368074k = o25Var.f406194f;
                    gVar2.f368077n = o25Var.f406196h * 1000;
                    gVar2.f368084u = o25Var.f406197i;
                    gVar2.f368085v = o25Var.f406198m;
                    gVar2.B = o25Var.f406195g;
                    gVar2.C = o25Var.f406206u;
                    gVar2.K = o25Var.f406208w;
                    int i27 = o25Var.f406207v;
                    if (i27 > 0) {
                        gVar2.D = i27;
                    }
                    gVar2.f368086w = o25Var.f406200o;
                    gVar2.f368087x = o25Var.f406201p;
                    gVar2.f368083t = o25Var.f406210y;
                    int i28 = o25Var.f406205t;
                    if (i28 > 0) {
                        gVar2.f368089z = i28 - 1;
                        m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo zhengxue[ENCRYPT] got encryptStrategy[" + this.f134028u.f368089z + "] from Invite resp", null);
                    } else {
                        m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo zhengxue[ENCRYPT] got no encryptStrategy from Invite resp", null);
                        this.f134028u.f368089z = 2;
                    }
                    this.f134028u.A = o25Var.f406209x;
                    int i29 = o25Var.f406202q;
                    if (i29 > 0) {
                        ty2.g gVar8 = this.f134028u;
                        gVar8.f368082s = false;
                        gVar8.f368078o = i29;
                    } else {
                        ty2.g gVar9 = this.f134028u;
                        gVar9.f368082s = true;
                        gVar9.f368078o = 0;
                    }
                    ty2.g gVar10 = this.f134028u;
                    gVar10.f368073j = o25Var.f406204s;
                    gVar10.f368072i = o25Var.f406203r;
                    gVar10.f368070g = i18;
                    String strG2 = j1.g(o25Var.BaseResponse.f403045e);
                    boolean z17 = x8.f182599a;
                    gVar10.f368071h = strG2 != null ? strG2 : "";
                }
                return false;
            case 2:
                if (!(obj instanceof yy2.o)) {
                    m2.e("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo sync result error", null);
                    return true;
                }
                m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo sync finished errType:%d,errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
                yy2.o oVar = (yy2.o) obj;
                x25 x25Var = oVar.f440572f;
                int i36 = this.f134028u.f368064a;
                w25 w25Var = oVar.f440571e;
                if (i36 != w25Var.f413099e) {
                    m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo sync finished but room id not the same, now room roomId:%d, before room roomId:%d", Integer.valueOf(i36), Integer.valueOf(w25Var.f413099e));
                    return true;
                }
                if (i17 == 0 && i18 == 0) {
                    m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo sync roomId: %d, status: %d, memberId: %d, syncKey: %d", Integer.valueOf(x25Var.f413952d), Integer.valueOf(x25Var.f413954f), Integer.valueOf(x25Var.f413957i), Integer.valueOf(x25Var.f413955g));
                    int i37 = x25Var.f413952d;
                    ty2.g gVar11 = this.f134028u;
                    if (i37 == gVar11.f368064a && x25Var.f413953e == gVar11.f368065b) {
                        if (x25Var.f413957i == gVar11.f368074k) {
                            int i38 = x25Var.f413955g;
                            if (i38 > gVar11.f368075l) {
                                gVar11.f368075l = i38;
                                int i39 = x25Var.f413954f;
                                if (i39 != 0) {
                                    gVar11.f368076m = i39;
                                }
                            }
                        } else {
                            Iterator it = gVar11.E.iterator();
                            boolean z18 = false;
                            while (it.hasNext()) {
                                ty2.h hVar = (ty2.h) it.next();
                                if (hVar.f368092c == x25Var.f413957i) {
                                    int i46 = x25Var.f413955g;
                                    if (i46 > hVar.f368091b) {
                                        hVar.f368091b = i46;
                                        int i47 = x25Var.f413954f;
                                        if (i47 != 0) {
                                            hVar.f368090a = i47;
                                        }
                                    }
                                    z18 = true;
                                }
                            }
                            if (!z18) {
                                ty2.h hVar2 = new ty2.h();
                                hVar2.f368092c = x25Var.f413957i;
                                hVar2.f368090a = x25Var.f413954f;
                                hVar2.f368091b = x25Var.f413955g;
                                this.f134028u.E.add(hVar2);
                            }
                        }
                        int i48 = x25Var.f413958m;
                        if (i48 == 404 || i48 == 484) {
                            m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo sync phonenumber invalid", null);
                            this.f134028u.f368081r = true;
                        }
                        ty2.g gVar12 = this.f134028u;
                        gVar12.f368071h = x25Var.f413959n;
                        gVar12.f368070g = x25Var.f413958m;
                        gVar12.f368072i = x25Var.f413960o;
                        gVar12.f368073j = x25Var.f413961p;
                        gVar12.f368088y = x25Var.f413956h;
                    }
                }
                return false;
            case 3:
                if (!(obj instanceof yy2.a)) {
                    m2.e("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo cancel result error", null);
                    return true;
                }
                m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo cancel finished errType:%d,errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
                yy2.a aVar = (yy2.a) obj;
                int i49 = this.f134028u.f368067d;
                if (i49 != aVar.f440528e.f400484h) {
                    m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo cancel finished but invite id not the same, now room inviteId:%d, before room inviteId:%d", Integer.valueOf(i49), Integer.valueOf(aVar.f440528e.f400484h));
                    return true;
                }
                return false;
            case 4:
                if (!(obj instanceof yy2.n)) {
                    m2.e("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo shutdown result error", null);
                    return true;
                }
                yy2.n nVar = (yy2.n) obj;
                int i56 = gVar.f368064a;
                if (i56 != nVar.f440568e.f411244e) {
                    m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo shutdown finished but room id not the same, now room roomId:%d, before room roomId:%d", Integer.valueOf(i56), Integer.valueOf(nVar.f440568e.f411244e));
                    return true;
                }
                if (i17 == 0 && i18 == 0) {
                    m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo shutdown success!", null);
                    this.f134028u.f368076m = 5;
                } else {
                    m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo shutdown failed", null);
                }
                return false;
            case 5:
                if (!(obj instanceof yy2.h)) {
                    m2.e("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo heartbeat result error", null);
                    return true;
                }
                m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo heartbeat finished errType:%d,errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
                yy2.h hVar3 = (yy2.h) obj;
                int i57 = this.f134028u.f368064a;
                if (i57 != hVar3.f440550e.f403688d) {
                    m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo heartbeat finished but room id not the same, now room roomId:%d, before room roomId:%d", Integer.valueOf(i57), Integer.valueOf(hVar3.f440550e.f403688d));
                    return true;
                }
                return false;
            case 6:
                if (!(obj instanceof yy2.k)) {
                    m2.e("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo redirect result error", null);
                    return true;
                }
                yy2.k kVar = (yy2.k) obj;
                r25 r25Var = kVar.f440561f;
                int i58 = gVar.f368064a;
                q25 q25Var = kVar.f440560e;
                if (i58 != q25Var.f407966d) {
                    m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo redirect finished but room id not the same, now room roomId:%d, before room roomId:%d", Integer.valueOf(i58), Integer.valueOf(q25Var.f407966d));
                    return true;
                }
                if (i17 == 0 && i18 == 0) {
                    m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo redirect success", null);
                    ty2.g gVar13 = this.f134028u;
                    gVar13.B = r25Var.f408668f;
                    gVar13.C = r25Var.f408669g;
                } else {
                    m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo redirect failed", null);
                }
                return false;
            case 7:
            default:
                return false;
            case 8:
                if (!(obj instanceof p25)) {
                    m2.e("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo notify result error", null);
                    return true;
                }
                m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo notify finished", null);
                p25 p25Var = (p25) obj;
                ty2.g gVar14 = this.f134028u;
                int i59 = gVar14.f368064a;
                if (i59 != p25Var.f407012d) {
                    m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo shutdown finished but room id not the same, now room roomId:%d, before room roomId:%d", Integer.valueOf(i59), Integer.valueOf(p25Var.f407012d));
                    return true;
                }
                if (i17 == 0 && i18 == 0) {
                    gVar14.f368088y = p25Var.f407015g;
                    LinkedList linkedList = p25Var.f407014f;
                    linkedList.size();
                    Iterator it5 = linkedList.iterator();
                    while (it5.hasNext()) {
                        y25 y25Var = (y25) it5.next();
                        int i66 = this.f134028u.f368074k;
                        int i67 = y25Var.f414859f;
                        if (i66 == i67) {
                            m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo update self userStatus, memberId: %d, status: %d, syncKey: %d", Integer.valueOf(i66), Integer.valueOf(y25Var.f414857d), Integer.valueOf(y25Var.f414858e));
                            int i68 = y25Var.f414858e;
                            ty2.g gVar15 = this.f134028u;
                            if (i68 > gVar15.f368075l) {
                                gVar15.f368075l = i68;
                                int i69 = y25Var.f414857d;
                                if (i69 != 0) {
                                    gVar15.f368076m = i69;
                                }
                            }
                        } else {
                            m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo update others userStatus, memberId: %d, status: %d, syncKey: %d", Integer.valueOf(i67), Integer.valueOf(y25Var.f414857d), Integer.valueOf(y25Var.f414858e));
                            Iterator it6 = this.f134028u.E.iterator();
                            boolean z19 = false;
                            while (it6.hasNext()) {
                                ty2.h hVar4 = (ty2.h) it6.next();
                                if (hVar4.f368092c == y25Var.f414859f) {
                                    int i76 = y25Var.f414858e;
                                    if (i76 > hVar4.f368091b) {
                                        hVar4.f368091b = i76;
                                        int i77 = y25Var.f414857d;
                                        if (i77 != 0) {
                                            hVar4.f368090a = i77;
                                        }
                                    }
                                    z19 = true;
                                }
                            }
                            if (!z19) {
                                ty2.h hVar5 = new ty2.h();
                                hVar5.f368092c = y25Var.f414859f;
                                hVar5.f368090a = y25Var.f414857d;
                                hVar5.f368091b = y25Var.f414858e;
                                this.f134028u.E.add(hVar5);
                            }
                        }
                        int i78 = y25Var.f414860g;
                        if (i78 == 404 || i78 == 484) {
                            m2.j("MicroMsg.IPCallSvrLogic", "handleServiceResultCallInfo notify phonenumber invalid", null);
                            this.f134028u.f368081r = true;
                        }
                        ty2.g gVar16 = this.f134028u;
                        gVar16.f368071h = y25Var.f414861h;
                        gVar16.f368070g = y25Var.f414860g;
                        gVar16.f368072i = y25Var.f414862i;
                        gVar16.f368073j = y25Var.f414863m;
                    }
                }
                return false;
        }
    }

    public final void j(boolean z16) {
        o oVar;
        m2.j("MicroMsg.IPCallSvrLogic", "handleSync, success: %b", Boolean.valueOf(z16));
        if (z16 && r.ma().f387175d) {
            r.ma().b(this.f134028u.f368088y);
        }
        if (z16) {
            ty2.g gVar = this.f134028u;
            if (gVar == null || !z16) {
                return;
            }
            k(gVar.a());
            return;
        }
        m2.e("MicroMsg.IPCallSvrLogic", "sync failed!", null);
        this.f134021n.p();
        if (!(r.Ia().f134012a == 3) || (oVar = this.f134019i) == null) {
            return;
        }
        ty2.g gVar2 = this.f134028u;
        int i16 = gVar2.f368070g;
        String str = gVar2.f368071h;
        int i17 = gVar2.f368072i;
        com.tencent.mm.plugin.ipcall.j jVar = (com.tencent.mm.plugin.ipcall.j) oVar;
        jVar.getClass();
        m2.j("MicroMsg.IPCallManager", "onSyncFailed", null);
        if (jVar.l(7, 35)) {
            jVar.k(7, null, str, i17);
        }
    }

    public final boolean k(int i16) {
        az2.c cVar = this.f134024q;
        az2.i iVar = this.f134021n;
        switch (i16) {
            case 1:
                m2.j("MicroMsg.IPCallSvrLogic", "handleSyncStatus, user ringing", null);
                if (!this.f134029v) {
                    this.f134029v = true;
                    o oVar = this.f134019i;
                    if (oVar != null) {
                        com.tencent.mm.plugin.ipcall.j jVar = (com.tencent.mm.plugin.ipcall.j) oVar;
                        m2.j("MicroMsg.IPCallManager", "onStartRing, currentState: %s", r.Ia().a());
                        if (r.Ia().f(4)) {
                            vy2.d dVarCa = r.Ca();
                            if (dVarCa.f387196s == 0) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                dVarCa.f387196s = jCurrentTimeMillis;
                                dVarCa.f387183f = jCurrentTimeMillis - dVarCa.f387195r;
                            }
                            r.ma().a();
                            vy2.d dVarCa2 = r.Ca();
                            dVarCa2.getClass();
                            m2.j("MicroMsg.IPCallReportHelper", "startRing", null);
                            dVarCa2.f387178a = 1;
                            com.tencent.mm.plugin.ipcall.l lVar = jVar.f133974d;
                            if (lVar != null) {
                                l6 l6Var = (l6) lVar;
                                if (r.Ia().b()) {
                                    boolean zA = l6Var.f134434h.a();
                                    sy2.b bVarDa = r.da();
                                    if (bVarDa != null) {
                                        bVarDa.f359552p = zA;
                                    }
                                    boolean zA2 = l6Var.f134434h.a();
                                    sy2.b bVarDa2 = r.da();
                                    if (bVarDa2 != null) {
                                        bVarDa2.f359553q = zA2;
                                    }
                                    r.ga().b(l6Var.f134434h.a());
                                }
                            }
                        }
                    }
                }
                return true;
            case 2:
                m2.j("MicroMsg.IPCallSvrLogic", "handleSyncStatus, user accept, isLaunchCancel: %b, isLaunchShutdown: %b", Boolean.valueOf(this.f134017g), Boolean.valueOf(this.f134018h));
                if (!this.f134017g && !this.f134018h) {
                    iVar.p();
                    if (!this.f134030w) {
                        this.f134030w = true;
                        ty2.g gVar = this.f134028u;
                        if (gVar != null) {
                            gVar.M = true;
                        }
                        o oVar2 = this.f134019i;
                        if (oVar2 != null) {
                            com.tencent.mm.plugin.ipcall.j jVar2 = (com.tencent.mm.plugin.ipcall.j) oVar2;
                            m2.j("MicroMsg.IPCallManager", "onAccept, currentState: %s", r.Ia().a());
                            if (r.Ia().f(5)) {
                                vy2.d dVarCa3 = r.Ca();
                                if (dVarCa3.f387197t == 0) {
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    dVarCa3.f387197t = jCurrentTimeMillis2;
                                    dVarCa3.f387184g = jCurrentTimeMillis2 - dVarCa3.f387195r;
                                }
                                r.ma().a();
                                vy2.d dVarCa4 = r.Ca();
                                dVarCa4.getClass();
                                m2.j("MicroMsg.IPCallReportHelper", "userAccept", null);
                                dVarCa4.f387179b = 1;
                                q3 q3Var = com.tencent.mm.plugin.ipcall.j.f133973u;
                                q3Var.removeCallbacks(jVar2.f133982o);
                                r.Fa().f();
                                q3Var.removeCallbacks(jVar2.f133983p);
                                r.ga().c();
                                if (r.ma().f387175d && !jVar2.f133976f) {
                                    vy2.d dVarCa5 = r.Ca();
                                    dVarCa5.getClass();
                                    m2.j("MicroMsg.IPCallReportHelper", "channelConnect", null);
                                    dVarCa5.f387185h = 1;
                                    vy2.d dVarCa6 = r.Ca();
                                    if (dVarCa6.f387198u == 0) {
                                        dVarCa6.f387198u = System.currentTimeMillis();
                                    }
                                    jVar2.f133976f = true;
                                    jVar2.f133986s = x8.i1();
                                    jVar2.n();
                                    r.ma().f387172a.setActive();
                                    com.tencent.mm.plugin.ipcall.l lVar2 = jVar2.f133974d;
                                    if (lVar2 != null) {
                                        ((l6) lVar2).f();
                                    }
                                    vy2.d dVarCa7 = r.Ca();
                                    if (dVarCa7.f387203z == 0) {
                                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                                        dVarCa7.f387203z = jCurrentTimeMillis3;
                                        dVarCa7.A = jCurrentTimeMillis3 - dVarCa7.f387195r;
                                    }
                                    b2.a().d();
                                    b2.a().b(jVar2);
                                }
                            }
                        }
                        cVar.j(this.f134028u);
                    }
                }
                return true;
            case 3:
                m2.j("MicroMsg.IPCallSvrLogic", "handleSyncStatus, user busy", null);
                iVar.p();
                cVar.p();
                o oVar3 = this.f134019i;
                if (oVar3 != null) {
                    ty2.g gVar2 = this.f134028u;
                    int i17 = gVar2.f368070g;
                    String str = gVar2.f368071h;
                    int i18 = gVar2.f368072i;
                    com.tencent.mm.plugin.ipcall.j jVar3 = (com.tencent.mm.plugin.ipcall.j) oVar3;
                    m2.j("MicroMsg.IPCallManager", "onBusy, currentState: %s", r.Ia().a());
                    if (jVar3.l(1, 4)) {
                        jVar3.k(1, null, str, i18);
                    }
                }
                return true;
            case 4:
            case 7:
            case 8:
                m2.j("MicroMsg.IPCallSvrLogic", "handleSyncStatus, user unavailable", null);
                ty2.g gVar3 = this.f134028u;
                if (gVar3.f368081r) {
                    o oVar4 = this.f134019i;
                    if (oVar4 != null) {
                        ((com.tencent.mm.plugin.ipcall.j) oVar4).g(gVar3.f368070g, gVar3.f368073j, gVar3.f368071h, gVar3.f368072i);
                    }
                } else {
                    o oVar5 = this.f134019i;
                    if (oVar5 != null) {
                        String str2 = gVar3.f368071h;
                        int i19 = gVar3.f368072i;
                        com.tencent.mm.plugin.ipcall.j jVar4 = (com.tencent.mm.plugin.ipcall.j) oVar5;
                        m2.j("MicroMsg.IPCallManager", "onUnAvaliable, currentState: %s", r.Ia().a());
                        if (jVar4.l(3, 5)) {
                            jVar4.k(3, null, str2, i19);
                        }
                    }
                }
                return true;
            case 5:
                m2.j("MicroMsg.IPCallSvrLogic", "handleSyncStatus, other side user shutdown", null);
                o oVar6 = this.f134019i;
                if (oVar6 != null) {
                    com.tencent.mm.plugin.ipcall.j jVar5 = (com.tencent.mm.plugin.ipcall.j) oVar6;
                    m2.j("MicroMsg.IPCallManager", "onShutdownByOtherSide, currentState: %s", r.Ia().a());
                    if (jVar5.c(10, 0, 32)) {
                        com.tencent.mm.plugin.ipcall.l lVar3 = jVar5.f133974d;
                        if (lVar3 != null) {
                            l6 l6Var2 = (l6) lVar3;
                            l6Var2.b();
                            l6Var2.g(10);
                            ((x) n8.f()).f(42);
                            k6 k6Var = l6Var2.f134452z;
                            if (k6Var != null) {
                                x3.i(new i5((IPCallTalkUI) k6Var), 3000L);
                            }
                        } else {
                            Context context = a3.f181960a;
                            co.a.makeText(context, context.getString(R.string.g4y), 1).show();
                        }
                    }
                }
                return true;
            case 6:
                m2.j("MicroMsg.IPCallSvrLogic", "handleSyncStatus, shutdown overdue", null);
                ty2.g gVar4 = this.f134028u;
                gVar4.f368079p = true;
                o oVar7 = this.f134019i;
                if (oVar7 != null) {
                    ((com.tencent.mm.plugin.ipcall.j) oVar7).e(gVar4.f368070g, gVar4.f368073j, gVar4.f368071h, gVar4.f368072i);
                }
                return true;
            default:
                m2.j("MicroMsg.IPCallSvrLogic", "handleSyncStatus, do nothing:%d", Integer.valueOf(i16));
                return false;
        }
    }

    public final void l(boolean z16, int i16) {
        int i17;
        Boolean boolValueOf = Boolean.valueOf(z16);
        az2.h hVar = this.f134023p;
        m2.j("MicroMsg.IPCallSvrLogic", "handleUserSelfShutdown, success: %b, isFromNotify: %b", boolValueOf, Boolean.valueOf(hVar.f10464g));
        if (z16 || i16 >= 0 || (i17 = this.f134015e) >= 1) {
            return;
        }
        int i18 = i17 + 1;
        this.f134015e = i18;
        m2.j("MicroMsg.IPCallSvrLogic", "shutdown failed, retry count: %d, isFromNotify: %b", Integer.valueOf(i18), Boolean.valueOf(hVar.f10464g));
        hVar.j(this.f134028u);
    }

    public void m(int i16) {
        if (!this.f134028u.M) {
            m2.e("MicroMsg.IPCallSvrLogic", "shutdownIPCall, user not accept", null);
        }
        m2.j("MicroMsg.IPCallSvrLogic", "shutdownIPCall, roomId: %d, inviteId: %d", Integer.valueOf(this.f134028u.f368064a), Integer.valueOf(this.f134028u.f368067d));
        this.f134018h = true;
        this.f134024q.p();
        this.f134021n.p();
        az2.h hVar = this.f134023p;
        hVar.f10464g = false;
        hVar.f10463f = i16;
        hVar.j(this.f134028u);
        this.f134026s.j(this.f134028u);
    }
}
