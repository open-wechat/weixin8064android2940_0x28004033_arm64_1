package ba2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f13802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f13803e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, Context context) {
        super(0);
        this.f13802d = nVar;
        this.f13803e = context;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f13802d;
        tb2.e eVarM = nVar.f13811h.m();
        l lVar = new l(nVar);
        return new v(eVarM, nVar.f13811h, this.f13803e, lVar);
    }
}
