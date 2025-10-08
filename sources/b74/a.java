package b74;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class a implements Cloneable {
    public int A;
    public JSONObject E;
    public long F;
    public int G;
    public long H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public int f12939J;
    public int L;
    public int M;
    public int N;

    /* renamed from: e, reason: collision with root package name */
    public int f12941e;

    /* renamed from: f, reason: collision with root package name */
    public long f12942f;

    /* renamed from: g, reason: collision with root package name */
    public int f12943g;

    /* renamed from: h, reason: collision with root package name */
    public int f12944h;

    /* renamed from: i, reason: collision with root package name */
    public long f12945i;

    /* renamed from: m, reason: collision with root package name */
    public long f12946m;

    /* renamed from: n, reason: collision with root package name */
    public long f12947n;

    /* renamed from: o, reason: collision with root package name */
    public int f12948o;

    /* renamed from: t, reason: collision with root package name */
    public int f12953t;

    /* renamed from: v, reason: collision with root package name */
    public long f12955v;

    /* renamed from: w, reason: collision with root package name */
    public int f12956w;

    /* renamed from: x, reason: collision with root package name */
    public int f12957x;

    /* renamed from: y, reason: collision with root package name */
    public int f12958y;

    /* renamed from: z, reason: collision with root package name */
    public int f12959z;

    /* renamed from: d, reason: collision with root package name */
    public String f12940d = "";

    /* renamed from: p, reason: collision with root package name */
    public int f12949p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f12950q = -1;

    /* renamed from: r, reason: collision with root package name */
    public int f12951r = -1;

    /* renamed from: s, reason: collision with root package name */
    public int f12952s = -1;

    /* renamed from: u, reason: collision with root package name */
    public int f12954u = -1;
    public CopyOnWriteArrayList B = new CopyOnWriteArrayList();
    public CopyOnWriteArrayList C = new CopyOnWriteArrayList();
    public String D = "";
    public float K = 1.0f;

    public final a a() throws CloneNotSupportedException {
        Object objClone = super.clone();
        kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type com.tencent.mm.plugin.thumbplayer.report.ExtraPlayInfo");
        a aVar = (a) objClone;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        aVar.C = copyOnWriteArrayList;
        copyOnWriteArrayList.addAll(this.C);
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        aVar.B = copyOnWriteArrayList2;
        copyOnWriteArrayList2.addAll(this.B);
        JSONObject jSONObject = this.E;
        if (jSONObject != null) {
            aVar.E = new JSONObject(jSONObject.toString());
        }
        return aVar;
    }

    public final JSONObject b() {
        return this.E;
    }

    public final float c() {
        long j16 = this.f12942f;
        if (j16 == 0) {
            return -1.0f;
        }
        return (this.f12941e * 1000.0f) / j16;
    }

    public Object clone() {
        return super.clone();
    }

    public final long d() {
        return this.H;
    }

    public final long e() {
        return this.I;
    }

    public final String f() {
        return this.D;
    }

    public final void g() {
        if (this.f12946m == 0 || this.f12942f > 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f12946m;
        if (jElapsedRealtime >= 0) {
            this.f12942f += jElapsedRealtime;
        }
        if (jElapsedRealtime > this.f12945i) {
            this.f12945i = jElapsedRealtime;
        }
        this.f12946m = 0L;
        m2.j("OnStopPlayData", "onBlur focusTimeMs:" + jElapsedRealtime + " focusMaxTimeMs:" + this.f12945i + " blurFPS:" + c() + ' ' + this.f12940d, null);
    }

    public final void h() {
        if (this.f12946m != 0) {
            return;
        }
        this.f12946m = SystemClock.elapsedRealtime();
        this.f12944h++;
        m2.j("OnStopPlayData", "onFocus focusTotalCount:" + this.f12944h + ' ' + this.f12940d, null);
    }

    public final void i(long j16, long j17) {
        if (j16 - this.f12947n > 1000) {
            this.B.add(Integer.valueOf((int) (j16 / 1000)));
            int i16 = this.f12941e - this.f12948o;
            this.C.add(Integer.valueOf(i16));
            int i17 = this.f12952s;
            if (i16 < i17 || i17 == -1) {
                this.f12952s = i16;
            }
            int i18 = this.f12951r;
            if (i16 > i18 || i18 == -1) {
                this.f12951r = i16;
            }
            if (this.f12949p == -1) {
                this.f12949p = i16;
            }
            this.f12950q = i16;
            if (i16 < this.f12954u) {
                this.f12953t++;
            }
            this.f12948o = this.f12941e;
            this.f12947n = j16;
        }
    }

    public final void j(JSONObject jsonObject) throws JSONException {
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        jsonObject.put("stup", this.f12941e);
        jsonObject.put("psta", this.f12943g);
        jsonObject.put("fttm", this.f12942f);
        jsonObject.put("fttc", this.f12944h);
        jsonObject.put("fmtm", this.f12945i);
        jsonObject.put("ffps", Float.valueOf(c()));
        jsonObject.put("maxfps", this.f12951r);
        jsonObject.put("minfps", this.f12952s);
        jsonObject.put("fsfps", this.f12949p);
        jsonObject.put("lsfps", this.f12950q);
        jsonObject.put("lvfps", this.f12953t);
        jsonObject.put("mopts", this.f12959z);
        jsonObject.put("mclts", this.A);
        jsonObject.put("hpsz", this.F);
        jsonObject.put("fpsg", 0);
        jsonObject.put("hdcd", this.G);
        jsonObject.put("hpsz2", this.f12955v);
        jsonObject.put("nsdcnt", this.f12956w);
        jsonObject.put("lmbcnt", this.f12957x);
        jsonObject.put("pcnt", this.f12958y);
        jsonObject.put("fileDelete", this.f12939J);
        jsonObject.put("playSpeed", Float.valueOf(this.K));
        jsonObject.put("bufCnt", this.L);
        jsonObject.put("appendBuf", this.M);
        jsonObject.put("isMutePlay", this.N);
        Iterator it = this.B.iterator();
        String str = "";
        String str2 = "";
        while (it.hasNext()) {
            str2 = str2 + ((Integer) it.next()) + ';';
        }
        jsonObject.put("pgsl", str2);
        Iterator it5 = this.C.iterator();
        while (it5.hasNext()) {
            str = str + ((Integer) it5.next()) + ';';
        }
        jsonObject.put("fpsl", str);
        m2.j("OnStopPlayData", toString(), null);
    }

    public final void k() {
        this.f12941e = 0;
        this.f12942f = 0L;
        this.f12943g = 0;
        this.f12944h = 0;
        this.f12945i = 0L;
        this.f12946m = 0L;
        this.f12947n = -1L;
        this.f12948o = 0;
        this.f12951r = -1;
        this.f12952s = -1;
        this.f12949p = -1;
        this.f12950q = -1;
        this.f12953t = 0;
        this.f12954u = 0;
        this.f12959z = 0;
        this.A = 0;
        this.D = "";
        this.F = 0L;
        this.G = 0;
        this.H = 0L;
        this.I = 0L;
        this.f12939J = 0;
        this.B.clear();
        this.C.clear();
    }

    public String toString() {
        return "OnStopPlayData hitPreloadSize:" + this.F + " TextureUpdateCount:" + this.f12941e + " PlayerState:" + this.f12943g + "  FocusTotalTimeMs:" + this.f12942f + " FocusTotalCount:" + this.f12944h + " FocusMaxTimeMs:" + this.f12945i + " FocusFps:" + c() + " lessVideoFpsCount:" + this.f12953t + " videoFps:" + this.f12954u + " focusMinFps:" + this.f12952s + " focusMaxFps:" + this.f12951r + " firstSecondFps:" + this.f12949p + " lastSecondFps:" + this.f12950q + " progressList:" + this.B + " fpsList:" + this.C + " mediaId:" + this.f12940d + " isMute:" + this.N;
    }
}
