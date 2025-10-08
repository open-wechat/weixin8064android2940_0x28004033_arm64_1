package com.tencent.mm.plugin.voip_cs.model;

import android.os.Looper;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import j61.w0;
import java.util.Arrays;
import java.util.LinkedList;
import nd4.d0;
import p53.q1;
import rg0.j1;
import wq4.ac5;
import wq4.bc5;
import wq4.bp6;
import wq4.dp6;
import wq4.eq6;
import wq4.ko6;
import wq4.lo6;
import wq4.po6;
import wq4.ro6;
import wq4.vo6;
import wq4.yo6;
import yd4.n;

/* loaded from: classes13.dex */
public class l implements u0 {

    /* renamed from: d */
    public f f167200d;

    /* renamed from: e */
    public int f167201e = 0;

    /* renamed from: f */
    public int f167202f = 0;

    /* renamed from: g */
    public int f167203g = 0;

    /* renamed from: h */
    public int f167204h = 0;

    /* renamed from: i */
    public byte[] f167205i = null;

    /* renamed from: m */
    public int f167206m = 0;

    /* renamed from: n */
    public int f167207n = 0;

    /* renamed from: o */
    public String f167208o = "";

    /* renamed from: p */
    public int f167209p = 0;

    /* renamed from: q */
    public int f167210q = 0;

    /* renamed from: r */
    public int f167211r = 999;

    /* renamed from: s */
    public final e4 f167212s = new e4(Looper.getMainLooper(), (d4) new j(this), true);

    /* renamed from: t */
    public final e4 f167213t = new e4(Looper.getMainLooper(), (d4) new k(this), true);

    public final void a(dp6 dp6Var) {
        if (dp6Var.f397485f <= this.f167201e || g.fa().f167207n == 3) {
            return;
        }
        m2.j("MicroMsg.voipcs.VoipCSService", "get callee sync resp,notifySeq:" + dp6Var.f397485f + ",calleeMemberId:" + dp6Var.f397486g + ",calleeStatus:" + dp6Var.f397487h + ",calleeSubStatus:" + dp6Var.f397488i + ",recv roomId:" + dp6Var.f397483d + ",recv roomKey:" + dp6Var.f397484e, null);
        if (g.da().f444390a.f166835r != 0 && g.da().f444390a.f166835r != dp6Var.f397483d) {
            m2.j("MicroMsg.voipcs.VoipCSService", "csRoomId:" + g.da().f444390a.f166835r + ",recv roomId:" + dp6Var.f397483d + ",current and recv not equal!!", null);
            return;
        }
        this.f167201e = dp6Var.f397485f;
        this.f167202f = dp6Var.f397486g;
        this.f167203g = dp6Var.f397487h;
        this.f167204h = dp6Var.f397488i;
        g.aa().f167190s = this.f167202f;
        int i16 = this.f167203g;
        if (i16 != 2) {
            if (i16 == 0 || i16 == 1 || i16 != 3) {
                return;
            }
            m2.j("MicroMsg.voipcs.VoipCSService", "callee hangup!", null);
            g.aa().f167168a = 5;
            i iVarAa = g.aa();
            if (iVarAa.Z == 0 && iVarAa.Y != 0) {
                iVarAa.Z = (int) (System.currentTimeMillis() / 1000);
                iVarAa.K = r2 - iVarAa.Y;
            }
            g.aa().E = 2;
            int i17 = this.f167204h;
            if (i17 == 1) {
                g.aa().f167193v = 12;
            } else if (i17 == 3) {
                g.aa().f167193v = 99;
            }
            f fVar = this.f167200d;
            if (fVar != null) {
                ((VoipCSMainUI) fVar).M6(1);
                return;
            }
            return;
        }
        m2.j("MicroMsg.voipcs.VoipCSService", "callee accept!", null);
        this.f167212s.d();
        b();
        g.da().f444390a.f166841t = dp6Var.f397484e;
        m2.j("MicroMsg.voipcs.VoipCSService", "csroomId:" + dp6Var.f397483d + ",roomkey:" + dp6Var.f397484e, null);
        com.tencent.mm.protobuf.g gVar = dp6Var.f397489m;
        this.f167205i = gVar != null ? gVar.g() : null;
        if (g.da().f444390a.field_capInfo == null || this.f167205i == null) {
            return;
        }
        i iVarAa2 = g.aa();
        if (iVarAa2.H == 0) {
            iVarAa2.X = (int) (System.currentTimeMillis() / 1000);
            iVarAa2.H = r2 - iVarAa2.W;
        }
        g.da().f444390a.f166850w = this.f167205i;
        m2.j("MicroMsg.voipcs.VoipCSService", "calleeCapDump is " + Arrays.toString(g.da().f444390a.f166850w), null);
        m2.j("MicroMsg.voipcs.VoipCSService", "calleeCap length:" + this.f167205i.length, null);
        if (g.da().f444390a.f166850w != null && g.da().f444390a.exchangeCabInfo(g.da().f444390a.f166850w, g.da().f444390a.f166850w.length) < 0) {
            m2.j("MicroMsg.voipcs.VoipCSService", "exchangeCabInfo fail!", null);
        }
        int configInfo = g.da().f444390a.setConfigInfo(g.da().f444390a.f166829p, g.da().f444390a.f166835r, g.da().f444390a.f166838s, 0, g.da().f444390a.f166841t, g.da().f444390a.field_peerId, 1, g.da().f444390a.B, g.da().f444390a.C, g.da().f444390a.f166856y, g.da().f444390a.f166859z == null ? 0 : g.da().f444390a.f166859z.length, g.da().f444390a.f166859z, this.f167211r, 1, g.da().f444390a.f166802g, g.da().f444390a.f166807h1, g.da().f444390a.f166810i1, 255, 0, 0L, 0, null, 0, null, 0, 0, 0, 0, "", "", "");
        if (configInfo != 0) {
            m2.e("MicroMsg.voipcs.VoipCSService", "setConfig fail, ret:%d", Integer.valueOf(configInfo));
        }
        if (g.da().f444390a.f166861z1 == null) {
            d0.b("MicroMsg.voipcs.VoipCSService", "relay conns buf null");
        } else {
            int iAddNewRelayConns = g.da().f444390a.AddNewRelayConns(g.da().f444390a.f166861z1, g.da().f444390a.f166861z1.length, 0, false);
            if (iAddNewRelayConns < 0) {
                d0.b("MicroMsg.voipcs.VoipCSService", "add relayconns err:" + iAddNewRelayConns);
            }
        }
        if (this.f167213t.e()) {
            this.f167213t.c(50000L, 50000L);
        }
        g.aa().A = 1;
    }

    public void b() {
        j1.d().a(818, this);
        j1.d().g(new ae4.f(g.da().f444390a.f166835r, g.da().f444390a.f166841t, this.f167201e));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        int iAddNewRelayConns;
        String str2;
        m2.j("MicroMsg.voipcs.VoipCSService", "onSceneEnd :netId:%s,errType:%s,errCode:%s,errMsg:%s", Integer.valueOf(n1Var.getType()), Integer.valueOf(i16), Integer.valueOf(i17), str);
        String str3 = "";
        byte[] byteArray = null;
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.voipcs.VoipCSService", "onSceneEnd  resp error!:netId:%s,errType:%s,errCode:%s,errMsg:%s", Integer.valueOf(n1Var.getType()), Integer.valueOf(i16), Integer.valueOf(i17), str);
            if (i16 != 0 && i16 != 4) {
                this.f167210q = -1;
                n nVar = ((VoipCSMainUI) this.f167200d).f167214e;
                if (nVar != null) {
                    nVar.e(10);
                    return;
                }
                return;
            }
            if (n1Var.getType() != 823) {
                if (n1Var.getType() == 880 || n1Var.getType() == 818 || n1Var.getType() != 106) {
                    return;
                }
                ((VoipCSMainUI) this.f167200d).L6("", "");
                return;
            }
            if (i17 == 406) {
                m2.j("MicroMsg.voipcs.VoipCSService", "CS_INVITE_RESP_REPEAT_INVTIE 503..", null);
                return;
            }
            g.aa().f167168a = 1;
            this.f167210q = 823;
            n nVar2 = ((VoipCSMainUI) this.f167200d).f167214e;
            if (nVar2 != null) {
                nVar2.e(i17);
                return;
            }
            return;
        }
        if (n1Var.getType() == 823) {
            vo6 vo6Var = (vo6) ((ae4.c) n1Var).f2747e.f66621b.f66604a;
            long j16 = vo6Var.f412699d;
            long j17 = vo6Var.f412700e;
            LinkedList<po6> linkedList = vo6Var.f412701f;
            LinkedList<po6> linkedList2 = vo6Var.f412711s;
            this.f167206m = vo6Var.f412702g;
            this.f167211r = vo6Var.f412710r;
            m2.j("MicroMsg.voipcs.VoipCSService", "tcpStartCnt : " + this.f167211r, null);
            g.da().f444390a.C = vo6Var.f412703h;
            g.da().f444390a.f166807h1 = vo6Var.f412706n;
            g.da().f444390a.f166810i1 = vo6Var.f412709q.g();
            g.da().f444390a.B = vo6Var.f412704i;
            lo6 lo6Var = new lo6();
            for (po6 po6Var : linkedList) {
                ko6 ko6Var = new ko6();
                ko6Var.f403321f = po6Var.f407547d;
                ko6Var.f403320e = po6Var.f407548e;
                lo6Var.f404293e.add(ko6Var);
            }
            lo6Var.f404292d = linkedList.size();
            lo6 lo6Var2 = new lo6();
            for (po6 po6Var2 : linkedList2) {
                ko6 ko6Var2 = new ko6();
                ko6Var2.f403321f = po6Var2.f407547d;
                ko6Var2.f403320e = po6Var2.f407548e;
                lo6Var2.f404293e.add(ko6Var2);
            }
            lo6Var2.f404292d = linkedList2.size();
            g.da().f444390a.f166835r = j16;
            g.da().f444390a.f166841t = j17;
            m2.j("MicroMsg.voipcs.VoipCSService", "recv invite resp csRoomId : " + j16 + ",roomKey:" + j17, null);
            g.da().f444390a.f166837r1 = vo6Var.f412707o;
            g.da().f444390a.f166840s1 = vo6Var.f412708p;
            eq6 eq6Var = new eq6();
            eq6Var.f398409d = 0;
            eq6Var.f398410e = 0;
            eq6Var.f398411f = 0;
            eq6Var.f398412g = "";
            eq6Var.f398413h = "";
            ac5 ac5Var = new ac5();
            ac5Var.f394633d = 0;
            ac5Var.f394634e = "";
            ac5Var.f394635f = "";
            ac5Var.f394636g = 4;
            ac5Var.f394637h = 4;
            ac5Var.f394638i = 2;
            ac5Var.f394639m = lo6Var;
            ac5Var.f394640n = lo6Var2;
            bc5 bc5Var = new bc5();
            bc5Var.f395451d = 1;
            LinkedList linkedList3 = new LinkedList();
            bc5Var.f395452e = linkedList3;
            linkedList3.add(ac5Var);
            try {
                g.da().f444390a.f166861z1 = bc5Var.toByteArray();
            } catch (Exception unused) {
                m2.e("MicroMsg.voipcs.VoipCSService", "relay conn info to byte array fail..", null);
            }
            i iVarAa = g.aa();
            String str4 = this.f167208o;
            iVarAa.f167187p = j16;
            iVarAa.f167188q = j17;
            iVarAa.f167189r = str4;
            e4 e4Var = this.f167212s;
            if (e4Var.e()) {
                int i18 = this.f167206m;
                if (i18 > 0) {
                    long j18 = i18 * 1000;
                    e4Var.c(j18, j18);
                } else {
                    e4Var.c(4000L, 4000L);
                }
            }
            if (g.aa().W != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                return;
            }
            return;
        }
        if (n1Var.getType() == 818) {
            dp6 dp6Var = (dp6) ((ae4.f) n1Var).f2753e.f66621b.f66604a;
            m2.j("MicroMsg.voipcs.VoipCSService", "sync status = " + dp6Var.f397487h + ",notifySeq = " + dp6Var.f397485f, null);
            a(dp6Var);
            return;
        }
        if (n1Var.getType() == 880) {
            ro6 ro6Var = (ro6) ((ae4.a) n1Var).f2743e.f66621b.f66604a;
            if (g.da().f444390a.f166835r == ro6Var.f409209d && g.da().f444390a.f166841t == ro6Var.f409210e) {
                m2.j("MicroMsg.voipcs.VoipCSService", "hangup success!", null);
            }
            j1.d().s(w0.CTRL_INDEX, this);
            i iVarAa2 = g.aa();
            yd4.a aVar = yd4.a.f434983b;
            if (aVar == null) {
                if (aVar == null) {
                    yd4.a.f434983b = new yd4.a();
                }
                yd4.a.f434983b = yd4.a.f434983b;
            }
            int i19 = yd4.a.f434983b.f434984a.f318808f;
            iVarAa2.getClass();
            iVarAa2.f167196y = Math.abs(i19);
            return;
        }
        if (n1Var.getType() == 106) {
            q1 q1Var = (q1) ((z40.l) n1Var);
            if (q1Var.K() != null) {
                str3 = q1Var.K().F;
                str2 = q1Var.K().f411671e.f406577d;
            } else {
                m2.j("MicroMsg.voipcs.VoipCSService", "search Or Recommend items is null or empty !", null);
                str2 = "";
            }
            ((VoipCSMainUI) this.f167200d).L6(str3, str2);
            return;
        }
        if (n1Var.getType() != 285) {
            if (n1Var.getType() == 312) {
                bp6 bp6Var = (bp6) ((ae4.e) n1Var).f2751e.f66621b.f66604a;
                if (bp6Var.f395809d == g.da().f444390a.f166835r && bp6Var.f395810e == g.da().f444390a.f166841t) {
                    m2.j("MicroMsg.voipcs.VoipCSService", "report data success!", null);
                    return;
                }
                return;
            }
            return;
        }
        m2.j("MicroMsg.voipcs.VoipCSService", "Redirect response:" + i16 + " errCode:" + i17, null);
        if (i17 != 0) {
            m2.j("MicroMsg.voipcs.VoipCSService", " redirect response with error code:" + i17, null);
            return;
        }
        yo6 yo6Var = (yo6) ((ae4.d) n1Var).f2749e.f66621b.f66604a;
        StringBuilder sb6 = new StringBuilder("roomid ");
        sb6.append(yo6Var.f415383d);
        sb6.append(" key ");
        sb6.append(yo6Var.f415384e);
        sb6.append("relay addr cnt ");
        LinkedList<po6> linkedList4 = yo6Var.f415385f;
        sb6.append(linkedList4.size());
        m2.j("MicroMsg.voipcs.VoipCSService", sb6.toString(), null);
        lo6 lo6Var3 = new lo6();
        for (po6 po6Var3 : linkedList4) {
            ko6 ko6Var3 = new ko6();
            ko6Var3.f403321f = po6Var3.f407547d;
            ko6Var3.f403320e = po6Var3.f407548e;
            lo6Var3.f404293e.add(ko6Var3);
        }
        lo6Var3.f404292d = linkedList4.size();
        bc5 bc5Var2 = new bc5();
        ac5 ac5Var2 = new ac5();
        ac5Var2.f394633d = 0;
        ac5Var2.f394634e = "";
        ac5Var2.f394635f = "";
        ac5Var2.f394636g = 4;
        ac5Var2.f394637h = 4;
        ac5Var2.f394638i = 2;
        ac5Var2.f394639m = lo6Var3;
        ac5Var2.f394640n = new lo6();
        bc5Var2.f395452e.add(ac5Var2);
        bc5Var2.f395451d = 1;
        try {
            byteArray = bc5Var2.toByteArray();
        } catch (Exception unused2) {
            m2.e("MicroMsg.voipcs.VoipCSService", "conn info to byte array fail..", null);
        }
        if (byteArray == null || (iAddNewRelayConns = g.da().f444390a.AddNewRelayConns(byteArray, byteArray.length, 1, false)) == 0) {
            return;
        }
        d0.b("MicroMsg.voipcs.VoipCSService", "redirect relay conns fail ret:" + iAddNewRelayConns);
    }
}
