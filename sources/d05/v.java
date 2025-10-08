package d05;

import androidx.lifecycle.f1;
import androidx.lifecycle.j1;
import androidx.lifecycle.l1;
import androidx.lifecycle.m1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes2.dex */
public final class v extends j1 {

    /* renamed from: c */
    public final m1 f207374c;

    /* renamed from: d */
    public final Object f207375d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(m1 owner, f1 factory) throws IllegalAccessException, IllegalArgumentException {
        super(owner.getViewModel(), factory);
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(factory, "factory");
        this.f207374c = owner;
        Object obj = z.f207387d.get(owner.getViewModel());
        kotlin.jvm.internal.o.d(obj);
        this.f207375d = obj;
    }

    public final c c(Class apiClass) {
        kotlin.jvm.internal.o.g(apiClass, "apiClass");
        z zVar = z.f207384a;
        Object obj = z.f207385b.get(apiClass.getName());
        if (obj != null) {
            Object objA = a((Class) obj);
            kotlin.jvm.internal.o.e(objA, "null cannot be cast to non-null type T of com.tencent.mm.ui.component.UICProviderImpl.ViewModelProviderProxy.api");
            return (c) objA;
        }
        throw new RuntimeException(apiClass + " never import any instance.");
    }

    public final c d(Class apiClass) {
        kotlin.jvm.internal.o.g(apiClass, "apiClass");
        z zVar = z.f207384a;
        Object obj = z.f207385b.get(apiClass.getName());
        if (obj == null) {
            return null;
        }
        Object objE = e((Class) obj);
        if (objE instanceof c) {
            return (c) objE;
        }
        return null;
    }

    public final b0 e(Class uicClass) {
        kotlin.jvm.internal.o.g(uicClass, "uicClass");
        Object obj = this.f207375d;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, T of com.tencent.mm.ui.component.UICProviderImpl.ViewModelProviderProxy.getOrNull>");
        Object objA = ((Map) obj).get("androidx.lifecycle.ViewModelProvider.DefaultKey:" + uicClass.getCanonicalName());
        if (objA == null) {
            l1 viewModel = this.f207374c.getViewModel();
            v0 v0Var = viewModel instanceof v0 ? (v0) viewModel : null;
            if (v0Var != null) {
                oh5.g gVar = v0Var.f207380f;
                if (((HashSet) ((oh5.n) gVar).getValue()).contains(uicClass)) {
                    String str = "getOrNull: new instance uicClass=" + uicClass + ", lazyInitSize=" + ((HashSet) ((oh5.n) gVar).getValue()).size();
                    Object[] objArr = new Object[0];
                    if (t.f207369a != null) {
                        Object[] obj2 = Arrays.copyOf(objArr, 0);
                        kotlin.jvm.internal.o.g(obj2, "obj");
                        m2.j("UICProvider", str, obj2);
                    }
                    objA = a(uicClass);
                }
            }
        }
        return (b0) objA;
    }
}
