package vi2;

import android.content.Intent;

/* loaded from: classes2.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f382437d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(p2 p2Var) {
        super(1);
        this.f382437d = p2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Intent it = (Intent) obj;
        kotlin.jvm.internal.o.g(it, "it");
        p2 p2Var = this.f382437d;
        d05.e.launchUI$default(p2Var, null, null, new w1(p2Var, it, null), 3, null);
        return oh5.f0.f319900a;
    }
}
