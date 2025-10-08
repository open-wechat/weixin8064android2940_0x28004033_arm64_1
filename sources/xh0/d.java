package xh0;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f423609d;

    public d(di5.l lVar) {
        this.f423609d = lVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        this.f423609d.invoke(new Integer(((Number) obj).intValue()));
        return oh5.f0.f319900a;
    }
}
