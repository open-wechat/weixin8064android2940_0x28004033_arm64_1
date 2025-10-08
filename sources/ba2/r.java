package ba2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f13851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f13852e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context, v vVar) {
        super(0);
        this.f13851d = context;
        this.f13852e = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        v vVar = this.f13852e;
        return new w0(this.f13851d, vVar.f13865m, new q(vVar));
    }
}
