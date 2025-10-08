package androidx.compose.ui.platform;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f6335d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f6336e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f6337f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j1.a4 f6338g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f6339h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 f6340i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f6341m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(kotlin.jvm.internal.h0 h0Var, j1.a4 a4Var, androidx.lifecycle.y yVar, WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2, View view, Continuation continuation) {
        super(2, continuation);
        this.f6337f = h0Var;
        this.f6338g = a4Var;
        this.f6339h = yVar;
        this.f6340i = windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2;
        this.f6341m = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m5 m5Var = new m5(this.f6337f, this.f6338g, this.f6339h, this.f6340i, this.f6341m, continuation);
        m5Var.f6336e = obj;
        return m5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            r14 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r14.f6335d
            oh5.f0 r2 = oh5.f0.f319900a
            androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 r3 = r14.f6340i
            androidx.lifecycle.y r4 = r14.f6339h
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L24
            if (r1 != r5) goto L1c
            java.lang.Object r0 = r14.f6336e
            kotlinx.coroutines.q2 r0 = (kotlinx.coroutines.q2) r0
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Throwable -> L19
            goto L98
        L19:
            r15 = move-exception
            goto Lac
        L1c:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L24:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.Object r15 = r14.f6336e
            r7 = r15
            kotlinx.coroutines.x0 r7 = (kotlinx.coroutines.x0) r7
            kotlin.jvm.internal.h0 r15 = r14.f6337f     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r15 = r15.f292782d     // Catch: java.lang.Throwable -> Laa
            androidx.compose.ui.platform.o3 r15 = (androidx.compose.ui.platform.o3) r15     // Catch: java.lang.Throwable -> Laa
            if (r15 == 0) goto L6a
            android.view.View r1 = r14.f6341m     // Catch: java.lang.Throwable -> Laa
            android.content.Context r1 = r1.getContext()     // Catch: java.lang.Throwable -> Laa
            android.content.Context r1 = r1.getApplicationContext()     // Catch: java.lang.Throwable -> Laa
            java.lang.String r8 = "context.applicationContext"
            kotlin.jvm.internal.o.f(r1, r8)     // Catch: java.lang.Throwable -> Laa
            kotlinx.coroutines.flow.e3 r1 = androidx.compose.ui.platform.p5.a(r1)     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r8 = r1.getValue()     // Catch: java.lang.Throwable -> Laa
            java.lang.Number r8 = (java.lang.Number) r8     // Catch: java.lang.Throwable -> Laa
            float r8 = r8.floatValue()     // Catch: java.lang.Throwable -> Laa
            j1.u2 r9 = r15.f6363d     // Catch: java.lang.Throwable -> Laa
            java.lang.Float r8 = java.lang.Float.valueOf(r8)     // Catch: java.lang.Throwable -> Laa
            j1.p4 r9 = (j1.p4) r9     // Catch: java.lang.Throwable -> Laa
            r9.setValue(r8)     // Catch: java.lang.Throwable -> Laa
            r8 = 0
            r9 = 0
            androidx.compose.ui.platform.l5 r10 = new androidx.compose.ui.platform.l5     // Catch: java.lang.Throwable -> Laa
            r10.<init>(r1, r15, r6)     // Catch: java.lang.Throwable -> Laa
            r11 = 3
            r12 = 0
            kotlinx.coroutines.q2 r15 = kotlinx.coroutines.l.d(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Laa
            goto L6b
        L6a:
            r15 = r6
        L6b:
            j1.a4 r1 = r14.f6338g     // Catch: java.lang.Throwable -> La5
            r14.f6336e = r15     // Catch: java.lang.Throwable -> La5
            r14.f6335d = r5     // Catch: java.lang.Throwable -> La5
            r1.getClass()     // Catch: java.lang.Throwable -> La5
            j1.y3 r7 = new j1.y3     // Catch: java.lang.Throwable -> La5
            r7.<init>(r1, r6)     // Catch: java.lang.Throwable -> La5
            th5.l r8 = r14.getContext()     // Catch: java.lang.Throwable -> La5
            j1.q2 r8 = j1.r2.a(r8)     // Catch: java.lang.Throwable -> La5
            j1.w3 r9 = new j1.w3     // Catch: java.lang.Throwable -> La5
            r9.<init>(r1, r7, r8, r6)     // Catch: java.lang.Throwable -> La5
            j1.h r1 = r1.f275534a     // Catch: java.lang.Throwable -> La5
            java.lang.Object r1 = kotlinx.coroutines.l.g(r1, r9, r14)     // Catch: java.lang.Throwable -> La5
            if (r1 != r0) goto L8f
            goto L90
        L8f:
            r1 = r2
        L90:
            if (r1 != r0) goto L93
            goto L94
        L93:
            r1 = r2
        L94:
            if (r1 != r0) goto L97
            return r0
        L97:
            r0 = r15
        L98:
            if (r0 == 0) goto L9d
            kotlinx.coroutines.o2.a(r0, r6, r5, r6)
        L9d:
            androidx.lifecycle.o r15 = r4.getLifecycle()
            r15.c(r3)
            return r2
        La5:
            r0 = move-exception
            r13 = r0
            r0 = r15
            r15 = r13
            goto Lac
        Laa:
            r15 = move-exception
            r0 = r6
        Lac:
            if (r0 == 0) goto Lb1
            kotlinx.coroutines.o2.a(r0, r6, r5, r6)
        Lb1:
            androidx.lifecycle.o r0 = r4.getLifecycle()
            r0.c(r3)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.m5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
