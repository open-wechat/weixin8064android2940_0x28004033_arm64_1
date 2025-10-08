package sz4;

import androidx.lifecycle.j1;
import bv4.n0;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a */
    public static final /* synthetic */ e f360017a = new e();

    public final n a(Class fscClz) {
        o.g(fscClz, "fscClz");
        l25.a aVar = (l25.a) ((f) n0.c(f.class));
        aVar.getClass();
        Object obj = aVar.f295386m.get(fscClz);
        o.d(obj);
        Class cls = (Class) obj;
        if (!ug0.g.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException(l25.a.class.getName().concat(" must extends FeatureServiceComponent"));
        }
        Object objA = new j1(aVar.getViewModel(), new ug0.e(aVar)).a(cls);
        o.f(objA, "get(...)");
        return (n) ((ug0.g) objA);
    }
}
