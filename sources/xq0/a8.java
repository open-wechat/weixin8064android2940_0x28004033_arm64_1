package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f426234d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426235e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(String str, ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426234d = str;
        this.f426235e = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a8(this.f426234d, this.f426235e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a8 a8Var = (a8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "onTemplateStartDownload templateId:"
            r8.<init>(r0)
            java.lang.String r0 = r7.f426234d
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            r1 = 0
            java.lang.String r2 = "MicroMsg.ShootComposingPluginLayout"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r1)
            com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout r8 = r7.f426235e
            xq0.ma r1 = com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout.g0(r8)
            r1.getClass()
            java.lang.String r2 = "templateId"
            kotlin.jvm.internal.o.g(r0, r2)
            java.util.ArrayList r3 = r1.f426562i
            boolean r4 = r3 instanceof java.util.Collection
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L3a
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L3a
            goto L54
        L3a:
            java.util.Iterator r3 = r3.iterator()
        L3e:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L54
            java.lang.Object r4 = r3.next()
            hi3.o r4 = (hi3.o) r4
            java.lang.String r4 = r4.f261957b
            boolean r4 = kotlin.jvm.internal.o.b(r4, r0)
            if (r4 == 0) goto L3e
            r3 = r6
            goto L55
        L54:
            r3 = r5
        L55:
            if (r3 != 0) goto L61
            int r3 = r0.length()
            if (r3 != 0) goto L5e
            goto L5f
        L5e:
            r6 = r5
        L5f:
            if (r6 == 0) goto L66
        L61:
            xq0.x9 r1 = r1.f426561h
            r1.J(r0)
        L66:
            ir0.n r8 = r8.D1
            if (r8 == 0) goto Ldb
            kotlin.jvm.internal.o.g(r0, r2)
            ir0.c r8 = r8.a()
            if (r8 == 0) goto Ldb
            ir0.f0 r8 = r8.f272076g
            if (r8 == 0) goto Ldb
            java.util.Map r8 = r8.f272111h
            java.util.LinkedHashMap r8 = (java.util.LinkedHashMap) r8
            java.util.Collection r8 = r8.values()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L85:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto Ldb
            java.lang.Object r1 = r8.next()
            ir0.e0 r1 = (ir0.e0) r1
            ir0.d0 r1 = r1.f272100a
            r1.getClass()
            ir0.t r1 = r1.f272093i
            r1.getClass()
            ir0.u r2 = r1.f272154h
            if (r2 == 0) goto La4
            java.lang.String r2 = r2.f272157a
            r1.w(r2)
        La4:
            ir0.u r2 = new ir0.u
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r2.<init>(r0, r3)
            r1.f272154h = r2
            java.util.List r2 = r1.f272153g
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
            r3 = r5
        Lb8:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto Ld0
            java.lang.Object r4 = r2.next()
            hi3.o r4 = (hi3.o) r4
            java.lang.String r4 = r4.f261957b
            boolean r4 = kotlin.jvm.internal.o.b(r4, r0)
            if (r4 == 0) goto Lcd
            goto Ld1
        Lcd:
            int r3 = r3 + 1
            goto Lb8
        Ld0:
            r3 = -1
        Ld1:
            if (r3 < 0) goto L85
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            r1.notifyItemChanged(r3, r2)
            goto L85
        Ldb:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.a8.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
