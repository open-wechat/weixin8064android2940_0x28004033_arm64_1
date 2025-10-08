package vj5;

import java.util.ArrayList;
import ph5.j1;
import ti5.e2;

/* loaded from: classes14.dex */
public final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public static final c f383582a = new c();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, ti5.j] */
    /* JADX WARN: Type inference failed for: r2v1, types: [ti5.m, ti5.x0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [ti5.m] */
    @Override // vj5.e
    public String a(ti5.j classifier, s renderer) {
        kotlin.jvm.internal.o.g(classifier, "classifier");
        kotlin.jvm.internal.o.g(renderer, "renderer");
        if (classifier instanceof e2) {
            sj5.g name = ((e2) classifier).getName();
            kotlin.jvm.internal.o.f(name, "getName(...)");
            return renderer.u(name, false);
        }
        ArrayList arrayList = new ArrayList();
        do {
            arrayList.add(classifier.getName());
            classifier = classifier.e();
        } while (classifier instanceof ti5.g);
        return p0.b(new j1(arrayList));
    }
}
