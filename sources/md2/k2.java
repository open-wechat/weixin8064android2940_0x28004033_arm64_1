package md2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k2 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f304089d;

    public k2(di5.l lVar) {
        this.f304089d = lVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        oh5.l lVar = (oh5.l) obj;
        if (((Boolean) lVar.f319907d).booleanValue()) {
            this.f304089d.invoke(lVar.f319908e);
        }
        return oh5.f0.f319900a;
    }
}
