package hr4;

import android.content.Context;

/* loaded from: classes11.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public long f264593a;

    /* renamed from: b, reason: collision with root package name */
    public String f264594b;

    /* renamed from: c, reason: collision with root package name */
    public final x f264595c;

    /* renamed from: d, reason: collision with root package name */
    public final k f264596d;

    public j(k kVar, x xVar) {
        this.f264595c = xVar;
        this.f264596d = kVar;
    }

    public static j b(Context context) {
        v vVar = new v(context, "recovery_crash_count");
        vVar.a();
        k kVar = new k(vVar);
        j jVar = new j(kVar, new v(context, "recovery_crash"));
        kVar.f264602a = Math.max(vVar.getInt("crash_count", 0), 0);
        jVar.a();
        return jVar;
    }

    public static j c(Context context) {
        v vVar = new v(context, "recovery_crash_count_isolated");
        vVar.a();
        k kVar = new k(vVar);
        j jVar = new j(kVar, new v(context, "recovery_crash_isolated"));
        kVar.f264602a = Math.max(vVar.getInt("crash_count", 0), 0);
        jVar.a();
        return jVar;
    }

    public void a() {
        x xVar = this.f264595c;
        xVar.a();
        if (this.f264594b != null) {
            return;
        }
        this.f264594b = xVar.getString("crash_version", null);
        this.f264593a = Math.max(xVar.getLong("crash_time", 0L), 0L);
    }

    public j d() {
        o0.a(5, "MicroMsg.recovery.crash", "reset crash record!");
        this.f264596d.f264602a = 0;
        this.f264593a = 0L;
        this.f264594b = null;
        return this;
    }

    public void e() {
        k kVar = this.f264596d;
        kVar.f264603b.putInt("crash_count", kVar.f264602a).c();
        this.f264595c.putString("crash_version", this.f264594b).putLong("crash_time", this.f264593a).c();
    }

    public j(long j16, String str, k kVar, x xVar) {
        this.f264593a = j16;
        this.f264594b = str;
        this.f264595c = xVar;
        this.f264596d = kVar;
    }
}
