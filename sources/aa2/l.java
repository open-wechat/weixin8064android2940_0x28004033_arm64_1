package aa2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f2031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f2032e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, n nVar) {
        super(0);
        this.f2031d = context;
        this.f2032e = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new p(this.f2031d, new k(this.f2032e));
    }
}
