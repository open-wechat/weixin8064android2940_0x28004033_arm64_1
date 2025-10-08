package k62;

import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f286601d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Object obj) {
        super(1);
        this.f286601d = obj;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(!o.b(obj, this.f286601d));
    }
}
