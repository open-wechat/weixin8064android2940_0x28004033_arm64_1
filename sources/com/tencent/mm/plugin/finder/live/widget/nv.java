package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.progress.RoundProgressBtn;

/* loaded from: classes9.dex */
public final class nv extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f112636d;

    /* renamed from: e, reason: collision with root package name */
    public final RoundProgressBtn f112637e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f112638f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f112639g;

    /* renamed from: h, reason: collision with root package name */
    public final View f112640h;

    /* renamed from: i, reason: collision with root package name */
    public final View f112641i;

    /* renamed from: m, reason: collision with root package name */
    public final View f112642m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f112643n;

    /* renamed from: o, reason: collision with root package name */
    public kotlinx.coroutines.q2 f112644o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ qv f112645p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv(qv qvVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f112645p = qvVar;
        View viewFindViewById = itemView.findViewById(R.id.i9v);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f112636d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.i9w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f112637e = (RoundProgressBtn) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.ex_);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f112638f = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.ex6);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f112639g = (TextView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.ex8);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f112640h = viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.ex9);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f112641i = viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.ex7);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f112642m = viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R.id.ex5);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f112643n = (ImageView) viewFindViewById8;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x010e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(java.lang.String r23, boolean r24, java.lang.String r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.nv.h(java.lang.String, boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(int r7, int r8, boolean r9, kotlin.coroutines.Continuation r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.tencent.mm.plugin.finder.live.widget.lv
            if (r0 == 0) goto L13
            r0 = r10
            com.tencent.mm.plugin.finder.live.widget.lv r0 = (com.tencent.mm.plugin.finder.live.widget.lv) r0
            int r1 = r0.f112451i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f112451i = r1
            goto L18
        L13:
            com.tencent.mm.plugin.finder.live.widget.lv r0 = new com.tencent.mm.plugin.finder.live.widget.lv
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f112449g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f112451i
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            int r7 = r0.f112448f
            int r8 = r0.f112447e
            java.lang.Object r9 = r0.f112446d
            com.tencent.mm.plugin.finder.live.widget.nv r9 = (com.tencent.mm.plugin.finder.live.widget.nv) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L3d
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.throwOnFailure(r10)
            if (r9 == 0) goto L59
            r9 = r6
        L3d:
            if (r7 >= r8) goto L5e
            com.tencent.mm.ui.widget.progress.RoundProgressBtn r10 = r9.f112637e
            int r2 = r7 + 1
            r10.setProgress(r7)
            r0.f112446d = r9
            r0.f112447e = r8
            r0.f112448f = r2
            r0.f112451i = r3
            r4 = 10
            java.lang.Object r7 = kotlinx.coroutines.j1.b(r4, r0)
            if (r7 != r1) goto L57
            return r1
        L57:
            r7 = r2
            goto L3d
        L59:
            com.tencent.mm.ui.widget.progress.RoundProgressBtn r7 = r6.f112637e
            r7.setProgress(r8)
        L5e:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.nv.i(int, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
