package a6;

import android.content.Context;

/* loaded from: classes11.dex */
public class j {

    /* renamed from: e, reason: collision with root package name */
    public static j f1351e;

    /* renamed from: a, reason: collision with root package name */
    public final a f1352a;

    /* renamed from: b, reason: collision with root package name */
    public final b f1353b;

    /* renamed from: c, reason: collision with root package name */
    public final h f1354c;

    /* renamed from: d, reason: collision with root package name */
    public final i f1355d;

    public j(Context context, f6.a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f1352a = new a(applicationContext, aVar);
        this.f1353b = new b(applicationContext, aVar);
        this.f1354c = new h(applicationContext, aVar);
        this.f1355d = new i(applicationContext, aVar);
    }

    public static synchronized j a(Context context, f6.a aVar) {
        if (f1351e == null) {
            f1351e = new j(context, aVar);
        }
        return f1351e;
    }
}
