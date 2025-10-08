package md2;

import android.content.Context;
import kotlin.coroutines.Continuation;
import wq4.iz3;

/* loaded from: classes.dex */
public final class u3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f304233d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f304234e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f304235f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ iz3 f304236g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f304237h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f304238i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ tb2.e f304239m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(boolean z16, iz3 iz3Var, Context context, kotlin.jvm.internal.h0 h0Var, tb2.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f304235f = z16;
        this.f304236g = iz3Var;
        this.f304237h = context;
        this.f304238i = h0Var;
        this.f304239m = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u3 u3Var = new u3(this.f304235f, this.f304236g, this.f304237h, this.f304238i, this.f304239m, continuation);
        u3Var.f304234e = obj;
        return u3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f304233d
            wq4.iz3 r2 = r8.f304236g
            r3 = 0
            r4 = 2131763166(0x7f101fde, float:1.915743E38)
            android.content.Context r5 = r8.f304237h
            r6 = 1
            if (r1 == 0) goto L1d
            if (r1 != r6) goto L15
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: ch0.j -> L6f
            goto L42
        L15:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1d:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.f304234e
            kotlinx.coroutines.x0 r9 = (kotlinx.coroutines.x0) r9
            boolean r1 = r8.f304235f
            if (r1 == 0) goto L77
            th5.l r9 = r9.getF7257e()     // Catch: ch0.j -> L6f
            kotlinx.coroutines.o0 r1 = kotlinx.coroutines.p1.f293216c     // Catch: ch0.j -> L6f
            th5.l r9 = r9.plus(r1)     // Catch: ch0.j -> L6f
            md2.t3 r1 = new md2.t3     // Catch: ch0.j -> L6f
            tb2.e r7 = r8.f304239m     // Catch: ch0.j -> L6f
            r1.<init>(r7, r2, r3)     // Catch: ch0.j -> L6f
            r8.f304233d = r6     // Catch: ch0.j -> L6f
            java.lang.Object r9 = kotlinx.coroutines.l.g(r9, r1, r8)     // Catch: ch0.j -> L6f
            if (r9 != r0) goto L42
            return r0
        L42:
            qb2.nc r9 = qb2.nc.f334681a     // Catch: ch0.j -> L6f
            java.lang.Class<zd2.v0> r0 = zd2.v0.class
            androidx.lifecycle.c1 r9 = r9.i(r0)     // Catch: ch0.j -> L6f
            zd2.v0 r9 = (zd2.v0) r9     // Catch: ch0.j -> L6f
            if (r9 != 0) goto L4f
            goto L51
        L4f:
            r9.f444197p1 = r2     // Catch: ch0.j -> L6f
        L51:
            com.tencent.mm.plugin.finder.live.view.k0 r9 = qb2.nc.f334687d     // Catch: ch0.j -> L6f
            if (r9 == 0) goto L64
            aj0.b r0 = aj0.b.T3     // Catch: ch0.j -> L6f
            android.os.Bundle r1 = new android.os.Bundle     // Catch: ch0.j -> L6f
            r1.<init>()     // Catch: ch0.j -> L6f
            java.lang.String r2 = "PARAM_FINDER_LIVE_AUDIO_MODE"
            r1.putBoolean(r2, r6)     // Catch: ch0.j -> L6f
            r9.statusChange(r0, r1)     // Catch: ch0.j -> L6f
        L64:
            r9 = 2131763167(0x7f101fdf, float:1.9157432E38)
            java.lang.String r9 = r5.getString(r9)     // Catch: ch0.j -> L6f
            tw4.u7.h(r5, r9)     // Catch: ch0.j -> L6f
            goto L7e
        L6f:
            java.lang.String r9 = r5.getString(r4)
            tw4.u7.g(r5, r9)
            goto L7e
        L77:
            java.lang.String r9 = r5.getString(r4)
            tw4.u7.g(r5, r9)
        L7e:
            kotlin.jvm.internal.h0 r9 = r8.f304238i
            java.lang.Object r0 = r9.f292782d
            com.tencent.mm.ui.widget.dialog.r3 r0 = (com.tencent.mm.ui.widget.dialog.r3) r0
            if (r0 == 0) goto L89
            r0.setOnDismissListener(r3)
        L89:
            java.lang.Object r9 = r9.f292782d
            com.tencent.mm.ui.widget.dialog.r3 r9 = (com.tencent.mm.ui.widget.dialog.r3) r9
            if (r9 == 0) goto L92
            r9.dismiss()
        L92:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.u3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
