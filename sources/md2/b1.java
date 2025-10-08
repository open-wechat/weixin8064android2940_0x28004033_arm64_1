package md2;

import android.content.Context;
import pp2.l9;
import qb2.dd;
import qb2.nc;

/* loaded from: classes.dex */
public final class b1 implements l9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tb2.e f303959a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f303960b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.a f303961c;

    public b1(tb2.e eVar, Context context, di5.a aVar) {
        this.f303959a = eVar;
        this.f303960b = context;
        this.f303961c = aVar;
    }

    @Override // pp2.l9
    public boolean a(long j16, long j17, String str, Object obj, int i16) {
        if (!kotlin.jvm.internal.o.b(str, "notifyHideIdentitySwitch")) {
            return false;
        }
        nc ncVar = nc.f334681a;
        tb2.e eVar = this.f303959a;
        dd ddVarK = ncVar.k(eVar);
        if (ddVarK == null) {
            return false;
        }
        dd.g(ddVarK, np2.c.e(this.f303960b), 2, null, false, 0L, null, new a1(eVar, this.f303961c), 56, null);
        return false;
    }
}
