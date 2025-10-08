package tb2;

import androidx.lifecycle.l1;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public abstract class g implements d05.f {

    /* renamed from: d, reason: collision with root package name */
    public final f f363008d;

    /* renamed from: e, reason: collision with root package name */
    public final l1 f363009e;

    public g(String nameTag) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        o.g(nameTag, "nameTag");
        f fVar = new f(hashCode(), nameTag);
        this.f363008d = fVar;
        l1 l1Var = new l1();
        this.f363009e = l1Var;
        m2.j("LiveContext", "init " + hashCode() + " check map " + fVar, null);
        Field declaredField = l1.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(l1Var);
        declaredField.set(l1Var, fVar);
        m2.j("LiveContext", "init check map srcMap1:" + obj.hashCode() + " srcMap2:" + declaredField.get(l1Var).hashCode() + " storeMap:" + fVar.hashCode(), null);
    }

    @Override // androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public l1 getViewModel() {
        return this.f363009e;
    }
}
