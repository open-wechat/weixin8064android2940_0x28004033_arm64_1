package sd2;

import android.os.SystemClock;
import ei0.v0;
import oh5.f0;
import qb2.nc;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb2.e f354896d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(tb2.e eVar) {
        super(0);
        this.f354896d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        v0 v0Var = nc.f334685c;
        ni0.s sVar = v0Var instanceof ni0.s ? (ni0.s) v0Var : null;
        if (sVar != null) {
            sVar.d1(((zd2.v0) this.f354896d.a(zd2.v0.class)).A4, SystemClock.elapsedRealtime(), false, null);
        }
        return f0.f319900a;
    }
}
