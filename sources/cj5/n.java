package cj5;

import java.util.Collection;
import java.util.Map;

/* loaded from: classes14.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f24316a = new n();

    public final boolean a(ti5.d callableMemberDescriptor) {
        kotlin.jvm.internal.o.g(callableMemberDescriptor, "callableMemberDescriptor");
        Map map = k.f24305a;
        if (!k.f24308d.contains(callableMemberDescriptor.getName())) {
            return false;
        }
        if (!ph5.n0.M(k.f24307c, ak5.f.c(callableMemberDescriptor)) || !callableMemberDescriptor.V().isEmpty()) {
            if (!qi5.o.A(callableMemberDescriptor)) {
                return false;
            }
            Collection collectionI = callableMemberDescriptor.i();
            kotlin.jvm.internal.o.f(collectionI, "getOverriddenDescriptors(...)");
            Collection<ti5.d> collection = collectionI;
            if (collection.isEmpty()) {
                return false;
            }
            for (ti5.d dVar : collection) {
                n nVar = f24316a;
                kotlin.jvm.internal.o.d(dVar);
                if (nVar.a(dVar)) {
                }
            }
            return false;
        }
        return true;
    }
}
