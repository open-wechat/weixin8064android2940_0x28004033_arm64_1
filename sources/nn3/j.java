package nn3;

import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class j extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f312866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f312867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f312868f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(h0 h0Var, c0 c0Var, c0 c0Var2) {
        super(3);
        this.f312866d = h0Var;
        this.f312867e = c0Var;
        this.f312868f = c0Var2;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        if (str == null) {
            str = "";
        }
        this.f312866d.f292782d = str;
        this.f312867e.f292771d = zBooleanValue;
        this.f312868f.f292771d = zBooleanValue2;
        return f0.f319900a;
    }
}
