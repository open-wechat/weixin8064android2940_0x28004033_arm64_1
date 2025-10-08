package ba2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f13746d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f13747e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, n nVar) {
        super(0);
        this.f13746d = context;
        this.f13747e = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f13747e;
        n92.c cVar = nVar.f13811h;
        Context context = this.f13746d;
        return new y92.x(context, cVar, new c(nVar, context));
    }
}
