package f74;

import gf5.tc0;
import wq4.y54;

/* loaded from: classes9.dex */
public final class y5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b6 f227119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tc0 f227120e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y54 f227121f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f227122g;

    public y5(b6 b6Var, tc0 tc0Var, y54 y54Var, String str) {
        this.f227119d = b6Var;
        this.f227120e = tc0Var;
        this.f227121f = y54Var;
        this.f227122g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f227119d.aa(this.f227120e.f244632d, this.f227121f, this.f227122g, null);
    }
}
