package ti5;

import java.util.List;
import kk5.d3;

/* loaded from: classes14.dex */
public final class e implements e2 {

    /* renamed from: d, reason: collision with root package name */
    public final e2 f364862d;

    /* renamed from: e, reason: collision with root package name */
    public final m f364863e;

    /* renamed from: f, reason: collision with root package name */
    public final int f364864f;

    public e(e2 originalDescriptor, m declarationDescriptor, int i16) {
        kotlin.jvm.internal.o.g(originalDescriptor, "originalDescriptor");
        kotlin.jvm.internal.o.g(declarationDescriptor, "declarationDescriptor");
        this.f364862d = originalDescriptor;
        this.f364863e = declarationDescriptor;
        this.f364864f = i16;
    }

    @Override // ti5.m
    public Object D(o oVar, Object obj) {
        return this.f364862d.D(oVar, obj);
    }

    @Override // ti5.e2
    public jk5.c0 Z() {
        return this.f364862d.Z();
    }

    @Override // ti5.m
    public m e() {
        return this.f364863e;
    }

    @Override // ti5.e2, ti5.j
    public kk5.c2 g() {
        return this.f364862d.g();
    }

    @Override // ui5.a
    public ui5.k getAnnotations() {
        return this.f364862d.getAnnotations();
    }

    @Override // ti5.e2
    public int getIndex() {
        return this.f364864f + this.f364862d.getIndex();
    }

    @Override // ti5.x0
    public sj5.g getName() {
        return this.f364862d.getName();
    }

    @Override // ti5.p
    public x1 getSource() {
        return this.f364862d.getSource();
    }

    @Override // ti5.e2
    public List getUpperBounds() {
        return this.f364862d.getUpperBounds();
    }

    @Override // ti5.j
    public kk5.z0 k() {
        return this.f364862d.k();
    }

    @Override // ti5.e2
    public boolean p() {
        return this.f364862d.p();
    }

    @Override // ti5.e2
    public d3 r() {
        return this.f364862d.r();
    }

    public String toString() {
        return this.f364862d + "[inner-copy]";
    }

    @Override // ti5.e2
    public boolean z() {
        return true;
    }

    @Override // ti5.m
    public e2 a() {
        e2 e2VarA = this.f364862d.a();
        kotlin.jvm.internal.o.f(e2VarA, "getOriginal(...)");
        return e2VarA;
    }
}
