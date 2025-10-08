package l72;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends vh5.l implements p {

    /* renamed from: d */
    public final /* synthetic */ k f296359d;

    /* renamed from: e */
    public final /* synthetic */ h0 f296360e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar, h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f296359d = kVar;
        this.f296360e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f296359d, this.f296360e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0034  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.Class<ka2.w> r4 = ka2.w.class
            l72.k r0 = r3.f296359d
            com.tencent.mm.plugin.finder.live.plugin.i r4 = r0.E3(r4)
            ka2.w r4 = (ka2.w) r4
            r0 = 0
            if (r4 == 0) goto L34
            kotlin.jvm.internal.h0 r1 = r3.f296360e
            java.lang.Object r1 = r1.f292782d
            xd2.p r1 = (xd2.p) r1
            if (r1 == 0) goto L1e
            java.lang.String r1 = r1.f422719a
            if (r1 != 0) goto L20
        L1e:
            java.lang.String r1 = ""
        L20:
            cb2.m r4 = r4.y1(r1)
            if (r4 == 0) goto L34
            android.view.ViewGroup r4 = r4.getGiftRootView()
            if (r4 == 0) goto L34
            r1 = 2131305701(0x7f0924e5, float:1.822958E38)
            android.view.View r1 = r4.findViewById(r1)
            goto L36
        L34:
            r4 = r0
            r1 = r4
        L36:
            if (r1 == 0) goto L55
            if (r4 == 0) goto L55
            l72.e r0 = new l72.e
            int r2 = r1.getLeft()
            int r1 = r1.getWidth()
            int r1 = r1 / 2
            int r2 = r2 + r1
            int r1 = r4.getTop()
            int r4 = r4.getHeight()
            int r4 = r4 / 2
            int r1 = r1 + r4
            r0.<init>(r2, r1)
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l72.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
