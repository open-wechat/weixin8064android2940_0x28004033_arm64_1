package wk5;

import java.util.Iterator;
import java.util.regex.Matcher;

/* loaded from: classes8.dex */
public final class p extends ph5.b implements l {

    /* renamed from: d */
    public final /* synthetic */ q f393303d;

    public p(q qVar) {
        this.f393303d = qVar;
    }

    @Override // ph5.b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof k) {
            return super.contains((k) obj);
        }
        return false;
    }

    @Override // ph5.b
    public int d() {
        return this.f393303d.f393304a.groupCount() + 1;
    }

    public k e(int i16) {
        q qVar = this.f393303d;
        Matcher matcher = qVar.f393304a;
        ji5.k kVarL = ji5.p.l(matcher.start(i16), matcher.end(i16));
        if (kVarL.h().intValue() < 0) {
            return null;
        }
        String strGroup = qVar.f393304a.group(i16);
        kotlin.jvm.internal.o.f(strGroup, "group(...)");
        return new k(strGroup, kVarL);
    }

    @Override // ph5.b, java.util.Collection
    public boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new vk5.i0((vk5.j0) vk5.d0.n(ph5.n0.H(ph5.c0.g(this)), new o(this)));
    }
}
