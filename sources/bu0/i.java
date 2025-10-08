package bu0;

import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f17859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f17860e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f17861f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f17862g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f17863h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f17864i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f17865m;

    public i(d3 d3Var, i8 i8Var, int i16, int i17, long j16, int i18, int i19) {
        this.f17859d = d3Var;
        this.f17860e = i8Var;
        this.f17861f = i16;
        this.f17862g = i17;
        this.f17863h = j16;
        this.f17864i = i18;
        this.f17865m = i19;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = j.f17871a;
        long j16 = this.f17863h;
        int i16 = this.f17864i;
        int i17 = this.f17865m;
        int i18 = (this.f17862g - this.f17861f) - 1;
        f fVar = new f();
        i8 i8Var = this.f17860e;
        jVar.d(i8Var, fVar);
        jVar.c(i8Var, fVar);
        if (fVar.f17818a <= 0) {
            return;
        }
        String.valueOf(j16);
        g gVarE = j.e(jVar, i8Var, 0, 2, null);
        d3 d3Var = this.f17859d;
        d3Var.h1();
        i8Var.getCreateTime();
        String strH1 = d3Var.h1();
        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
        jVar.a(1, strH1, i8Var, fVar, gVarE, j16, i16, null, i17, Integer.valueOf(i18));
    }
}
