package bu0;

import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f17841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f17842e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f17843f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f17844g;

    public h(i8 i8Var, long j16, int i16, int i17, int i18) {
        this.f17841d = i8Var;
        this.f17842e = j16;
        this.f17843f = i16;
        this.f17844g = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = j.f17871a;
        long j16 = this.f17842e;
        int i16 = this.f17843f;
        int i17 = this.f17844g;
        i8 i8Var = this.f17841d;
        if (z.l(i8Var.V0())) {
            f fVar = new f();
            jVar.c(i8Var, fVar);
            jVar.d(i8Var, fVar);
            if (fVar.f17818a <= 0) {
                return;
            }
            String.valueOf(j16);
            g gVarE = j.e(jVar, i8Var, 0, 2, null);
            String strV0 = i8Var.V0();
            if (strV0 == null) {
                strV0 = "";
            }
            jVar.a(2, strV0, i8Var, fVar, gVarE, j16, i16, null, i17, (512 & 512) != 0 ? 0 : null);
        }
    }
}
