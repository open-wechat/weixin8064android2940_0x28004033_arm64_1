package nd4;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.model.i1;
import com.tencent.mm.plugin.voip.model.i2;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.u7;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import jt.r0;
import jt.s0;
import nt0.x1;
import p53.u0;

/* loaded from: classes13.dex */
public final class m0 implements z {
    public boolean A;
    public com.tencent.mm.plugin.voip.ui.f B;
    public boolean C;

    /* renamed from: a */
    public q3 f310453a;

    /* renamed from: b */
    public SensorController f310454b;

    /* renamed from: c */
    public u7 f310455c;

    /* renamed from: e */
    public boolean f310457e;

    /* renamed from: f */
    public di5.l f310458f;

    /* renamed from: h */
    public boolean f310460h;

    /* renamed from: i */
    public long f310461i;

    /* renamed from: j */
    public final boolean f310462j;

    /* renamed from: m */
    public o0 f310465m;

    /* renamed from: n */
    public final ho4.f f310466n;

    /* renamed from: o */
    public ho4.j0 f310467o;

    /* renamed from: p */
    public boolean f310468p;

    /* renamed from: q */
    public final boolean f310469q;

    /* renamed from: r */
    public r0 f310470r;

    /* renamed from: s */
    public r0 f310471s;

    /* renamed from: t */
    public r0 f310472t;

    /* renamed from: u */
    public final mf1.p f310473u;

    /* renamed from: v */
    public boolean f310474v;

    /* renamed from: w */
    public boolean f310475w;

    /* renamed from: x */
    public boolean f310476x;

    /* renamed from: y */
    public boolean f310477y;

    /* renamed from: z */
    public jd4.t f310478z;

    /* renamed from: d */
    public long f310456d = -1;

    /* renamed from: g */
    public long f310459g = -1;

    /* renamed from: k */
    public long f310463k = -1;

    /* renamed from: l */
    public int f310464l = -1;

    public m0() {
        i0 i0Var = new i0(this);
        this.f310466n = i0Var;
        this.f310469q = b0.e();
        this.f310473u = new mf1.p(new e0(this));
        ho4.j0 j0VarIg = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.e0.f263793c, i0Var);
        this.f310467o = j0VarIg;
        if (j0VarIg != null && ((io4.e) j0VarIg).f271784c) {
            m2.j("MicroMsg.VoIP.VoIPAudioManager", "requestAudioFocus: gain focus", null);
            k(false);
        } else {
            m2.j("MicroMsg.VoIP.VoIPAudioManager", "requestAudioFocus: not gain focus", null);
            k(true);
        }
        this.f310453a = new q3("mSensorHandler");
        this.f310478z = new jd4.t();
        this.f310462j = b();
        this.A = true;
    }

    public int a() {
        r0 r0Var;
        if (!tl3.f0.h()) {
            r0 r0Var2 = this.f310472t;
            if (r0Var2 != null) {
                return r0Var2.f284104a;
            }
            return -1;
        }
        if (this.C) {
            r0Var = this.f310470r;
            if (r0Var == null) {
                return -1;
            }
        } else {
            r0Var = this.f310471s;
            if (r0Var == null) {
                return -1;
            }
        }
        return r0Var.f284104a;
    }

    public boolean b() {
        this.f310473u.getClass();
        return ((jk.g) ((s0) bv4.n0.c(s0.class))).Ca();
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x005b, code lost:
    
        if ((r0 != null && r0.f284104a == 2) == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0086, code lost:
    
        if ((r0 != null && r0.f284104a == 2) == false) goto L177;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(boolean r13) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nd4.m0.c(boolean):void");
    }

    public void d() {
        Bundle bundle = new Bundle();
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "end");
        bundle.putInt("streamType", nf1.f.f310832h.g(((jk.g) ((s0) bv4.n0.c(s0.class))).Ca()));
        ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).ma(tl3.i.VOIP, bundle);
    }

    public void e(String username, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(username, "username");
        Bundle bundle = new Bundle();
        bundle.putInt("isVideoCall", !z16 ? 1 : 0);
        bundle.putString(d4.COL_USERNAME, username);
        bundle.putBoolean("isOutCall", z17);
        int i16 = this.f310464l;
        boolean z18 = false;
        if (i16 != -1 ? i16 == 1 : !(z17 && !z16)) {
            z18 = true;
        }
        bundle.putBoolean("isSpeakOn", z18);
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "start");
        i2 i2VarFa = yc4.v.fa();
        long j16 = i2VarFa != null ? i2VarFa.f166596w : 0L;
        long jCurrentTimeMillis = j16 > 0 ? System.currentTimeMillis() - j16 : 0L;
        bundle.putLong("seekStartMs", jCurrentTimeMillis);
        m2.j("MicroMsg.VoIP.VoIPAudioManager", "continuePlayStartRing username:" + username + ", isVideoCall:" + z16 + ", isOutCall:" + z17 + ", seekStart:" + jCurrentTimeMillis, null);
        this.C = ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).ma(tl3.i.VOIP, bundle);
    }

    public void f() {
        this.f310473u.b();
        ho4.j0 j0Var = this.f310467o;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        this.f310471s = null;
        this.f310470r = null;
        this.f310467o = null;
        j();
    }

    public final void g() {
        String strR;
        String str;
        if (this.f310465m == null) {
            m2.e("MicroMsg.VoIP.VoIPAudioManager", "current state machine not init,wait connect to conntinue play", null);
            return;
        }
        h();
        o0 o0Var = this.f310465m;
        if (o0Var != null) {
            if (!this.A || !n0.e(o0Var.f310485a)) {
                m2.e("MicroMsg.VoIP.VoIPAudioManager", "not allow to play tts cause " + this.A + " && " + n0.e(o0Var.f310485a), null);
                return;
            }
            this.A = false;
            if (this.f310475w || !fd4.f.f227957a.a()) {
                if (!this.f310475w) {
                    m2.e("MicroMsg.VoIP.VoIPAudioManager", "direct play ringtone nor tts cause not support tts", null);
                }
                String str2 = yc4.v.fa().f166574a.f166414u;
                if (str2 == null) {
                    return;
                }
                e(str2, yc4.v.fa().f166574a.f166415v, yc4.v.fa().f166574a.f166416w);
                return;
            }
            String str3 = yc4.v.fa().f166574a.f166414u;
            if (str3 == null) {
                return;
            }
            ((o53.a) ((u0) bv4.n0.c(u0.class))).getClass();
            String strC = x1.c(str3);
            boolean z16 = yc4.v.fa().f166574a.f166415v;
            boolean z17 = yc4.v.fa().f166574a.f166416w;
            if (!ho.b.a()) {
                strR = z16 ? is4.a.r(a3.f181960a, R.string.j4t) : is4.a.r(a3.f181960a, R.string.j4v);
            } else if (z16) {
                strR = strC + is4.a.r(a3.f181960a, R.string.j4s);
            } else {
                strR = strC + is4.a.r(a3.f181960a, R.string.j4u);
            }
            String str4 = strR;
            if (ho.b.a()) {
                if (z16) {
                    str = "video_" + str3 + '_' + strC + "_showDetail";
                } else {
                    str = "voice_" + str3 + '_' + strC + "_showDetail";
                }
            } else if (z16) {
                str = "video_" + str3 + '_' + strC + "_hideDetail";
            } else {
                str = "voice_" + str3 + '_' + strC + "_hideDetail";
            }
            String str5 = str;
            fd4.e eVar = fd4.e.f227951a;
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            eVar.b(context, new k0(str5, str4, this, str3, z16, z17));
        }
    }

    public final void h() {
        o0 o0Var = this.f310465m;
        if (o0Var != null) {
            if (!n0.h(o0Var.f310485a)) {
                int i16 = o0Var.f310485a;
                if (!(258 == i16 || 259 == i16 || 4 == i16 || 5 == i16)) {
                    if (i16 == 262 || i16 == 8) {
                        fd4.f.f227957a.d();
                        return;
                    } else if (this.f310475w) {
                        fd4.f.f227957a.f();
                        return;
                    } else {
                        fd4.f.f227957a.e();
                        return;
                    }
                }
            }
            fd4.f.f227957a.c();
        }
    }

    public void i(com.tencent.mm.plugin.voip.ui.f fVar) {
        com.tencent.mm.plugin.voip.ui.f fVar2;
        r0 r0Var;
        this.B = fVar;
        if (tl3.f0.h()) {
            int i16 = -1;
            if (!this.C ? (r0Var = this.f310471s) != null : (r0Var = this.f310470r) != null) {
                i16 = r0Var.f284104a;
            }
            com.tencent.mm.plugin.voip.ui.f fVar3 = this.B;
            if (fVar3 != null) {
                fVar3.L(i16);
            }
        } else {
            r0 r0Var2 = this.f310472t;
            if (r0Var2 != null && (fVar2 = this.B) != null) {
                fVar2.n0(r0Var2);
            }
        }
        com.tencent.mm.plugin.voip.ui.f fVar4 = this.B;
        if (fVar4 != null) {
            fVar4.j2(this.f310473u.a());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j() {
        /*
            Method dump skipped, instructions count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nd4.m0.j():void");
    }

    public final void k(boolean z16) {
        if (js4.d.b() && js4.d.g()) {
            ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).sa(z16);
            i1 i1Var = yc4.v.fa().f166574a.f166394a.A;
            i1Var.R = z16;
            if (i1Var.f166544a != null) {
                i1Var.f166544a.S = z16;
            }
        }
    }

    public final void l(int i16, boolean z16) {
        if (i16 == 3 || i16 == 4) {
            this.f310464l = a();
        }
        this.f310473u.c(i16, z16);
    }

    public boolean m(r0 info) {
        kotlin.jvm.internal.o.g(info, "info");
        if (tl3.f0.h()) {
            if (this.C) {
                this.f310471s = info;
                this.f310470r = info;
            } else {
                this.f310471s = info;
            }
        }
        this.f310473u.c(info.f284104a, true);
        return true;
    }

    public void n() {
        q3 q3Var = this.f310453a;
        if (q3Var != null) {
            q3Var.post(new l0(this));
        }
    }
}
