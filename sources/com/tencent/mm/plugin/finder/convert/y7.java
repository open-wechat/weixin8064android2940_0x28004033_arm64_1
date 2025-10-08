package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.autogen.events.FeedContactChangeEvent;

/* loaded from: classes2.dex */
public final class y7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedFullConvert$StateListener f99298d;

    /* renamed from: e */
    public final /* synthetic */ FeedContactChangeEvent f99299e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(FinderFeedFullConvert$StateListener finderFeedFullConvert$StateListener, FeedContactChangeEvent feedContactChangeEvent) {
        super(0);
        this.f99298d = finderFeedFullConvert$StateListener;
        this.f99299e = feedContactChangeEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x00b9  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            com.tencent.mm.plugin.finder.convert.FinderFeedFullConvert$StateListener r0 = r7.f99298d
            c75.s0 r1 = r0.f97311e
            java.lang.Object r2 = r1.f20435i
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r2 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r2
            android.view.View r1 = r1.itemView
            boolean r1 = r1.isAttachedToWindow()
            if (r1 != 0) goto L12
            goto Lbc
        L12:
            r1 = 0
            if (r2 == 0) goto L20
            b32.s1 r3 = r2.getContact()
            if (r3 == 0) goto L20
            java.lang.String r3 = r3.O0()
            goto L21
        L20:
            r3 = r1
        L21:
            if (r3 == 0) goto Lbc
            com.tencent.mm.autogen.events.FeedContactChangeEvent r3 = r7.f99299e
            dl.da r3 = r3.f51593g
            if (r3 == 0) goto L2c
            java.lang.String r3 = r3.f212585a
            goto L2d
        L2c:
            r3 = r1
        L2d:
            b32.s1 r4 = r2.getContact()
            if (r4 == 0) goto L38
            java.lang.String r4 = r4.O0()
            goto L39
        L38:
            r4 = r1
        L39:
            boolean r3 = kotlin.jvm.internal.o.b(r3, r4)
            if (r3 == 0) goto Lbc
            com.tencent.mm.plugin.finder.convert.od r3 = r0.f97310d
            c75.s0 r0 = r0.f97311e
            r3.o1(r2, r0)
            android.content.Context r2 = r0.f20431e
            boolean r4 = r2 instanceof androidx.appcompat.app.AppCompatActivity
            if (r4 == 0) goto L4f
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            goto L50
        L4f:
            r2 = r1
        L50:
            if (r2 == 0) goto L5c
            androidx.lifecycle.o r2 = r2.getLifecycle()
            if (r2 == 0) goto L5c
            androidx.lifecycle.n r1 = r2.b()
        L5c:
            androidx.lifecycle.n r2 = androidx.lifecycle.n.RESUMED
            if (r1 != r2) goto Lb9
            d05.u r1 = d05.u.f207372a
            android.content.Context r2 = r0.f20431e
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.o.f(r2, r4)
            d05.v r5 = r1.b(r2)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC> r6 = com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC.class
            androidx.lifecycle.c1 r5 = r5.a(r6)
            com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC r5 = (com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC) r5
            boolean r5 = r5.C3()
            if (r5 != 0) goto Lb9
            kotlin.jvm.internal.o.f(r2, r4)
            d05.v r5 = r1.b(r2)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.u5> r6 = com.tencent.mm.plugin.finder.viewmodel.component.u5.class
            androidx.lifecycle.c1 r5 = r5.a(r6)
            com.tencent.mm.plugin.finder.viewmodel.component.u5 r5 = (com.tencent.mm.plugin.finder.viewmodel.component.u5) r5
            androidx.fragment.app.DialogFragment r5 = r5.f127978d
            if (r5 == 0) goto L93
            boolean r5 = r5.isVisible()
            goto L94
        L93:
            r5 = 0
        L94:
            if (r5 != 0) goto Lb9
            kotlin.jvm.internal.o.f(r2, r4)
            d05.v r1 = r1.b(r2)
            java.lang.Class<t42.j7> r2 = t42.j7.class
            androidx.lifecycle.c1 r1 = r1.a(r2)
            t42.j7 r1 = (t42.j7) r1
            r1.getClass()
            kotlin.jvm.internal.c0 r2 = new kotlin.jvm.internal.c0
            r2.<init>()
            t42.i6 r4 = new t42.i6
            r4.<init>(r2)
            r1.G3(r0, r4)
            boolean r1 = r2.f292771d
            if (r1 == 0) goto Lbc
        Lb9:
            r3.M0(r0)
        Lbc:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.y7.invoke():java.lang.Object");
    }
}
