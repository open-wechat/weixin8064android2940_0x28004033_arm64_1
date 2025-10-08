package fj5;

import gj5.o1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jj5.v;
import jk5.u;
import jk5.w;
import ti5.e2;

/* loaded from: classes14.dex */
public final class n implements r {

    /* renamed from: a, reason: collision with root package name */
    public final l f229906a;

    /* renamed from: b, reason: collision with root package name */
    public final ti5.m f229907b;

    /* renamed from: c, reason: collision with root package name */
    public final int f229908c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f229909d;

    /* renamed from: e, reason: collision with root package name */
    public final w f229910e;

    public n(l c16, ti5.m containingDeclaration, jj5.w typeParameterOwner, int i16) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.o.g(typeParameterOwner, "typeParameterOwner");
        this.f229906a = c16;
        this.f229907b = containingDeclaration;
        this.f229908c = i16;
        List typeParameters = typeParameterOwner.getTypeParameters();
        kotlin.jvm.internal.o.g(typeParameters, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i17));
            i17++;
        }
        this.f229909d = linkedHashMap;
        this.f229910e = ((u) this.f229906a.f229900a.f229866a).d(new m(this));
    }

    @Override // fj5.r
    public e2 a(v javaTypeParameter) {
        kotlin.jvm.internal.o.g(javaTypeParameter, "javaTypeParameter");
        o1 o1Var = (o1) ((jk5.q) this.f229910e).invoke(javaTypeParameter);
        return o1Var != null ? o1Var : this.f229906a.f229901b.a(javaTypeParameter);
    }
}
