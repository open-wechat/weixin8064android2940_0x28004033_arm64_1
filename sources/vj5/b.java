package vj5;

import ti5.e2;

/* loaded from: classes14.dex */
public final class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public static final b f383563a = new b();

    @Override // vj5.e
    public String a(ti5.j classifier, s renderer) {
        kotlin.jvm.internal.o.g(classifier, "classifier");
        kotlin.jvm.internal.o.g(renderer, "renderer");
        if (classifier instanceof e2) {
            sj5.g name = ((e2) classifier).getName();
            kotlin.jvm.internal.o.f(name, "getName(...)");
            return renderer.u(name, false);
        }
        sj5.e eVarG = wj5.i.g(classifier);
        kotlin.jvm.internal.o.f(eVarG, "getFqName(...)");
        return renderer.t(eVarG);
    }
}
