package kk5;

import java.util.Comparator;

/* loaded from: classes8.dex */
public final class k0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f291174d;

    public k0(di5.l lVar) {
        this.f291174d = lVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        o0 o0Var = (o0) obj;
        kotlin.jvm.internal.o.d(o0Var);
        di5.l lVar = this.f291174d;
        String string = lVar.invoke(o0Var).toString();
        o0 o0Var2 = (o0) obj2;
        kotlin.jvm.internal.o.d(o0Var2);
        return rh5.a.b(string, lVar.invoke(o0Var2).toString());
    }
}
