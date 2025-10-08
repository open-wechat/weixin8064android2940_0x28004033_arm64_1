package up2;

import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.FluentAnimCostStruct;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: t, reason: collision with root package name */
    public static boolean f374676t;

    /* renamed from: a, reason: collision with root package name */
    public final long f374677a;

    /* renamed from: b, reason: collision with root package name */
    public final f f374678b;

    /* renamed from: c, reason: collision with root package name */
    public final d f374679c;

    /* renamed from: d, reason: collision with root package name */
    public final int f374680d;

    /* renamed from: e, reason: collision with root package name */
    public final long f374681e;

    /* renamed from: f, reason: collision with root package name */
    public long f374682f;

    /* renamed from: g, reason: collision with root package name */
    public long f374683g;

    /* renamed from: h, reason: collision with root package name */
    public long f374684h;

    /* renamed from: i, reason: collision with root package name */
    public long f374685i;

    /* renamed from: j, reason: collision with root package name */
    public long f374686j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f374687k;

    /* renamed from: l, reason: collision with root package name */
    public float f374688l;

    /* renamed from: m, reason: collision with root package name */
    public int f374689m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f374690n;

    /* renamed from: o, reason: collision with root package name */
    public long f374691o;

    /* renamed from: p, reason: collision with root package name */
    public long f374692p;

    /* renamed from: q, reason: collision with root package name */
    public long f374693q;

    /* renamed from: r, reason: collision with root package name */
    public long f374694r;

    /* renamed from: s, reason: collision with root package name */
    public long f374695s;

    public e(long j16, f type, d animType, int i16, long j17) {
        o.g(type, "type");
        o.g(animType, "animType");
        this.f374677a = j16;
        this.f374678b = type;
        this.f374679c = animType;
        this.f374680d = i16;
        Long lValueOf = Long.valueOf(j17);
        lValueOf = (lValueOf.longValue() > 0L ? 1 : (lValueOf.longValue() == 0L ? 0 : -1)) > 0 ? lValueOf : null;
        this.f374681e = lValueOf != null ? lValueOf.longValue() : SystemClock.elapsedRealtime();
        this.f374687k = !f374676t;
        m2.j("ViewFluentReporter", "init click time, type: " + type + " animType: " + animType + " scene: " + i16 + " feedId: " + j16, null);
    }

    public final void a() throws JSONException {
        m2.j("ViewFluentReporter", "tickClickPageFrameCost: clickPageFrameCost: " + this.f374692p + ' ', null);
        long j16 = this.f374692p;
        long j17 = this.f374681e;
        if (j16 == 0) {
            this.f374692p = SystemClock.elapsedRealtime() - j17;
        }
        m2.j("ViewFluentReporter", "tickClickPageFrameCost - cost: " + (SystemClock.elapsedRealtime() - j17), null);
        f374676t = true;
        FluentAnimCostStruct fluentAnimCostStruct = new FluentAnimCostStruct();
        fluentAnimCostStruct.f55278d = this.f374678b.f374699d;
        fluentAnimCostStruct.f55279e = this.f374679c.f374675d;
        fluentAnimCostStruct.f55280f = this.f374687k ? 1 : 2;
        fluentAnimCostStruct.f55281g = this.f374680d;
        fluentAnimCostStruct.f55282h = (int) (SystemClock.elapsedRealtime() - j17);
        long j18 = this.f374683g;
        fluentAnimCostStruct.f55283i = (int) (j18 - this.f374682f);
        fluentAnimCostStruct.f55284j = (int) (j18 - j17);
        fluentAnimCostStruct.f55285k = (int) (this.f374686j - this.f374685i);
        fluentAnimCostStruct.f55286l = (int) this.f374693q;
        fluentAnimCostStruct.f55287m = (int) this.f374694r;
        fluentAnimCostStruct.f55288n = this.f374690n ? 2 : 1;
        fluentAnimCostStruct.f55289o = (int) this.f374688l;
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("exptId", pInt.value);
        jSONObject.put("groupId", pInt2.value);
        jSONObject.putOpt("clickFirstFrame", Long.valueOf(this.f374691o));
        jSONObject.putOpt("clickPageFrame", Long.valueOf(this.f374692p));
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        fluentAnimCostStruct.f55291q = fluentAnimCostStruct.b("extInfo", i0.r(string, ",", ";", false), true);
        fluentAnimCostStruct.f55290p = this.f374689m;
        fluentAnimCostStruct.f55292r = vi.d.e(a3.f181960a).f381907d;
        fluentAnimCostStruct.k();
        m2.j("ViewFluentReporter", "realReport: " + fluentAnimCostStruct.n(), null);
        g.f374700a = null;
    }

    public final void b() {
        this.f374686j = SystemClock.elapsedRealtime();
        m2.j("ViewFluentReporter", "tickActivityOnCreate cost: " + (this.f374686j - this.f374685i), null);
    }

    public final void c() {
        m2.j("ViewFluentReporter", "tickActivityStart", null);
        this.f374685i = SystemClock.elapsedRealtime();
    }

    public final void d() {
        this.f374682f = SystemClock.elapsedRealtime();
        m2.j("ViewFluentReporter", "tickAnimBefore", null);
    }

    public final void e() {
        this.f374684h = SystemClock.elapsedRealtime();
        m2.j("ViewFluentReporter", "tickAnimEnd cost: " + (this.f374684h - this.f374683g), null);
    }

    public final void f(long j16) {
        this.f374683g = SystemClock.elapsedRealtime();
        m2.j("ViewFluentReporter", "tickAnimStart cost: " + (this.f374683g - this.f374682f) + " duration: " + j16, null);
    }

    public final void g(long j16) {
        m2.j("ViewFluentReporter", "tickClickFirstFrameCost: clickFirstFrameCost: " + this.f374691o + " cost: " + j16, null);
        long j17 = this.f374691o;
        long j18 = this.f374681e;
        if (j17 == 0) {
            Long lValueOf = Long.valueOf(j16);
            if (!(lValueOf.longValue() > 0)) {
                lValueOf = null;
            }
            this.f374691o = lValueOf != null ? lValueOf.longValue() : SystemClock.elapsedRealtime() - j18;
        }
        m2.j("ViewFluentReporter", "tickFirstFrameEnd - cost: " + (SystemClock.elapsedRealtime() - j18), null);
    }

    public final void h(boolean z16, float f16, int i16) throws JSONException {
        this.f374690n = z16;
        this.f374688l = f16;
        this.f374689m = i16;
        if (this.f374679c == d.f374671i) {
            return;
        }
        a();
    }

    public final void i(long j16) {
        this.f374693q = SystemClock.elapsedRealtime() - j16;
        m2.j("ViewFluentReporter", "tickFirstFrameChangeEnd cost: " + this.f374693q, null);
    }

    public final void j() throws JSONException {
        m2.j("ViewFluentReporter", "tickImageComplete showCost: " + (SystemClock.elapsedRealtime() - this.f374695s), null);
        a();
    }
}
