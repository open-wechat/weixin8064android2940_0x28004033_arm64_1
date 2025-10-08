package o2;

import java.util.LinkedHashMap;

/* loaded from: classes12.dex */
public final class i2 {

    /* renamed from: a */
    public final l2 f315988a;

    /* renamed from: b */
    public p0 f315989b;

    /* renamed from: c */
    public final di5.p f315990c;

    /* renamed from: d */
    public final di5.p f315991d;

    /* renamed from: e */
    public final di5.p f315992e;

    public i2(l2 slotReusePolicy) {
        kotlin.jvm.internal.o.g(slotReusePolicy, "slotReusePolicy");
        this.f315988a = slotReusePolicy;
        this.f315990c = new h2(this);
        this.f315991d = new f2(this);
        this.f315992e = new g2(this);
    }

    public final p0 a() {
        p0 p0Var = this.f315989b;
        if (p0Var != null) {
            return p0Var;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout".toString());
    }

    public final e2 b(Object obj, di5.p content) {
        kotlin.jvm.internal.o.g(content, "content");
        p0 p0VarA = a();
        p0VarA.b();
        if (!p0VarA.f316033f.containsKey(obj)) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) p0VarA.f316035h;
            Object objD = linkedHashMap.get(obj);
            if (objD == null) {
                objD = p0VarA.d(obj);
                q2.w wVar = p0VarA.f316028a;
                if (objD != null) {
                    int iIndexOf = ((k1.f) wVar.l()).indexOf(objD);
                    int i16 = ((k1.f) wVar.l()).f285534d.f285542f;
                    wVar.f332492q = true;
                    wVar.B(iIndexOf, i16, 1);
                    wVar.f332492q = false;
                    p0VarA.f316038k++;
                } else {
                    int i17 = ((k1.f) wVar.l()).f285534d.f285542f;
                    q2.w wVar2 = new q2.w(true);
                    wVar.f332492q = true;
                    wVar.t(i17, wVar2);
                    wVar.f332492q = false;
                    p0VarA.f316038k++;
                    objD = wVar2;
                }
                linkedHashMap.put(obj, objD);
            }
            p0VarA.c((q2.w) objD, obj, content);
        }
        return new n0(p0VarA, obj);
    }
}
