package bd0;

import kotlin.Result;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f14448d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(di5.l lVar) {
        super(1);
        this.f14448d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        if (Result.m317isFailureimpl(value)) {
            value = null;
        }
        Boolean bool = (Boolean) value;
        this.f14448d.invoke(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
        return oh5.f0.f319900a;
    }
}
