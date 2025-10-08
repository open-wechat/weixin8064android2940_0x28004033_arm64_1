package com.google.gson.internal.bind;

import com.google.gson.h;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.d0;
import com.google.gson.internal.r;
import com.google.gson.q;
import com.google.gson.s;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes11.dex */
public final class ReflectiveTypeAdapterFactory implements s {

    /* renamed from: d */
    public final r f26356d;

    /* renamed from: e */
    public final h f26357e;

    /* renamed from: f */
    public final Excluder f26358f;

    /* renamed from: g */
    public final JsonAdapterAnnotationTypeAdapterFactory f26359g;

    /* renamed from: h */
    public final xa.b f26360h = xa.b.f421776a;

    public static final class Adapter<T> extends com.google.gson.r {

        /* renamed from: a */
        public final d0 f26361a;

        /* renamed from: b */
        public final Map f26362b;

        public Adapter(d0 d0Var, Map map) {
            this.f26361a = d0Var;
            this.f26362b = map;
        }

        @Override // com.google.gson.r
        public Object b(za.b bVar) throws IllegalAccessException, IOException, IllegalArgumentException {
            if (bVar.I() == za.c.NULL) {
                bVar.C();
                return null;
            }
            Object objA = this.f26361a.a();
            try {
                bVar.b();
                while (bVar.n()) {
                    d dVar = (d) this.f26362b.get(bVar.A());
                    if (dVar == null || !dVar.f26399c) {
                        bVar.P();
                    } else {
                        c cVar = (c) dVar;
                        Object objB = cVar.f26393f.b(bVar);
                        if (objB != null || !cVar.f26396i) {
                            cVar.f26391d.set(objA, objB);
                        }
                    }
                }
                bVar.j();
                return objA;
            } catch (IllegalAccessException e16) {
                throw new AssertionError(e16);
            } catch (IllegalStateException e17) {
                throw new q(e17);
            }
        }

        @Override // com.google.gson.r
        public void c(za.d dVar, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
            if (obj == null) {
                dVar.q();
                return;
            }
            dVar.c();
            try {
                for (d dVar2 : this.f26362b.values()) {
                    c cVar = (c) dVar2;
                    boolean z16 = false;
                    if (cVar.f26398b && cVar.f26391d.get(obj) != obj) {
                        z16 = true;
                    }
                    if (z16) {
                        dVar.k(dVar2.f26397a);
                        c cVar2 = (c) dVar2;
                        Object obj2 = cVar2.f26391d.get(obj);
                        boolean z17 = cVar2.f26392e;
                        com.google.gson.r typeAdapterRuntimeTypeWrapper = cVar2.f26393f;
                        if (!z17) {
                            typeAdapterRuntimeTypeWrapper = new TypeAdapterRuntimeTypeWrapper(cVar2.f26394g, typeAdapterRuntimeTypeWrapper, cVar2.f26395h.f433344b);
                        }
                        typeAdapterRuntimeTypeWrapper.c(dVar, obj2);
                    }
                }
                dVar.j();
            } catch (IllegalAccessException e16) {
                throw new AssertionError(e16);
            }
        }
    }

    public ReflectiveTypeAdapterFactory(r rVar, h hVar, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory) {
        this.f26356d = rVar;
        this.f26357e = hVar;
        this.f26358f = excluder;
        this.f26359g = jsonAdapterAnnotationTypeAdapterFactory;
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException
        */
    @Override // com.google.gson.s
    public com.google.gson.r a(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r35v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException
        */

    /* JADX WARN: Removed duplicated region for block: B:85:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(java.lang.reflect.Field r10, boolean r11) {
        /*
            r9 = this;
            java.lang.Class r0 = r10.getType()
            com.google.gson.internal.Excluder r1 = r9.f26358f
            boolean r2 = r1.b(r0)
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L13
            r1.c(r0, r11)
            r0 = r3
            goto L14
        L13:
            r0 = r4
        L14:
            if (r0 != 0) goto Lac
            int r0 = r10.getModifiers()
            int r2 = r1.f26316e
            r0 = r0 & r2
            if (r0 == 0) goto L21
            goto L85
        L21:
            double r5 = r1.f26315d
            r7 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 == 0) goto L40
            java.lang.Class<va.c> r0 = va.c.class
            java.lang.annotation.Annotation r0 = r10.getAnnotation(r0)
            va.c r0 = (va.c) r0
            java.lang.Class<va.d> r2 = va.d.class
            java.lang.annotation.Annotation r2 = r10.getAnnotation(r2)
            va.d r2 = (va.d) r2
            boolean r0 = r1.d(r0, r2)
            if (r0 != 0) goto L40
            goto L85
        L40:
            boolean r0 = r10.isSynthetic()
            if (r0 == 0) goto L47
            goto L85
        L47:
            boolean r0 = r1.f26317f
            if (r0 != 0) goto L68
            java.lang.Class r0 = r10.getType()
            boolean r2 = r0.isMemberClass()
            if (r2 == 0) goto L64
            int r0 = r0.getModifiers()
            r0 = r0 & 8
            if (r0 == 0) goto L5f
            r0 = r4
            goto L60
        L5f:
            r0 = r3
        L60:
            if (r0 != 0) goto L64
            r0 = r4
            goto L65
        L64:
            r0 = r3
        L65:
            if (r0 == 0) goto L68
            goto L85
        L68:
            java.lang.Class r10 = r10.getType()
            java.lang.Class<java.lang.Enum> r0 = java.lang.Enum.class
            boolean r0 = r0.isAssignableFrom(r10)
            if (r0 != 0) goto L82
            boolean r0 = r10.isAnonymousClass()
            if (r0 != 0) goto L80
            boolean r10 = r10.isLocalClass()
            if (r10 == 0) goto L82
        L80:
            r10 = r4
            goto L83
        L82:
            r10 = r3
        L83:
            if (r10 == 0) goto L87
        L85:
            r10 = r4
            goto La9
        L87:
            if (r11 == 0) goto L8c
            java.util.List r10 = r1.f26318g
            goto L8e
        L8c:
            java.util.List r10 = r1.f26319h
        L8e:
            boolean r11 = r10.isEmpty()
            if (r11 != 0) goto La8
            java.util.Iterator r10 = r10.iterator()
            boolean r11 = r10.hasNext()
            if (r11 != 0) goto L9f
            goto La8
        L9f:
            java.lang.Object r10 = r10.next()
            s.e.a(r10)
            r10 = 0
            throw r10
        La8:
            r10 = r3
        La9:
            if (r10 != 0) goto Lac
            r3 = r4
        Lac:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b(java.lang.reflect.Field, boolean):boolean");
    }
}
