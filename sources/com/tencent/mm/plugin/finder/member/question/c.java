package com.tencent.mm.plugin.finder.member.question;

import android.content.Context;
import com.tencent.mm.plugin.finder.feed.j8;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public abstract class c implements j8 {
    public final void c(Context context, BaseFinderFeed feed, String authorFinderUsername, int i16) throws JSONException, IllegalAccessException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        if (!feed.getFeedObject().isPostFinish() || feed.getFeedObject().isPostFailed()) {
            dl2.t.f214868a.d(feed, !feed.getFeedObject().isPostFailed());
            return;
        }
        if (i16 == 0) {
            dl2.t.f214868a.e(context, feed, a.f114396d);
            return;
        }
        ah0.v.S(new if2.h(i16, np2.c.e(context), authorFinderUsername, feed.getFeedObject(), "FinderLocal_" + System.nanoTime()).j(), b.f114397d);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(android.content.Context r23, com.tencent.mm.plugin.finder.view.s4 r24, com.tencent.mm.plugin.finder.model.BaseFinderFeed r25, java.lang.String r26, long r27, com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.CloseDrawerCallback r29, int r30) {
        /*
            r22 = this;
            r0 = r23
            r1 = r25
            r12 = r26
            java.lang.String r2 = "context"
            kotlin.jvm.internal.o.g(r0, r2)
            java.lang.String r2 = "item"
            kotlin.jvm.internal.o.g(r1, r2)
            java.lang.String r2 = "providerUsername"
            kotlin.jvm.internal.o.g(r12, r2)
            if (r24 != 0) goto L18
            return
        L18:
            java.lang.String r2 = np2.c.e(r23)
            boolean r2 = kotlin.jvm.internal.o.b(r12, r2)
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L2b
            com.tencent.mm.plugin.finder.storage.a20 r2 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            r2.t1(r4)
        L29:
            r10 = r4
            goto L43
        L2b:
            boolean r2 = j42.w.j(r1, r0)
            if (r2 != 0) goto L42
            b32.s1 r2 = r25.getContact()
            boolean r2 = j42.r.f(r2)
            if (r2 == 0) goto L42
            com.tencent.mm.plugin.finder.storage.a20 r2 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            r5 = 2
            r2.t1(r5)
            goto L29
        L42:
            r10 = r3
        L43:
            com.tencent.mm.plugin.finder.storage.FinderItem r5 = r25.getFeedObject()
            int r2 = com.tencent.mm.ui.nk.c(r23)
            android.content.Context r6 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.graphics.Point r6 = com.tencent.mm.ui.nk.b(r6)
            int r7 = r6.x
            int r6 = r6.y
            java.lang.System.nanoTime()
            boolean r8 = com.tencent.mm.ui.oj.y()
            if (r8 != 0) goto L6a
            boolean r8 = com.tencent.mm.ui.oj.Q()
            if (r8 != 0) goto L6a
            boolean r8 = com.tencent.mm.ui.oj.A()
            if (r8 == 0) goto L6b
        L6a:
            r3 = r4
        L6b:
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.z.f182616a
            if (r3 == 0) goto L71
            int r6 = r6 - r2
            goto L77
        L71:
            if (r6 >= r7) goto L74
            goto L75
        L74:
            r7 = r6
        L75:
            int r6 = r7 - r2
        L77:
            float r2 = (float) r6
            eo2.a r3 = eo2.a.f222480a
            float r3 = r3.a(r0)
            float r2 = r2 * r3
            int r2 = (int) r2
            r16 = r2
            r4 = 0
            r7 = 0
            r8 = 1
            r9 = 0
            r11 = 4
            r13 = 0
            r14 = 0
            r17 = 2
            r20 = 1056(0x420, float:1.48E-42)
            r21 = 0
            r2 = r24
            r3 = r5
            r5 = r27
            r12 = r29
            r18 = r26
            r19 = r30
            com.tencent.mm.plugin.finder.view.s4.c(r2, r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19, r20, r21)
            d05.z r2 = d05.z.f207384a
            boolean r3 = r0 instanceof androidx.appcompat.app.AppCompatActivity
            if (r3 == 0) goto Lc0
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            d05.v r0 = r2.a(r0)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.a8> r2 = com.tencent.mm.plugin.finder.viewmodel.component.a8.class
            d05.b0 r0 = r0.e(r2)
            com.tencent.mm.plugin.finder.viewmodel.component.a8 r0 = (com.tencent.mm.plugin.finder.viewmodel.component.a8) r0
            if (r0 == 0) goto Lbf
            com.tencent.mm.plugin.finder.feed.model.m0 r0 = r0.f125721d
            if (r0 == 0) goto Lbf
            long r1 = r25.getItemId()
            r0.z0(r1)
        Lbf:
            return
        Lc0:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.member.question.c.e(android.content.Context, com.tencent.mm.plugin.finder.view.s4, com.tencent.mm.plugin.finder.model.BaseFinderFeed, java.lang.String, long, com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract$CloseDrawerCallback, int):void");
    }
}
