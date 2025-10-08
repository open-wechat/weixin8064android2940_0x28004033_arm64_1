package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426328d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f426329e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(ShootComposingPluginLayout shootComposingPluginLayout, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426328d = shootComposingPluginLayout;
        this.f426329e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e5(this.f426328d, this.f426329e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e5 e5Var = (e5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r5)
            com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout r5 = r4.f426328d
            r5.z0()
            hi3.k r0 = hi3.k.f261943a
            hi3.f r1 = new hi3.f
            r2 = 2
            r1.<init>(r2)
            r0.c(r1)
            boolean r0 = r4.f426329e
            r1 = 0
            if (r0 == 0) goto L44
            xq0.b4 r0 = r5.M1
            xq0.b4 r2 = xq0.b4.f426248e
            if (r0 != r2) goto L3f
            mr0.c r0 = mr0.c.f306290a
            android.content.Context r2 = r5.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            android.app.Activity r0 = r0.a(r2)
            if (r0 == 0) goto L3f
            java.lang.String r0 = "MicroMsg.ShootComposingPluginLayout"
            java.lang.String r1 = "exitImportPreview: back to album"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            r0 = 670(0x29e, float:9.39E-43)
            r5.L0(r0)
            goto L56
        L3f:
            r0 = 1
            r5.b1(r1, r0)
            goto L56
        L44:
            android.content.Context r0 = r5.getContext()
            android.content.Context r5 = r5.getContext()
            r2 = 2131776553(0x7f105429, float:1.9184582E38)
            java.lang.String r5 = js4.m.b(r5, r2)
            tw4.u7.i(r0, r5, r1)
        L56:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.e5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
