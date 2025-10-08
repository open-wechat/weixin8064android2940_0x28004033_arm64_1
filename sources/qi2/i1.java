package qi2;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import sf2.q6;
import wq4.rs0;

/* loaded from: classes2.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f337336a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f337337b;

    /* renamed from: c, reason: collision with root package name */
    public l1 f337338c;

    /* renamed from: d, reason: collision with root package name */
    public WxRecyclerAdapter f337339d;

    /* renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f337340e;

    /* renamed from: f, reason: collision with root package name */
    public m f337341f;

    /* renamed from: g, reason: collision with root package name */
    public volatile com.tencent.mm.protobuf.g f337342g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f337343h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.a f337344i;

    public i1(Activity context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f337336a = context;
        this.f337337b = new ArrayList();
        this.f337340e = kotlinx.coroutines.y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
        this.f337344i = new y0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(qi2.i1 r8, sf2.q6 r9, kotlin.coroutines.Continuation r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof qi2.v0
            if (r0 == 0) goto L16
            r0 = r10
            qi2.v0 r0 = (qi2.v0) r0
            int r1 = r0.f337450f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f337450f = r1
            goto L1b
        L16:
            qi2.v0 r0 = new qi2.v0
            r0.<init>(r8, r10)
        L1b:
            r5 = r0
            java.lang.Object r10 = r5.f337448d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f337450f
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L77
            goto L70
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L77
            g32.l1 r1 = new g32.l1     // Catch: java.lang.Throwable -> L77
            android.app.Activity r8 = r8.f337336a     // Catch: java.lang.Throwable -> L77
            java.lang.String r10 = "context"
            kotlin.jvm.internal.o.g(r8, r10)     // Catch: java.lang.Throwable -> L77
            boolean r10 = r8 instanceof com.tencent.mm.ui.MMFragmentActivity     // Catch: java.lang.Throwable -> L77
            r3 = 0
            if (r10 == 0) goto L57
            androidx.appcompat.app.AppCompatActivity r8 = (androidx.appcompat.app.AppCompatActivity) r8     // Catch: java.lang.Throwable -> L77
            d05.z r10 = d05.z.f207384a     // Catch: java.lang.Throwable -> L77
            d05.v r8 = r10.a(r8)     // Catch: java.lang.Throwable -> L77
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r10 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r8 = r8.a(r10)     // Catch: java.lang.Throwable -> L77
            com.tencent.mm.plugin.finder.viewmodel.component.jz r8 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r8     // Catch: java.lang.Throwable -> L77
            goto L58
        L57:
            r8 = r3
        L58:
            if (r8 == 0) goto L5e
            wq4.al2 r3 = r8.J3()     // Catch: java.lang.Throwable -> L77
        L5e:
            r1.<init>(r9, r3)     // Catch: java.lang.Throwable -> L77
            r8 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f337450f = r2     // Catch: java.lang.Throwable -> L77
            r2 = r8
            java.lang.Object r10 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L77
            if (r10 != r0) goto L70
            goto L83
        L70:
            wq4.d51 r10 = (wq4.d51) r10     // Catch: java.lang.Throwable -> L77
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r10)     // Catch: java.lang.Throwable -> L77
            goto L82
        L77:
            r8 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r8)
        L82:
            r0 = r8
        L83:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qi2.i1.a(qi2.i1, sf2.q6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void b(i1 i1Var, rs0 rs0Var) {
        i1Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("appId", rs0Var.getString(0));
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, rs0Var.getString(1));
        bundle.putString("query", rs0Var.getString(2));
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(i1Var.f337336a, bundle, true, false, new h1());
    }

    public final void c() {
        this.f337337b.clear();
        this.f337342g = null;
        l1 l1Var = this.f337338c;
        if (l1Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        l1Var.f();
        m2.j("Finder.FinderPaidCollectionPresenter", "requestInit CgiFinderGetTopicFeed", null);
        q6 q6Var = new q6(null, 0, 0L, 0L, 0, null, 63, null);
        q6Var.f355544b = 16;
        m mVar = this.f337341f;
        q6Var.f355546d = mVar != null ? mVar.m() : 0L;
        kotlinx.coroutines.l.d(this.f337340e, null, null, new d1(this, q6Var, null), 3, null);
    }
}
