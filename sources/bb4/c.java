package bb4;

import di5.p;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class c extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f14080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p pVar) {
        super(3);
        this.f14080d = pVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        o.g((ArrayList) obj3, "<anonymous parameter 2>");
        this.f14080d.invoke(Boolean.valueOf(zBooleanValue), Integer.valueOf(iIntValue));
        return f0.f319900a;
    }
}
