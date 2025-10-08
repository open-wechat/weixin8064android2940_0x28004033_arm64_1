package gw0;

import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelbase.z1;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import rg0.j1;
import wq4.ao6;
import wq4.fo6;
import wq4.ho6;
import wq4.nh5;
import wq4.oh5;
import wq4.zn6;
import yy0.q1;

/* loaded from: classes7.dex */
public class g extends a implements l0 {
    public final int A;
    public final boolean B;
    public String[] C;
    public int D;
    public LinkedList E;
    public int F;
    public final q3 G;

    /* renamed from: d */
    public u0 f256513d;

    /* renamed from: e */
    public int f256514e;

    /* renamed from: f */
    public int f256515f;

    /* renamed from: g */
    public int f256516g;

    /* renamed from: h */
    public final z f256517h;

    /* renamed from: i */
    public boolean f256518i;

    /* renamed from: m */
    public String f256519m;

    /* renamed from: n */
    public String f256520n;

    /* renamed from: o */
    public final Map f256521o;

    /* renamed from: p */
    public boolean f256522p;

    /* renamed from: q */
    public Long f256523q;

    /* renamed from: r */
    public boolean f256524r;

    /* renamed from: s */
    public boolean f256525s;

    /* renamed from: t */
    public boolean f256526t;

    /* renamed from: u */
    public int f256527u;

    /* renamed from: v */
    public int f256528v;

    /* renamed from: w */
    public final String f256529w;

    /* renamed from: x */
    public final oh5 f256530x;

    /* renamed from: y */
    public final int f256531y;

    /* renamed from: z */
    public final int f256532z;

    public g(String str, String str2, String str3, int i16, int i17, int i18, boolean z16) {
        this.f256514e = 0;
        this.f256515f = 0;
        this.f256516g = 120;
        this.f256518i = false;
        this.f256521o = new HashMap();
        this.f256522p = false;
        this.f256523q = 0L;
        this.f256524r = false;
        this.f256525s = false;
        this.f256526t = true;
        this.f256527u = 0;
        this.f256528v = 0;
        this.f256529w = null;
        this.f256530x = null;
        this.f256532z = 0;
        this.A = 0;
        this.B = false;
        this.C = new String[0];
        this.D = 0;
        this.E = new LinkedList();
        this.F = 3960;
        this.G = new f(this, j1.e().a());
        this.f256529w = str;
        this.f256517h = new z(str2);
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str3;
        oh5Var.f406578e = true;
        this.f256530x = oh5Var;
        this.f256531y = i16;
        this.f256532z = i17;
        this.A = i18;
        this.B = z16;
        m2.j("MicroMsg.NetSceneNewVoiceInput", "NetSceneNewVoiceInput filename:%s,session:%s,vadVersion:%s, langType:%d, scene:%s, removeVad:%s", str, str2, str3, Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16));
    }

    @Override // gw0.a
    public String K() {
        return this.f256519m;
    }

    @Override // gw0.a
    public String L() {
        return this.f256520n;
    }

    @Override // gw0.a
    public int M() {
        return this.f256515f;
    }

    @Override // gw0.a
    public int N() {
        return this.f256514e;
    }

    @Override // gw0.a
    public String[] O() {
        return this.C;
    }

    @Override // gw0.a
    public long P() {
        return 0L;
    }

    @Override // gw0.a
    public List Q() {
        return this.f256517h.e();
    }

    @Override // gw0.a
    public boolean R() {
        return this.f256518i;
    }

    @Override // gw0.a
    public void S() {
        this.f256522p = true;
    }

    public void T() {
        eo.k.c();
        if (this.f256525s) {
            return;
        }
        this.f256525s = true;
        W();
        s1 s1VarD = j1.d();
        int iHashCode = hashCode();
        s1VarD.getClass();
        m2.o("MicroMsg.NetSceneQueue", "cancelAllImp sceneHashCode:%d", Integer.valueOf(iHashCode));
        z1 z1Var = new z1(s1VarD, iHashCode);
        q1 q1Var = s1VarD.f66680r;
        q1Var.getClass();
        q1Var.a(z1Var, 0L, true);
        y yVarH = this.f256517h.h(this.f256527u);
        if (yVarH != null) {
            this.f256528v = 0;
            j1.e().j(new e(this, yVarH));
        }
    }

    public boolean U() {
        return this.f256517h.g() || this.f256515f != 0;
    }

    public boolean V() {
        this.G.removeMessages(291);
        if ((U() && this.f256522p) || this.f256524r) {
            m2.j("MicroMsg.NetSceneNewVoiceInput", "preDoScene return", null);
            return false;
        }
        y yVarH = this.f256517h.h(this.f256527u);
        if (yVarH == null) {
            this.G.sendEmptyMessageDelayed(291, this.f256516g * 2);
            return true;
        }
        long jMin = Math.min(w6.l(this.f256529w), yVarH.f256604d);
        if (jMin <= 0) {
            m2.e("MicroMsg.NetSceneNewVoiceInput", "nowMarkLen <= 0 read failed :%s", this.f256529w);
            this.f256514e = eo.k.a() + CodecError.DEQUEUEINPUTBUFFER_ILLEGAL;
            this.f256528v = 0;
            T();
            u0 u0Var = this.f256513d;
            if (u0Var != null) {
                u0Var.onSceneEnd(3, -1, "ReadFileLengthError", this);
            }
            return false;
        }
        int i16 = (int) (jMin - this.f256527u);
        this.f256528v = i16;
        if (i16 < 0) {
            m2.j("MicroMsg.NetSceneNewVoiceInput", "canReadLen < 0 length:%s ", Integer.valueOf(i16));
            this.f256514e = eo.k.a() + CodecError.DEQUEUEINPUTBUFFER_ILLEGAL;
            this.G.sendEmptyMessageDelayed(291, this.f256516g * 2);
            return false;
        }
        if (this.f256528v >= 500 || yVarH.f256605e <= 5) {
            this.G.sendEmptyMessageDelayed(291, this.f256516g);
        } else {
            this.G.sendEmptyMessageDelayed(291, this.f256516g * 2);
        }
        return true;
    }

    public final void W() {
        eo.k.c();
        q3 q3Var = this.G;
        if (q3Var != null) {
            q3Var.removeMessages(291);
        }
        this.f256524r = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) throws Throwable {
        this.f256513d = u0Var;
        if ((this.f256532z >= 15) == true) {
            m2.j("MicroMsg.NetSceneNewVoiceInput", "doScene MM_VOICE_TRANSSCENE_INPUTBOX  goNewCgi!  fileName:%s", this.f256529w);
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new zn6();
            lVar.f66575b = new ao6();
            lVar.f66576c = "/cgi-bin/micromsg-bin/voice_recognize";
            lVar.f66577d = 12220;
            int i16 = this.D;
            if (i16 > 0) {
                lVar.f66582i = i16 * 1000;
            }
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            oVarA.getReqObj().setShortSupport(false);
            zn6 zn6Var = (zn6) oVarA.f66620a.f66594a;
            y yVarH = this.f256517h.h(this.f256527u);
            zn6Var.f416253e = this.f256532z;
            if (yVarH == null) {
                zn6Var.f416252d = "0";
                zn6Var.f416254f = com.tencent.mm.protobuf.g.b(new byte[0]);
                zn6Var.f416255g = 2;
                zn6Var.f416256h = true;
                zn6Var.f416257i = 0;
                zn6Var.f416258m = com.tencent.mm.protobuf.g.b(new byte[0]);
                ((HashMap) this.f256521o).put(Integer.valueOf(zn6Var.f416257i), Long.valueOf(System.currentTimeMillis()));
                System.currentTimeMillis();
                return dispatch(sVar, oVarA, this);
            }
            yVarH.f256602b = true;
            if (this.f256525s) {
                yVarH.f256603c = true;
                zn6Var.f416254f = com.tencent.mm.protobuf.g.b(new byte[0]);
                m2.j("MicroMsg.NetSceneNewVoiceInput", "send last packet", null);
            } else {
                int i17 = this.f256528v;
                int i18 = this.F;
                if (i17 > i18) {
                    this.f256528v = i18;
                    yVarH.f256603c = false;
                } else if (i17 <= i18 && (yVarH.f256604d != Integer.MAX_VALUE || this.f256522p)) {
                    yVarH.f256603c = true;
                }
                zn6Var.f416254f = com.tencent.mm.protobuf.g.b(w6.O(this.f256529w, this.f256527u, this.f256528v));
            }
            zn6Var.f416252d = yVarH.f256601a;
            zn6Var.f416256h = yVarH.f256603c;
            zn6Var.f416255g = 2;
            int i19 = yVarH.f256605e + 1;
            yVarH.f256605e = i19;
            zn6Var.f416257i = i19;
            com.tencent.mm.protobuf.g gVarB = this.f256517h.f256612b;
            if (gVarB == null) {
                gVarB = com.tencent.mm.protobuf.g.b(new byte[0]);
            }
            zn6Var.f416258m = gVarB;
            ((HashMap) this.f256521o).put(Integer.valueOf(zn6Var.f416257i), Long.valueOf(System.currentTimeMillis()));
            m2.j("MicroMsg.NetSceneNewVoiceInput", " goNewCgi voice_id: %s, is_end:%s", zn6Var.f416252d, Boolean.valueOf(zn6Var.f416256h));
            int length = this.f256527u + zn6Var.f416254f.f181696a.length;
            this.f256527u = length;
            m2.j("MicroMsg.NetSceneNewVoiceInput", "clientId %s oldReadOffset %s", yVarH.f256601a, Integer.valueOf(length));
            if (yVarH.f256605e == 1) {
                m2.j("MicroMsg.NetSceneNewVoiceInput", "time flee send seq 1 time = %s", Long.valueOf(System.currentTimeMillis()));
            }
            System.currentTimeMillis();
            return dispatch(sVar, oVarA, this);
        }
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66574a = new fo6();
        lVar2.f66575b = new ho6();
        lVar2.f66576c = "/cgi-bin/micromsg-bin/voicetrans";
        lVar2.f66577d = 235;
        lVar2.f66578e = 381;
        lVar2.f66579f = 1000000381;
        com.tencent.mm.modelbase.o oVarA2 = lVar2.a();
        oVarA2.getReqObj().setShortSupport(false);
        fo6 fo6Var = (fo6) oVarA2.f66620a.f66594a;
        y yVarH2 = this.f256517h.h(this.f256527u);
        fo6Var.f399269q = this.f256532z;
        if (yVarH2 == null) {
            fo6Var.f399259d = new nh5();
            fo6Var.f399260e = this.f256527u;
            fo6Var.f399261f = "0";
            fo6Var.f399262g = 1;
            fo6Var.f399263h = 2;
            fo6Var.f399264i = 0;
            LinkedList linkedListD = this.f256517h.d();
            fo6Var.f399266n = linkedListD;
            fo6Var.f399265m = linkedListD.size();
            fo6Var.f399267o = this.f256530x;
            fo6Var.f399268p = this.f256531y;
            fo6Var.f399270r = this.B ? 1 : 0;
            Iterator it = fo6Var.f399266n.iterator();
            while (it.hasNext()) {
                String str = ((oh5) it.next()).f406577d;
            }
            System.currentTimeMillis();
            return dispatch(sVar, oVarA2, this);
        }
        yVarH2.f256602b = true;
        if (this.f256525s) {
            yVarH2.f256603c = true;
            fo6Var.f399259d = new nh5();
            m2.j("MicroMsg.NetSceneNewVoiceInput", "send last packet", null);
        } else {
            int i26 = this.f256528v;
            int i27 = this.F;
            if (i26 > i27) {
                this.f256528v = i27;
                yVarH2.f256603c = false;
            } else if (i26 <= i27 && (yVarH2.f256604d != Integer.MAX_VALUE || this.f256522p)) {
                yVarH2.f256603c = true;
            }
            byte[] bArrO = w6.O(this.f256529w, this.f256527u, this.f256528v);
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrO);
            fo6Var.f399259d = nh5Var;
        }
        fo6Var.f399260e = this.f256527u;
        fo6Var.f399261f = yVarH2.f256601a;
        fo6Var.f399262g = yVarH2.f256603c ? 1 : 0;
        fo6Var.f399263h = 2;
        int i28 = yVarH2.f256605e + 1;
        yVarH2.f256605e = i28;
        fo6Var.f399264i = i28;
        LinkedList linkedListD2 = this.f256517h.d();
        fo6Var.f399266n = linkedListD2;
        fo6Var.f399265m = linkedListD2.size();
        fo6Var.f399267o = this.f256530x;
        fo6Var.f399268p = this.f256531y;
        fo6Var.f399270r = this.B ? 1 : 0;
        eo.k.c();
        int i29 = this.f256527u + fo6Var.f399259d.f405658d;
        this.f256527u = i29;
        m2.j("MicroMsg.NetSceneNewVoiceInput", "clientId %s oldReadOffset %s", yVarH2.f256601a, Integer.valueOf(i29));
        if (yVarH2.f256605e == 1) {
            m2.j("MicroMsg.NetSceneNewVoiceInput", "time flee send seq 1 time = %s", Long.valueOf(System.currentTimeMillis()));
        }
        System.currentTimeMillis();
        return dispatch(sVar, oVarA2, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return this.f256532z >= 15 ? 12220 : 235;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean isSupportConcurrent() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:298:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0312  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r29, int r30, int r31, java.lang.String r32, com.tencent.mm.network.v0 r33, byte[] r34) {
        /*
            Method dump skipped, instructions count: 967
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gw0.g.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 2000;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(o1 o1Var) {
        m2.s("MicroMsg.NetSceneNewVoiceInput", eo.k.c() + " setSecurityCheckError e: %s", o1Var);
        if (o1Var == o1.EReachMaxLimit) {
            T();
            this.f256513d.onSceneEnd(3, -1, "SecurityCheckError", this);
        }
    }

    public g(String str, z zVar, String str2, int i16, int i17, boolean z16) {
        this.f256514e = 0;
        this.f256515f = 0;
        this.f256516g = 120;
        this.f256518i = false;
        this.f256521o = new HashMap();
        this.f256522p = false;
        this.f256523q = 0L;
        this.f256524r = false;
        this.f256525s = false;
        this.f256526t = true;
        this.f256527u = 0;
        this.f256528v = 0;
        this.f256529w = null;
        this.f256530x = null;
        this.f256532z = 0;
        this.A = 0;
        this.B = false;
        this.C = new String[0];
        this.D = 0;
        this.E = new LinkedList();
        this.F = 3960;
        this.G = new f(this, j1.e().a());
        this.f256529w = str;
        this.f256517h = zVar;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str2;
        oh5Var.f406578e = true;
        this.f256530x = oh5Var;
        this.f256531y = i16;
        this.f256532z = i17;
        this.B = z16;
        m2.j("MicroMsg.NetSceneNewVoiceInput", "NetSceneNewVoiceInput filename:%s,container:%s,vadVersion:%s, langType:%d, scene:%s, removeVad:%s", str, zVar, str2, Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16));
    }
}
