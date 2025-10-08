package v55;

import java.util.function.UnaryOperator;

/* loaded from: classes8.dex */
public final /* synthetic */ class k$$b implements UnaryOperator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f378929a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f378930b;

    public /* synthetic */ k$$b(k kVar, Object obj) {
        this.f378929a = kVar;
        this.f378930b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        this.f378929a.f378926a.set(true);
        return this.f378930b;
    }
}
