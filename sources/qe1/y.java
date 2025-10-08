package qe1;

import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public final String f336065a;

    /* renamed from: b, reason: collision with root package name */
    public final t8 f336066b;

    /* renamed from: c, reason: collision with root package name */
    public final w f336067c;

    /* renamed from: d, reason: collision with root package name */
    public x f336068d;

    /* renamed from: e, reason: collision with root package name */
    public int f336069e = -1;

    /* renamed from: f, reason: collision with root package name */
    public volatile z f336070f;

    public y(String str, w wVar, t8 t8Var) {
        this.f336065a = str;
        this.f336066b = t8Var;
        this.f336067c = wVar;
    }

    public String a() {
        String str = this.f336065a;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return str;
    }

    public abstract void b();

    public y(String str, w wVar) {
        this.f336065a = str;
        this.f336067c = wVar;
    }
}
