package xk5;

import java.util.concurrent.TimeUnit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final d f424573e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f424574f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f424575g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f424576h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f424577i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ d[] f424578m;

    /* renamed from: d, reason: collision with root package name */
    public final TimeUnit f424579d;

    static {
        d dVar = new d("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
        f424573e = dVar;
        d dVar2 = new d("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
        d dVar3 = new d("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
        f424574f = dVar3;
        d dVar4 = new d("SECONDS", 3, TimeUnit.SECONDS);
        f424575g = dVar4;
        d dVar5 = new d("MINUTES", 4, TimeUnit.MINUTES);
        f424576h = dVar5;
        d dVar6 = new d("HOURS", 5, TimeUnit.HOURS);
        f424577i = dVar6;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, new d("DAYS", 6, TimeUnit.DAYS)};
        f424578m = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16, TimeUnit timeUnit) {
        this.f424579d = timeUnit;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f424578m.clone();
    }
}
