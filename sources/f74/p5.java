package f74;

import gf5.tc0;
import wq4.y54;

/* loaded from: classes9.dex */
public final class p5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b6 f226902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tc0 f226903e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y54 f226904f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f226905g;

    public p5(b6 b6Var, tc0 tc0Var, y54 y54Var, String str) {
        this.f226902d = b6Var;
        this.f226903e = tc0Var;
        this.f226904f = y54Var;
        this.f226905g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f226902d.aa(this.f226903e.f244632d, this.f226904f, this.f226905g, null);
    }
}
