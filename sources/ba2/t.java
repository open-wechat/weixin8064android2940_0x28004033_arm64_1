package ba2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f13857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f13858e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context, v vVar) {
        super(0);
        this.f13857d = context;
        this.f13858e = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        v vVar = this.f13858e;
        return new y92.x(this.f13857d, vVar.f13864i, new s(vVar));
    }
}
