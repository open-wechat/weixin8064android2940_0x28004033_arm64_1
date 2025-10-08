package dv;

import android.content.Context;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f216209d;

    /* renamed from: e, reason: collision with root package name */
    public Object f216210e;

    /* renamed from: f, reason: collision with root package name */
    public Object f216211f;

    /* renamed from: g, reason: collision with root package name */
    public int f216212g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f216213h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f216214i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f216215m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ f0 f216216n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f216217o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ di5.l f216218p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, int i16, ArrayList arrayList, f0 f0Var, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f216213h = context;
        this.f216214i = i16;
        this.f216215m = arrayList;
        this.f216216n = f0Var;
        this.f216217o = z16;
        this.f216218p = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f216213h, this.f216214i, this.f216215m, this.f216216n, this.f216217o, this.f216218p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f216212g
            android.content.Context r2 = r13.f216213h
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L33
            if (r1 == r5) goto L2f
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lae
        L17:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1f:
            java.lang.Object r1 = r13.f216211f
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r2 = r13.f216210e
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r5 = r13.f216209d
            e80.g1 r5 = (e80.g1) r5
            kotlin.ResultKt.throwOnFailure(r14)
            goto L61
        L2f:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L56
        L33:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Class<y10.j0> r14 = y10.j0.class
            bv4.m r14 = bv4.n0.c(r14)
            y10.j0 r14 = (y10.j0) r14
            r8 = r2
            androidx.activity.ComponentActivity r8 = (androidx.activity.ComponentActivity) r8
            int r9 = r13.f216214i
            java.util.ArrayList r10 = r13.f216215m
            kotlin.jvm.internal.f0 r1 = r13.f216216n
            int r11 = r1.f292775d
            r13.f216212g = r5
            r7 = r14
            at2.i r7 = (at2.i) r7
            r12 = r13
            java.lang.Object r14 = r7.ga(r8, r9, r10, r11, r12)
            if (r14 != r0) goto L56
            return r0
        L56:
            e80.g1 r14 = (e80.g1) r14
            java.util.List r1 = r14.f219661d
            if (r1 == 0) goto L8e
            java.util.Iterator r1 = r1.iterator()
            r5 = r14
        L61:
            r14 = r13
        L62:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L8c
            java.lang.Object r7 = r1.next()
            e80.f1 r7 = (e80.f1) r7
            boolean r7 = r7.a()
            if (r7 == 0) goto L62
            kotlinx.coroutines.o0 r7 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r7 = kotlinx.coroutines.internal.b0.f293133a
            dv.h r8 = new dv.h
            r8.<init>(r2, r6)
            r14.f216209d = r5
            r14.f216210e = r2
            r14.f216211f = r1
            r14.f216212g = r4
            java.lang.Object r7 = kotlinx.coroutines.l.g(r7, r8, r14)
            if (r7 != r0) goto L62
            return r0
        L8c:
            r9 = r5
            goto L90
        L8e:
            r9 = r14
            r14 = r13
        L90:
            kotlinx.coroutines.o0 r1 = kotlinx.coroutines.p1.f293216c
            dv.i r2 = new dv.i
            boolean r8 = r14.f216217o
            di5.l r10 = r14.f216218p
            android.content.Context r11 = r14.f216213h
            r12 = 0
            r7 = r2
            r7.<init>(r8, r9, r10, r11, r12)
            r14.f216209d = r6
            r14.f216210e = r6
            r14.f216211f = r6
            r14.f216212g = r3
            java.lang.Object r14 = kotlinx.coroutines.l.g(r1, r2, r14)
            if (r14 != r0) goto Lae
            return r0
        Lae:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: dv.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
