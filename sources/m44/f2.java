package m44;

import android.content.Context;

/* loaded from: classes7.dex */
public class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f302495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f302496e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f302497f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f302498g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f302499h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f302500i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t1 f302501m;

    public f2(t1 t1Var, Context context, String str, String str2, String str3, long j16, int i16) {
        this.f302501m = t1Var;
        this.f302495d = context;
        this.f302496e = str;
        this.f302497f = str2;
        this.f302498g = str3;
        this.f302499h = j16;
        this.f302500i = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f302501m.ga(this.f302495d, this.f302496e, this.f302497f, this.f302498g, this.f302499h, this.f302500i);
    }
}
