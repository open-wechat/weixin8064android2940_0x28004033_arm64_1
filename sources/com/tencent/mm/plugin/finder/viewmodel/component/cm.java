package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class cm extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public sf2.r1 f125991d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.zk f125992e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.playlist.f2 f125993f;

    /* renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f125994g;

    /* renamed from: h, reason: collision with root package name */
    public volatile com.tencent.mm.protobuf.g f125995h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f125996i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f125997m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f125998n;

    /* renamed from: o, reason: collision with root package name */
    public int f125999o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.playlist.a2 f126000p;

    /* renamed from: q, reason: collision with root package name */
    public RecyclerView f126001q;

    /* renamed from: r, reason: collision with root package name */
    public WxRecyclerAdapter f126002r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f126003s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f126004t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f126005u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125993f = new com.tencent.mm.plugin.finder.playlist.f2();
        this.f125994g = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));
        this.f125997m = true;
        this.f125998n = true;
        this.f125999o = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object B3(com.tencent.mm.plugin.finder.viewmodel.component.cm r8, sf2.q6 r9, kotlin.coroutines.Continuation r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof com.tencent.mm.plugin.finder.viewmodel.component.sl
            if (r0 == 0) goto L16
            r0 = r10
            com.tencent.mm.plugin.finder.viewmodel.component.sl r0 = (com.tencent.mm.plugin.finder.viewmodel.component.sl) r0
            int r1 = r0.f127775f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f127775f = r1
            goto L1b
        L16:
            com.tencent.mm.plugin.finder.viewmodel.component.sl r0 = new com.tencent.mm.plugin.finder.viewmodel.component.sl
            r0.<init>(r8, r10)
        L1b:
            r5 = r0
            java.lang.Object r10 = r5.f127773d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f127775f
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L79
            goto L72
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L79
            g32.l1 r1 = new g32.l1     // Catch: java.lang.Throwable -> L79
            android.app.Activity r8 = r8.getContext()     // Catch: java.lang.Throwable -> L79
            java.lang.String r10 = "context"
            kotlin.jvm.internal.o.g(r8, r10)     // Catch: java.lang.Throwable -> L79
            boolean r10 = r8 instanceof com.tencent.mm.ui.MMFragmentActivity     // Catch: java.lang.Throwable -> L79
            r3 = 0
            if (r10 == 0) goto L59
            androidx.appcompat.app.AppCompatActivity r8 = (androidx.appcompat.app.AppCompatActivity) r8     // Catch: java.lang.Throwable -> L79
            d05.z r10 = d05.z.f207384a     // Catch: java.lang.Throwable -> L79
            d05.v r8 = r10.a(r8)     // Catch: java.lang.Throwable -> L79
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r10 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r8 = r8.a(r10)     // Catch: java.lang.Throwable -> L79
            com.tencent.mm.plugin.finder.viewmodel.component.jz r8 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r8     // Catch: java.lang.Throwable -> L79
            goto L5a
        L59:
            r8 = r3
        L5a:
            if (r8 == 0) goto L60
            wq4.al2 r3 = r8.J3()     // Catch: java.lang.Throwable -> L79
        L60:
            r1.<init>(r9, r3)     // Catch: java.lang.Throwable -> L79
            r8 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f127775f = r2     // Catch: java.lang.Throwable -> L79
            r2 = r8
            java.lang.Object r10 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L79
            if (r10 != r0) goto L72
            goto L85
        L72:
            wq4.d51 r10 = (wq4.d51) r10     // Catch: java.lang.Throwable -> L79
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r10)     // Catch: java.lang.Throwable -> L79
            goto L84
        L79:
            r8 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r8)
        L84:
            r0 = r8
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.cm.B3(com.tencent.mm.plugin.finder.viewmodel.component.cm, sf2.q6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void C3(cm cmVar, boolean z16) {
        com.tencent.mm.plugin.finder.playlist.f2 f2Var = cmVar.f125993f;
        if (z16) {
            cmVar.f126003s = false;
            ti2.d dVar = ti2.e.f364759e;
            ArrayList arrayList = f2Var.f115399a;
            WxRecyclerAdapter wxRecyclerAdapter = cmVar.f126002r;
            if (wxRecyclerAdapter != null) {
                ti2.d.a(dVar, arrayList, wxRecyclerAdapter, cmVar.f125997m, false, 8, null);
                return;
            } else {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
        }
        cmVar.f126004t = false;
        ti2.g gVar = ti2.h.f364760e;
        ArrayList arrayList2 = f2Var.f115399a;
        WxRecyclerAdapter wxRecyclerAdapter2 = cmVar.f126002r;
        if (wxRecyclerAdapter2 != null) {
            ti2.g.a(gVar, arrayList2, wxRecyclerAdapter2, cmVar.f125996i, false, 8, null);
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    public static final void D3(cm cmVar, boolean z16) {
        ss0 ss0Var;
        cmVar.getClass();
        sf2.q6 q6Var = new sf2.q6(null, 0, 0L, 0L, 0, null, 63, null);
        q6Var.f355543a = cmVar.f125995h;
        q6Var.f355544b = 16;
        q6Var.f355545c = cmVar.E3().getFeedObject().getId();
        zd2 object_extend = cmVar.E3().getFeedObject().getFeedObject().getObject_extend();
        if (object_extend != null && (ss0Var = (ss0) object_extend.getCustom(0)) != null) {
            q6Var.f355546d = ss0Var.getLong(0);
        }
        q6Var.f355547e = z16 ? 1 : 0;
        kotlinx.coroutines.l.d(cmVar.f125994g, null, null, new am(z16, cmVar, q6Var, null), 3, null);
    }

    public final sf2.r1 E3() {
        sf2.r1 r1Var = this.f125991d;
        if (r1Var != null) {
            return r1Var;
        }
        kotlin.jvm.internal.o.o("attachFeed");
        throw null;
    }

    public final boolean F3(sf2.r1 r1Var) {
        ss0 ss0Var;
        zd2 object_extend = r1Var.getFeedObject().getFeedObject().getObject_extend();
        return (object_extend == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null || ss0Var.getInteger(16) != 1) ? false : true;
    }

    public final void G3(int i16) {
        RecyclerView recyclerView = this.f126001q;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int dimension = i16 == 0 ? 0 : (int) getContext().getResources().getDimension(R.dimen.f36490c9);
        RecyclerView recyclerView2 = this.f126001q;
        if (recyclerView2 != null) {
            recyclerView2.post(new bm(this, linearLayoutManager, i16, dimension));
        } else {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
    }

    public final void I3(boolean z16) {
        this.f125997m = z16;
        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalCollectionUIC", "set downContinue " + z16, null);
    }

    public final void J3(boolean z16) {
        this.f125996i = z16;
        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalCollectionUIC", "set upContinue " + z16, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }
}
