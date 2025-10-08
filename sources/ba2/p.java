package ba2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f13832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f13833e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, v vVar) {
        super(0);
        this.f13832d = context;
        this.f13833e = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new m0(this.f13832d, new o(this.f13833e));
    }
}
