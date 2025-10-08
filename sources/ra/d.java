package ra;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.DependencyCycleException;
import com.google.firebase.components.MissingDependencyException;
import com.google.firebase.inject.Provider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class d implements ComponentContainer {

    /* renamed from: a, reason: collision with root package name */
    public final List f343664a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f343665b = new HashMap();

    public d(Iterable iterable, Component... componentArr) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((ComponentRegistrar) it.next()).getComponents());
        }
        Collections.addAll(arrayList, componentArr);
        HashMap map = new HashMap(arrayList.size());
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Component component = (Component) it5.next();
            e eVar = new e(component);
            for (Class cls : component.f26272a) {
                if (map.put(cls, eVar) != null) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                }
            }
        }
        for (e eVar2 : map.values()) {
            for (Dependency dependency : eVar2.f343666a.f26273b) {
                dependency.getClass();
                e eVar3 = (e) map.get(dependency.f26280a);
                if (eVar3 != null) {
                    ((HashSet) eVar2.f343667b).add(eVar3);
                    ((HashSet) eVar3.f343668c).add(eVar2);
                }
            }
        }
        HashSet hashSet = new HashSet(map.values());
        HashSet hashSet2 = new HashSet();
        Iterator it6 = hashSet.iterator();
        while (it6.hasNext()) {
            e eVar4 = (e) it6.next();
            if (((HashSet) eVar4.f343668c).isEmpty()) {
                hashSet2.add(eVar4);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        while (!hashSet2.isEmpty()) {
            e eVar5 = (e) hashSet2.iterator().next();
            hashSet2.remove(eVar5);
            arrayList2.add(eVar5.f343666a);
            Iterator it7 = ((HashSet) eVar5.f343667b).iterator();
            while (it7.hasNext()) {
                e eVar6 = (e) it7.next();
                ((HashSet) eVar6.f343668c).remove(eVar5);
                if (((HashSet) eVar6.f343668c).isEmpty()) {
                    hashSet2.add(eVar6);
                }
            }
        }
        if (arrayList2.size() != arrayList.size()) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it8 = hashSet.iterator();
            while (it8.hasNext()) {
                e eVar7 = (e) it8.next();
                if (!((HashSet) eVar7.f343668c).isEmpty() && !((HashSet) eVar7.f343667b).isEmpty()) {
                    arrayList3.add(eVar7.f343666a);
                }
            }
            throw new DependencyCycleException(arrayList3);
        }
        Collections.reverse(arrayList2);
        List<Component> listUnmodifiableList = Collections.unmodifiableList(arrayList2);
        this.f343664a = listUnmodifiableList;
        for (Component component2 : listUnmodifiableList) {
            f fVar = new f(component2.f26275d, new h(component2.f26273b, this));
            Iterator it9 = component2.f26272a.iterator();
            while (it9.hasNext()) {
                ((HashMap) this.f343665b).put((Class) it9.next(), fVar);
            }
        }
        for (Component component3 : this.f343664a) {
            for (Dependency dependency2 : component3.f26273b) {
                dependency2.getClass();
                HashMap map2 = (HashMap) this.f343665b;
                Class cls2 = dependency2.f26280a;
                if (!map2.containsKey(cls2)) {
                    throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", component3, cls2));
                }
            }
        }
    }

    @Override // com.google.firebase.components.ComponentContainer
    public final Object get(Class cls) {
        return a.get(this, cls);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public final Provider getProvider(Class cls) {
        if (cls != null) {
            return (Provider) ((HashMap) this.f343665b).get(cls);
        }
        throw new NullPointerException("Null interface requested.");
    }
}
