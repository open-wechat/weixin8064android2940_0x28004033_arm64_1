package bd0;

import kotlin.Result;

/* loaded from: classes9.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f14450d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(di5.l lVar) {
        super(1);
        this.f14450d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        if (Result.m317isFailureimpl(value)) {
            value = null;
        }
        this.f14450d.invoke(value);
        return oh5.f0.f319900a;
    }
}
