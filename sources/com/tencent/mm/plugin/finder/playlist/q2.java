package com.tencent.mm.plugin.finder.playlist;

import android.app.Activity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.r3;

/* loaded from: classes14.dex */
public final class q2 {

    /* renamed from: a */
    public final Activity f115498a;

    /* renamed from: b */
    public final ArrayList f115499b;

    /* renamed from: c */
    public t2 f115500c;

    /* renamed from: d */
    public WxRecyclerAdapter f115501d;

    /* renamed from: e */
    public final kotlinx.coroutines.x0 f115502e;

    /* renamed from: f */
    public String f115503f;

    /* renamed from: g */
    public int f115504g;

    /* renamed from: h */
    public volatile com.tencent.mm.protobuf.g f115505h;

    /* renamed from: i */
    public volatile boolean f115506i;

    public q2(Activity context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f115498a = context;
        this.f115499b = new ArrayList();
        this.f115502e = kotlinx.coroutines.y0.a(((b3) r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.tencent.mm.plugin.finder.playlist.q2 r14, kotlin.coroutines.Continuation r15) {
        /*
            r14.getClass()
            boolean r0 = r15 instanceof com.tencent.mm.plugin.finder.playlist.g2
            if (r0 == 0) goto L16
            r0 = r15
            com.tencent.mm.plugin.finder.playlist.g2 r0 = (com.tencent.mm.plugin.finder.playlist.g2) r0
            int r1 = r0.f115408f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f115408f = r1
            goto L1b
        L16:
            com.tencent.mm.plugin.finder.playlist.g2 r0 = new com.tencent.mm.plugin.finder.playlist.g2
            r0.<init>(r14, r15)
        L1b:
            r5 = r0
            java.lang.Object r15 = r5.f115406d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f115408f
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Throwable -> L85
            goto L7e
        L2b:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L33:
            kotlin.ResultKt.throwOnFailure(r15)
            kotlin.Result$Companion r15 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L85
            g32.i0 r1 = new g32.i0     // Catch: java.lang.Throwable -> L85
            java.lang.String r7 = r14.f115503f     // Catch: java.lang.Throwable -> L85
            com.tencent.mm.protobuf.g r8 = r14.f115505h     // Catch: java.lang.Throwable -> L85
            android.app.Activity r15 = r14.f115498a     // Catch: java.lang.Throwable -> L85
            java.lang.String r3 = "context"
            kotlin.jvm.internal.o.g(r15, r3)     // Catch: java.lang.Throwable -> L85
            boolean r3 = r15 instanceof com.tencent.mm.ui.MMFragmentActivity     // Catch: java.lang.Throwable -> L85
            r4 = 0
            if (r3 == 0) goto L5b
            androidx.appcompat.app.AppCompatActivity r15 = (androidx.appcompat.app.AppCompatActivity) r15     // Catch: java.lang.Throwable -> L85
            d05.z r3 = d05.z.f207384a     // Catch: java.lang.Throwable -> L85
            d05.v r15 = r3.a(r15)     // Catch: java.lang.Throwable -> L85
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r3 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r15 = r15.a(r3)     // Catch: java.lang.Throwable -> L85
            com.tencent.mm.plugin.finder.viewmodel.component.jz r15 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r15     // Catch: java.lang.Throwable -> L85
            goto L5c
        L5b:
            r15 = r4
        L5c:
            if (r15 == 0) goto L64
            wq4.al2 r15 = r15.J3()     // Catch: java.lang.Throwable -> L85
            r9 = r15
            goto L65
        L64:
            r9 = r4
        L65:
            r10 = 0
            int r11 = r14.f115504g     // Catch: java.lang.Throwable -> L85
            r12 = 8
            r13 = 0
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L85
            r14 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f115408f = r2     // Catch: java.lang.Throwable -> L85
            r2 = r14
            java.lang.Object r15 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L85
            if (r15 != r0) goto L7e
            goto L91
        L7e:
            wq4.sz0 r15 = (wq4.sz0) r15     // Catch: java.lang.Throwable -> L85
            java.lang.Object r14 = kotlin.Result.m311constructorimpl(r15)     // Catch: java.lang.Throwable -> L85
            goto L90
        L85:
            r14 = move-exception
            kotlin.Result$Companion r15 = kotlin.Result.INSTANCE
            java.lang.Object r14 = kotlin.ResultKt.createFailure(r14)
            java.lang.Object r14 = kotlin.Result.m311constructorimpl(r14)
        L90:
            r0 = r14
        L91:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.playlist.q2.a(com.tencent.mm.plugin.finder.playlist.q2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b() {
        t2 t2Var = this.f115500c;
        if (t2Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        t2Var.f();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListPresenter", "requestInit CgiFinderGetTopicFeed", null);
        kotlinx.coroutines.l.d(this.f115502e, null, null, new m2(this, null), 3, null);
    }
}
