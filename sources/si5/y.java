package si5;

import kotlin.jvm.internal.h0;
import lj5.a1;
import lj5.v0;

/* loaded from: classes14.dex */
public final class y extends tk5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f356739a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f356740b;

    public y(String str, h0 h0Var) {
        this.f356739a = str;
        this.f356740b = h0Var;
    }

    @Override // tk5.e
    public Object a() {
        r rVar = (r) this.f356740b.f292782d;
        return rVar == null ? r.f356729g : rVar;
    }

    @Override // tk5.e
    public boolean b(Object obj) {
        ti5.g javaClassDescriptor = (ti5.g) obj;
        kotlin.jvm.internal.o.g(javaClassDescriptor, "javaClassDescriptor");
        String strA = v0.a(a1.f298408a, javaClassDescriptor, this.f356739a);
        boolean zContains = e0.f356695c.contains(strA);
        h0 h0Var = this.f356740b;
        if (zContains) {
            h0Var.f292782d = r.f356726d;
        } else if (e0.f356697e.contains(strA)) {
            h0Var.f292782d = r.f356727e;
        } else if (e0.f356696d.contains(strA)) {
            h0Var.f292782d = r.f356728f;
        } else if (e0.f356694b.contains(strA)) {
            h0Var.f292782d = r.f356730h;
        }
        return h0Var.f292782d == null;
    }
}
