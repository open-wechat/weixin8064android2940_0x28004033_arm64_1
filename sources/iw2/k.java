package iw2;

import java.util.List;
import oh5.f0;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f274805d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(di5.p pVar) {
        super(2);
        this.f274805d = pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List result = (List) obj2;
        kotlin.jvm.internal.o.g(result, "result");
        this.f274805d.invoke(Boolean.valueOf(zBooleanValue), result.get(0));
        return f0.f319900a;
    }
}
