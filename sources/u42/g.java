package u42;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import androidx.lifecycle.l1;
import c75.r;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import ph5.z;

/* loaded from: classes2.dex */
public final class g implements d05.f {

    /* renamed from: d */
    public final HashSet f369885d = new HashSet();

    /* renamed from: e */
    public final f f369886e;

    /* renamed from: f */
    public final l1 f369887f;

    /* renamed from: g */
    public x0 f369888g;

    /* renamed from: h */
    public BaseFinderFeed f369889h;

    /* renamed from: i */
    public s0 f369890i;

    /* renamed from: m */
    public r f369891m;

    static {
        new e(null);
    }

    public g() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        f fVar = new f(hashCode());
        this.f369886e = fVar;
        l1 l1Var = new l1();
        this.f369887f = l1Var;
        m2.j("Finder.FinderFeedControllerStore", "init " + hashCode() + " check map " + fVar, null);
        Field declaredField = l1.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(l1Var);
        declaredField.set(l1Var, fVar);
        m2.j("Finder.FinderFeedControllerStore", "init check map srcMap1:" + obj.hashCode() + " srcMap2:" + declaredField.get(l1Var).hashCode() + " storeMap:" + fVar.hashCode(), null);
    }

    public final c a(Class bu5) {
        o.g(bu5, "bu");
        String strC = c(bu5);
        if (this.f369886e.containsKey(strC)) {
            return (c) new j1(getViewModel(), new d(this)).b(strC, bu5);
        }
        m2.e("Finder.FinderFeedControllerStore", "get controller but not exist, key:" + strC, null);
        return null;
    }

    public final Object b(Class bu5) {
        Object next;
        o.g(bu5, "bu");
        Collection collectionValues = this.f369886e.values();
        o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Class<?>[] interfaces = ((c1) next).getClass().getInterfaces();
            o.f(interfaces, "getInterfaces(...)");
            if (z.E(interfaces, bu5)) {
                break;
            }
        }
        if (next == null) {
            return null;
        }
        return next;
    }

    public final String c(Class bu5) {
        o.g(bu5, "bu");
        String canonicalName = bu5.getCanonicalName();
        if (canonicalName == null || canonicalName.length() == 0) {
            ah0.z.a(np2.b.f313277b, "FinderFeedController_getKey_invalid", false, null, null, false, false, null, 124, null);
        }
        return "FinderFeedControllerStore:" + canonicalName;
    }

    @Override // androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public l1 getViewModel() {
        return this.f369887f;
    }
}
