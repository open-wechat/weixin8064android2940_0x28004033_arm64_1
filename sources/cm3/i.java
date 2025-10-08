package cm3;

import android.app.NotificationManager;
import android.os.Build;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import kotlin.jvm.internal.o;
import rg0.j1;
import v55.c1;
import v55.y;
import yq4.e1;
import yq4.n0;

/* loaded from: classes9.dex */
public class i {
    public static final h D = new h(null);
    public String A;
    public String B;
    public boolean C;

    /* renamed from: a, reason: collision with root package name */
    public r64.a f25276a;

    /* renamed from: b, reason: collision with root package name */
    public long f25277b;

    /* renamed from: c, reason: collision with root package name */
    public long f25278c;

    /* renamed from: d, reason: collision with root package name */
    public FinderObject f25279d;

    /* renamed from: e, reason: collision with root package name */
    public String f25280e;

    /* renamed from: f, reason: collision with root package name */
    public n0 f25281f;

    /* renamed from: g, reason: collision with root package name */
    public long f25282g;

    /* renamed from: h, reason: collision with root package name */
    public String f25283h;

    /* renamed from: i, reason: collision with root package name */
    public String f25284i;

    /* renamed from: j, reason: collision with root package name */
    public String f25285j;

    /* renamed from: k, reason: collision with root package name */
    public String f25286k;

    /* renamed from: l, reason: collision with root package name */
    public String f25287l;

    /* renamed from: m, reason: collision with root package name */
    public g f25288m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f25289n;

    /* renamed from: o, reason: collision with root package name */
    public long f25290o;

    /* renamed from: p, reason: collision with root package name */
    public String f25291p;

    /* renamed from: q, reason: collision with root package name */
    public int f25292q;

    /* renamed from: r, reason: collision with root package name */
    public e1 f25293r;

    /* renamed from: s, reason: collision with root package name */
    public long f25294s;

    /* renamed from: t, reason: collision with root package name */
    public String f25295t;

    /* renamed from: u, reason: collision with root package name */
    public String f25296u;

    /* renamed from: v, reason: collision with root package name */
    public String f25297v;

    /* renamed from: w, reason: collision with root package name */
    public int f25298w;

    /* renamed from: x, reason: collision with root package name */
    public int f25299x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f25300y;

    /* renamed from: z, reason: collision with root package name */
    public String f25301z;

    public i() {
        this.f25283h = "";
        this.f25284i = "";
        this.f25285j = "";
        this.f25286k = "";
        this.f25287l = "";
        this.f25288m = g.f25271f;
        this.f25291p = "";
        this.f25295t = "";
        this.f25296u = "";
        this.f25297v = "";
        this.f25301z = "";
        this.A = "";
        this.B = "";
    }

    public final boolean a() {
        Object systemService = a3.f181960a.getSystemService("notification");
        o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        try {
            return notificationManager.getNotificationChannel(this.f25287l) != null;
        } catch (Exception e16) {
            m2.e("MicroMsg.TPMediaInfoDesc", "checkIfChannelValid fail:" + e16.getLocalizedMessage(), null);
            return false;
        }
    }

    public final String b(Object obj) {
        String string;
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        String strP = x8.p(string);
        o.f(strP, "escapeStringForXml(...)");
        return strP;
    }

    public final long c() {
        if (k()) {
            return 1L;
        }
        return j() ? 2L : 3L;
    }

    public final String d() {
        String strQ0 = x8.q0(this.f25290o);
        o.f(strQ0, "getUnsignedLongString(...)");
        return strQ0;
    }

    public final String e() {
        long j16 = this.f25290o;
        if (j16 != 0) {
            String strQ0 = x8.q0(j16);
            o.f(strQ0, "getUnsignedLongString(...)");
            return strQ0;
        }
        int i16 = this.f25292q;
        if (i16 != 0) {
            return String.valueOf(i16);
        }
        String str = this.f25280e;
        return str == null ? "" : str;
    }

    public final String f() {
        return this.f25283h;
    }

    public final String g() {
        r64.a aVar = this.f25276a;
        String str = aVar != null ? aVar.f342883s : null;
        return str == null ? "" : str;
    }

    public final String h() {
        r64.a aVar = this.f25276a;
        String str = aVar != null ? aVar.f342884t : null;
        return str == null ? "" : str;
    }

    public final lm3.a i() {
        lm3.a aVar = new lm3.a();
        r64.a aVar2 = this.f25276a;
        aVar.f298767b = aVar2 != null ? aVar2.f342883s : null;
        e1 e1Var = this.f25293r;
        aVar.f298766a = e1Var != null ? e1Var.f438717d : null;
        return aVar;
    }

    public final boolean j() {
        if (this.f25290o != 0) {
            return this.f25291p.length() > 0;
        }
        return false;
    }

    public final boolean k() {
        return this.f25292q != 0;
    }

    public final void l(String str) {
        o.g(str, "<set-?>");
        this.f25283h = str;
    }

    public final void m(boolean z16) {
        String strD;
        this.C = z16;
        r64.a aVar = this.f25276a;
        if (aVar == null) {
            return;
        }
        if (z16) {
            c1 c1Var = c1.f378898a;
            y yVar = y.RepairerConfig_VOIP_RingBackAudio_Int;
            boolean z17 = false;
            if (c1Var.i(yVar, 0) != 0 && c1Var.i(yVar, 0) == 1) {
                z17 = true;
            }
            if (z17) {
                strD = "A2";
            } else {
                strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("FinderRingBackAudioFlag");
                if (strD == null) {
                    strD = "A0";
                }
            }
        } else {
            strD = "";
        }
        aVar.f342882r = strD;
    }

    public final String n() {
        lf0.g gVar = new lf0.g();
        r64.a aVar = this.f25276a;
        gVar.h("mInfo", aVar != null ? D.b(aVar) : "{}");
        gVar.p("mStartTime", this.f25277b);
        gVar.p("mEndTime", this.f25278c);
        gVar.h("mHashCode", this.f25280e);
        gVar.p("mDuration", this.f25282g);
        gVar.h("mShortSongName", this.f25284i);
        gVar.h("mSongName", this.f25283h);
        gVar.h("mSingerName", this.f25285j);
        gVar.h("cover", this.f25286k);
        gVar.h(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, this.f25287l);
        gVar.o("ringtoneSource", this.f25288m.ordinal());
        gVar.p("finderObjectId", this.f25290o);
        gVar.h("finderNonceId", this.f25291p);
        gVar.o("musicSid", this.f25292q);
        gVar.r("unAvailable", this.f25289n);
        gVar.h("finderAuthorHeadUrl", this.f25295t);
        gVar.h("finderAuthIconUrl", this.f25296u);
        gVar.h("finderAuthProfession", this.f25297v);
        gVar.o("finderAuthProfessionType", this.f25298w);
        gVar.o("authProfessionType", this.f25299x);
        e1 e1Var = this.f25293r;
        gVar.h("mVibrateInfo", e1Var != null ? e1Var.f438717d : null);
        gVar.p("createTime", this.f25294s);
        gVar.h("singerFinderUserName", this.A);
        gVar.h("singerBaikeURL", this.B);
        gVar.h("finderUserName", this.f25301z);
        gVar.r("hasBgm", this.f25300y);
        String string = gVar.toString();
        o.f(string, "toString(...)");
        return string;
    }

    public i(r64.a info, long j16, long j17) {
        o.g(info, "info");
        this.f25283h = "";
        this.f25284i = "";
        this.f25285j = "";
        this.f25286k = "";
        this.f25287l = "";
        this.f25288m = g.f25271f;
        this.f25291p = "";
        this.f25295t = "";
        this.f25296u = "";
        this.f25297v = "";
        this.f25301z = "";
        this.A = "";
        this.B = "";
        this.f25276a = info;
        this.f25277b = j16;
        this.f25278c = j17;
    }
}
