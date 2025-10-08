package s51;

import com.tencent.mm.plugin.appbrand.y;

/* loaded from: classes6.dex */
public final class g implements da1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f351914a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean[] f351915b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f351916c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f351917d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f351918e;

    public g(b bVar, boolean[] zArr, y yVar, int i16, String str) {
        this.f351914a = bVar;
        this.f351915b = zArr;
        this.f351916c = yVar;
        this.f351917d = i16;
        this.f351918e = str;
    }

    @Override // da1.c
    public final void b(da1.f fVar) {
        int i16 = fVar == null ? -1 : f.f351913a[fVar.ordinal()];
        String str = this.f351918e;
        int i17 = this.f351917d;
        y yVar = this.f351916c;
        b bVar = this.f351914a;
        if (i16 == 1) {
            bVar.execute(new c(yVar, i17, str));
            return;
        }
        if (i16 == 2 || i16 == 3) {
            this.f351915b[0] = true;
            bVar.execute(new d(yVar, i17, str));
        } else {
            if (i16 != 4) {
                return;
            }
            bVar.execute(new e(yVar, i17, str));
        }
    }
}
