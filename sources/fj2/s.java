package fj2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class s implements s64.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f229772a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f229773b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ dj2.m f229774c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f229775d;

    public s(g0 g0Var, String str, dj2.m mVar, String str2) {
        this.f229772a = g0Var;
        this.f229773b = str;
        this.f229774c = mVar;
        this.f229775d = str2;
    }

    @Override // s64.x
    public void a(int i16, dm.g gVar) {
        g0 g0Var = this.f229772a;
        String str = g0Var.f229743h;
        StringBuilder sb6 = new StringBuilder("cancel ");
        sb6.append(this.f229773b);
        sb6.append(" preload task on Stop ");
        dj2.m it = this.f229774c;
        sb6.append(it);
        sb6.append(' ');
        String str2 = this.f229775d;
        sb6.append(str2);
        sb6.append(' ');
        sb6.append(i16);
        m2.j(str, sb6.toString(), null);
        f0 f0Var = g0Var.f229744i;
        kotlin.jvm.internal.o.f(it, "$it");
        f0Var.c(str2, it, g0Var.f229739d.size(), g0Var.f229740e.size());
    }
}
