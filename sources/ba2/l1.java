package ba2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f13800d;

    /* renamed from: e */
    public final /* synthetic */ q1 f13801e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(Context context, q1 q1Var) {
        super(0);
        this.f13800d = context;
        this.f13801e = q1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new m0(this.f13800d, new k1(this.f13801e));
    }
}
