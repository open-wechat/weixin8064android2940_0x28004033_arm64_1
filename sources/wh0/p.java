package wh0;

import android.content.Context;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveP2pStatReportStruct;
import com.tencent.mm.network.s0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.InputStream;
import java.util.Scanner;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes11.dex */
public final class p {
    public static p W;
    public static boolean X;
    public long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public long f391970J;
    public long K;
    public long L;
    public long M;
    public long N;
    public long O;
    public long P;
    public boolean R;
    public Context S;

    /* renamed from: a, reason: collision with root package name */
    public int f391971a;

    /* renamed from: b, reason: collision with root package name */
    public int f391972b;

    /* renamed from: c, reason: collision with root package name */
    public int f391973c;

    /* renamed from: d, reason: collision with root package name */
    public int f391974d;

    /* renamed from: e, reason: collision with root package name */
    public int f391975e;

    /* renamed from: f, reason: collision with root package name */
    public int f391976f;

    /* renamed from: g, reason: collision with root package name */
    public int f391977g;

    /* renamed from: h, reason: collision with root package name */
    public int f391978h;

    /* renamed from: q, reason: collision with root package name */
    public String f391987q;

    /* renamed from: t, reason: collision with root package name */
    public boolean f391990t;

    /* renamed from: u, reason: collision with root package name */
    public volatile boolean f391991u;

    /* renamed from: w, reason: collision with root package name */
    public long f391993w;

    /* renamed from: x, reason: collision with root package name */
    public long f391994x;

    /* renamed from: y, reason: collision with root package name */
    public long f391995y;

    /* renamed from: z, reason: collision with root package name */
    public long f391996z;

    /* renamed from: i, reason: collision with root package name */
    public int f391979i = 1;

    /* renamed from: j, reason: collision with root package name */
    public String f391980j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f391981k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f391982l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f391983m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f391984n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f391985o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f391986p = "";

    /* renamed from: r, reason: collision with root package name */
    public String f391988r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f391989s = "";

    /* renamed from: v, reason: collision with root package name */
    public volatile boolean f391992v = true;
    public String Q = "";
    public final e4 T = new e4("MicroMsg.MMXp2pWrapper", (d4) new j(this), true);
    public final e4 U = new e4("MicroMsg.MMXp2pWrapper", (d4) new g(this), true);
    public final s0 V = new e(this);

    static {
        new a(null);
    }

    public static final /* synthetic */ String a(p pVar) {
        pVar.getClass();
        return "MicroMsg.MMXp2pWrapper";
    }

    public final String b(InputStream inputStream) {
        Scanner scannerUseDelimiter = new Scanner(inputStream, rv.f32703b).useDelimiter("\\A");
        if (!scannerUseDelimiter.hasNext()) {
            return "";
        }
        String next = scannerUseDelimiter.next();
        kotlin.jvm.internal.o.f(next, "next(...)");
        return next;
    }

    public final void c(boolean z16) {
        X = z16;
        if (z16) {
            g(a3.f181960a);
        }
        m2.j("MicroMsg.MMXp2pWrapper", "xp2p Wrapper enableP2p: " + X, null);
    }

    public final void d(String str) throws JSONException {
        String str2;
        JSONObject jSONObject;
        long jOptLong;
        long jOptLong2;
        String strOptString;
        long jOptLong3;
        long jOptLong4;
        long jOptLong5;
        long jOptLong6;
        long jOptLong7;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        long jOptLong8;
        long jOptLong9;
        long jOptLong10;
        long jOptLong11;
        long jOptLong12;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        long j16;
        long j17;
        long j18;
        long j19;
        long j26;
        String str3;
        long j27;
        long j28;
        long j29;
        long j36;
        long j37;
        long j38;
        long j39;
        long j46;
        long j47;
        long j48;
        long j49;
        long j56;
        long j57;
        long j58;
        long j59;
        try {
            jSONObject = new JSONObject(str).getJSONObject("flow");
            jOptLong = jSONObject.optLong("p2pBytes", 0L);
            jOptLong2 = jSONObject.optLong("cdnBytes", 0L);
            strOptString = jSONObject.optString("nat_str", "");
            jOptLong3 = jSONObject.optLong("p2p_upload_switch", 0L);
            jOptLong4 = jSONObject.optLong("p2p_download_switch", 0L);
            jOptLong5 = jSONObject.optLong("connected", 0L);
            jOptLong6 = jSONObject.optLong("standby_c", 0L);
            jOptLong7 = jSONObject.optLong("load", 0L);
            strOptString2 = jSONObject.optString("isp", "");
            strOptString3 = jSONObject.optString("url", "");
            strOptString4 = jSONObject.optString("xs_full_url", "");
            jOptLong8 = jSONObject.optLong("xs_4xx_status", 0L);
            jOptLong9 = jSONObject.optLong("total_pieces", 0L);
            jOptLong10 = jSONObject.optLong("verify_pieces", 0L);
            jOptLong11 = jSONObject.optLong("invalid_pieces", 0L);
            jOptLong12 = jSONObject.optLong("tag_missed_invalid_pieces", 0L);
            strOptString5 = jSONObject.optString("uuid", "");
            strOptString6 = jSONObject.optString("pieceid", "");
            strOptString7 = jSONObject.optString("send", "");
            strOptString8 = jSONObject.optString("recv", "");
            str2 = "";
        } catch (JSONException e16) {
            e = e16;
            str2 = "";
        }
        try {
            long jOptLong13 = jSONObject.optLong("abnormal_ts_count", 0L);
            long jOptLong14 = jSONObject.optLong("play_ori_by_no_sei", 0L);
            long jOptLong15 = jSONObject.optLong("buffer_length", 0L);
            long jOptLong16 = jSONObject.optLong("max_cdn_firstframe", 0L);
            long jOptLong17 = jSONObject.optLong("max_p2p_firstframe", 0L);
            long jOptLong18 = jSONObject.optLong("first_frame_t", 0L);
            long jOptLong19 = jSONObject.optLong("active_punch_total", 0L);
            long jOptLong20 = jSONObject.optLong("acitve_punch_succ", 0L);
            long jOptLong21 = jSONObject.optLong("passive_punch_total", 0L);
            long jOptLong22 = jSONObject.optLong("passive_punch_succ", 0L);
            long jOptLong23 = jSONObject.optLong("punch_hole", 0L);
            long jOptLong24 = jSONObject.optLong("played_bytes", 0L);
            long jOptLong25 = jSONObject.optLong("fullstream_bytes", 0L);
            long jOptLong26 = jSONObject.optLong("cdn_substream_bytes", 0L);
            long jOptLong27 = jSONObject.optLong("fillup_bytes", 0L);
            long jOptLong28 = jSONObject.optLong("xntp_bytes", 0L);
            long jOptLong29 = jSONObject.optLong("turn_bytes", 0L);
            long jOptLong30 = jSONObject.optLong("punch_bytes", 0L);
            long jOptLong31 = jSONObject.optLong("tlive_errmsg_early", 0L);
            long jOptLong32 = jSONObject.optLong("tlive_errmsg_miss", 0L);
            long jOptLong33 = jSONObject.optLong("tlive_errmsg_expire", 0L);
            long jOptLong34 = jSONObject.optLong("subscribe_failure_c", 0L);
            long jOptLong35 = jSONObject.optLong("subscribe_refused_c", 0L);
            long jOptLong36 = jSONObject.optLong("subscribe_request_c", 0L);
            long jOptLong37 = jSONObject.optLong("subscribe_success_c", 0L);
            long jOptLong38 = jSONObject.optLong("subscribe_timeout_c", 0L);
            long jOptLong39 = jSONObject.optLong("toofar_subscribe_c", 0L);
            long jOptLong40 = jSONObject.optLong("too_depth_subscribe_c", 0L);
            long jOptLong41 = jSONObject.optLong("checkout_subscribe_c", 0L);
            long j66 = this.f391993w;
            if (jOptLong >= j66) {
                j16 = jOptLong - j66;
                this.f391993w = jOptLong;
            } else {
                j16 = 0;
            }
            long j67 = this.f391994x;
            if (jOptLong2 >= j67) {
                this.f391994x = jOptLong2;
                j17 = jOptLong41;
                j18 = jOptLong2 - j67;
            } else {
                j17 = jOptLong41;
                j18 = 0;
            }
            long j68 = this.f391995y;
            if (jOptLong8 >= j68) {
                j19 = jOptLong8 - j68;
                this.f391995y = jOptLong8;
            } else {
                j19 = 0;
            }
            long j69 = this.f391996z;
            if (jOptLong9 >= j69) {
                this.f391996z = jOptLong9;
                j26 = jOptLong9 - j69;
            } else {
                j26 = 0;
            }
            long j76 = this.A;
            if (jOptLong10 >= j76) {
                this.A = jOptLong10;
                str3 = strOptString7;
                j27 = jOptLong10 - j76;
            } else {
                str3 = strOptString7;
                j27 = 0;
            }
            long j77 = this.B;
            if (jOptLong11 >= j77) {
                j28 = jOptLong11 - j77;
                this.B = jOptLong11;
            } else {
                j28 = 0;
            }
            long j78 = this.C;
            if (jOptLong12 >= j78) {
                j29 = jOptLong12 - j78;
                this.C = jOptLong12;
            } else {
                j29 = 0;
            }
            long j79 = this.D;
            if (jOptLong19 >= j79) {
                j36 = jOptLong19 - j79;
                this.D = jOptLong19;
            } else {
                j36 = 0;
            }
            long j86 = this.E;
            if (jOptLong20 >= j86) {
                j37 = jOptLong20 - j86;
                this.E = jOptLong20;
            } else {
                j37 = 0;
            }
            long j87 = this.F;
            if (jOptLong21 >= j87) {
                j38 = jOptLong21 - j87;
                this.F = jOptLong21;
            } else {
                j38 = 0;
            }
            long j88 = this.G;
            if (jOptLong22 >= j88) {
                j39 = jOptLong22 - j88;
                this.G = jOptLong22;
            } else {
                j39 = 0;
            }
            long j89 = this.H;
            if (jOptLong23 >= j89) {
                j46 = jOptLong23 - j89;
                this.H = jOptLong23;
            } else {
                j46 = 0;
            }
            long j96 = this.I;
            if (jOptLong24 >= j96) {
                j47 = jOptLong24 - j96;
                this.I = jOptLong24;
            } else {
                j47 = 0;
            }
            long j97 = this.f391970J;
            if (jOptLong25 >= j97) {
                j48 = jOptLong25 - j97;
                this.f391970J = jOptLong25;
            } else {
                j48 = 0;
            }
            long j98 = this.K;
            if (jOptLong26 >= j98) {
                j49 = jOptLong26 - j98;
                this.K = jOptLong26;
            } else {
                j49 = 0;
            }
            long j99 = this.L;
            if (jOptLong27 >= j99) {
                j56 = jOptLong27 - j99;
                this.L = jOptLong27;
            } else {
                j56 = 0;
            }
            long j100 = this.M;
            if (jOptLong28 >= j100) {
                j57 = jOptLong28 - j100;
                this.M = jOptLong28;
            } else {
                j57 = 0;
            }
            long j101 = this.N;
            if (jOptLong29 >= j101) {
                j58 = jOptLong29 - j101;
                this.N = jOptLong29;
            } else {
                j58 = 0;
            }
            long j102 = this.O;
            if (jOptLong30 >= j102) {
                j59 = jOptLong30 - j102;
                this.O = jOptLong30;
            } else {
                j59 = 0;
            }
            FinderLiveP2pStatReportStruct finderLiveP2pStatReportStruct = new FinderLiveP2pStatReportStruct();
            finderLiveP2pStatReportStruct.f54403d = this.P;
            finderLiveP2pStatReportStruct.f54404e = finderLiveP2pStatReportStruct.b("finderNickname", this.Q, true);
            finderLiveP2pStatReportStruct.f54405f = j16;
            finderLiveP2pStatReportStruct.f54406g = j18;
            finderLiveP2pStatReportStruct.f54407h = finderLiveP2pStatReportStruct.b("natType", strOptString, true);
            finderLiveP2pStatReportStruct.f54408i = jOptLong3;
            finderLiveP2pStatReportStruct.f54409j = jOptLong4;
            finderLiveP2pStatReportStruct.f54410k = jOptLong5;
            finderLiveP2pStatReportStruct.f54411l = jOptLong6;
            finderLiveP2pStatReportStruct.f54412m = jOptLong7;
            finderLiveP2pStatReportStruct.f54413n = finderLiveP2pStatReportStruct.b("isp", strOptString2, true);
            finderLiveP2pStatReportStruct.f54414o = finderLiveP2pStatReportStruct.b("url", strOptString3, true);
            finderLiveP2pStatReportStruct.f54415p = finderLiveP2pStatReportStruct.b("full_url", strOptString4, true);
            finderLiveP2pStatReportStruct.f54416q = j19;
            finderLiveP2pStatReportStruct.f54417r = j27;
            finderLiveP2pStatReportStruct.f54418s = j28;
            finderLiveP2pStatReportStruct.f54419t = j29;
            finderLiveP2pStatReportStruct.f54420u = finderLiveP2pStatReportStruct.b("uuid", strOptString5, true);
            finderLiveP2pStatReportStruct.f54421v = finderLiveP2pStatReportStruct.b("pieceid", strOptString6, true);
            finderLiveP2pStatReportStruct.f54422w = finderLiveP2pStatReportStruct.b("send", str3, true);
            finderLiveP2pStatReportStruct.f54423x = finderLiveP2pStatReportStruct.b("recv", strOptString8, true);
            finderLiveP2pStatReportStruct.f54424y = jOptLong13;
            finderLiveP2pStatReportStruct.f54425z = j26;
            finderLiveP2pStatReportStruct.A = jOptLong14;
            finderLiveP2pStatReportStruct.B = jOptLong15;
            finderLiveP2pStatReportStruct.C = jOptLong16;
            finderLiveP2pStatReportStruct.D = jOptLong17;
            finderLiveP2pStatReportStruct.E = jOptLong18;
            finderLiveP2pStatReportStruct.F = j36;
            finderLiveP2pStatReportStruct.G = j37;
            finderLiveP2pStatReportStruct.H = j38;
            finderLiveP2pStatReportStruct.I = j39;
            finderLiveP2pStatReportStruct.f54400J = j46;
            finderLiveP2pStatReportStruct.K = j47;
            finderLiveP2pStatReportStruct.L = j48;
            finderLiveP2pStatReportStruct.M = j49;
            finderLiveP2pStatReportStruct.N = j56;
            finderLiveP2pStatReportStruct.O = j57;
            finderLiveP2pStatReportStruct.P = j58;
            finderLiveP2pStatReportStruct.Q = j59;
            finderLiveP2pStatReportStruct.R = jOptLong31;
            finderLiveP2pStatReportStruct.S = jOptLong32;
            finderLiveP2pStatReportStruct.T = jOptLong33;
            finderLiveP2pStatReportStruct.U = jOptLong34;
            finderLiveP2pStatReportStruct.V = jOptLong35;
            finderLiveP2pStatReportStruct.W = jOptLong36;
            finderLiveP2pStatReportStruct.X = jOptLong37;
            finderLiveP2pStatReportStruct.Y = jOptLong38;
            finderLiveP2pStatReportStruct.Z = jOptLong39;
            finderLiveP2pStatReportStruct.f54401a0 = jOptLong40;
            finderLiveP2pStatReportStruct.f54402b0 = j17;
            finderLiveP2pStatReportStruct.k();
        } catch (JSONException e17) {
            e = e17;
            m2.n("MicroMsg.MMXp2pWrapper", e, str2, new Object[0]);
            m2.e("MicroMsg.MMXp2pWrapper", "xp2p Wrapper parseJsonAndReport error!", null);
        }
    }

    public final void e() {
        ((t0) t0.f344539d).h(new f(this), "MMXp2pWrapper-THREAD-POOL-TAG");
    }

    public final void f() {
        this.f391991u = false;
        this.f391987q = null;
        this.f391971a = 0;
        this.f391972b = 0;
        this.f391973c = 0;
        this.f391974d = 0;
        this.f391975e = 0;
        this.f391976f = 0;
        this.f391977g = 0;
        this.f391978h = 0;
        this.f391979i = 1;
        this.f391990t = false;
        this.P = 0L;
        this.Q = "";
        this.f391981k = "";
        this.f391982l = "";
        this.f391983m = "";
        this.f391984n = "";
        this.f391985o = "";
        this.f391986p = "";
        this.f391980j = "";
    }

    public final void g(Context context) {
        m2.j("MicroMsg.MMXp2pWrapper", "xp2p Wrapper startP2pService begin " + this.f391992v + ' ' + this.R, null);
        this.S = context;
        if (this.f391992v || this.R) {
            kotlinx.coroutines.l.f(null, new n(this, null), 1, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wh0.p.h():void");
    }

    public final void i(Context context, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, String p2pAppid, String p2pKey, String p2pSecret, int i36, String p2pDomain) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(p2pAppid, "p2pAppid");
        kotlin.jvm.internal.o.g(p2pKey, "p2pKey");
        kotlin.jvm.internal.o.g(p2pSecret, "p2pSecret");
        kotlin.jvm.internal.o.g(p2pDomain, "p2pDomain");
        if (!X) {
            m2.j("MicroMsg.MMXp2pWrapper", "xp2p Wrapper updateP2pSwitches: " + X, null);
            return;
        }
        int i37 = this.f391971a;
        if (i37 != 0 && i37 == 0) {
            this.f391990t = true;
        }
        this.f391971a = i16;
        this.f391972b = i17;
        this.f391973c = i18;
        this.f391974d = i19;
        this.f391975e = i26;
        this.f391976f = i27;
        this.f391977g = i28;
        this.f391978h = i29;
        this.f391981k = p2pAppid;
        this.f391982l = p2pKey;
        this.f391983m = p2pSecret;
        this.f391979i = i36;
        this.f391980j = p2pDomain;
        if (kotlin.jvm.internal.o.b(p2pAppid, "") || kotlin.jvm.internal.o.b(p2pKey, "") || kotlin.jvm.internal.o.b(p2pSecret, "")) {
            m2.j("MicroMsg.MMXp2pWrapper", "xp2p Wrapper update p2p params Error: " + p2pAppid + ", " + p2pKey + ", " + p2pSecret, null);
            return;
        }
        if (this.f391971a > 0) {
            g(context);
        }
        if (this.f391990t || this.f391991u) {
            ((t0) t0.f344539d).h(new o(this), "MMXp2pWrapper-THREAD-POOL-TAG");
            this.f391990t = false;
        }
        m2.j("MicroMsg.MMXp2pWrapper", "xp2p Wrapper update p2p params: " + this.f391971a + ", " + this.f391972b + ", " + this.f391973c + ", " + this.f391974d + ", " + this.f391975e + ", " + this.f391976f + ", " + this.f391977g + ' ' + this.f391978h + ' ' + i36 + ' ' + p2pDomain, null);
    }
}
