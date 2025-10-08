package com.tencent.mm.plugin.finder.assist;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class o2 {

    /* renamed from: a */
    public static final o2 f96953a = new o2();

    /* renamed from: b */
    public static final ConcurrentHashMap f96954b = new ConcurrentHashMap();

    /* JADX WARN: Removed duplicated region for block: B:55:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.widget.FrameLayout r17, int r18, int r19, java.lang.String r20, java.lang.CharSequence r21) {
        /*
            r16 = this;
            r0 = r18
            r1 = r20
            r2 = r21
            java.lang.String r3 = "container"
            r4 = r17
            kotlin.jvm.internal.o.g(r4, r3)
            java.lang.String r3 = "mediaId"
            kotlin.jvm.internal.o.g(r1, r3)
            java.lang.String r3 = "nickname"
            kotlin.jvm.internal.o.g(r2, r3)
            if (r0 > 0) goto L1a
            return
        L1a:
            java.util.concurrent.ConcurrentHashMap r3 = com.tencent.mm.plugin.finder.assist.o2.f96954b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r18)
            java.lang.Object r3 = r3.get(r5)
            if (r3 != 0) goto L28
            ph5.p0 r3 = ph5.p0.f327427d
        L28:
            java.util.List r3 = (java.util.List) r3
            r5 = r19
            java.lang.Object r3 = ph5.n0.Y(r3, r5)
            sf2.j5 r3 = (sf2.j5) r3
            r5 = 1
            if (r3 == 0) goto L71
            boolean r6 = r3 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            r7 = 0
            if (r6 == 0) goto L70
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r3 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r3
            com.tencent.mm.plugin.finder.storage.FinderItem r6 = r3.getFeedObject()
            java.lang.String r6 = r6.getNickName()
            boolean r2 = kotlin.jvm.internal.o.b(r2, r6)
            if (r2 == 0) goto L70
            com.tencent.mm.plugin.finder.storage.FinderItem r2 = r3.getFeedObject()
            java.util.LinkedList r2 = r2.getMediaList()
            java.lang.Object r2 = ph5.n0.X(r2)
            wq4.q04 r2 = (wq4.q04) r2
            if (r2 == 0) goto L62
            r3 = 9
            java.lang.String r2 = r2.getString(r3)
            if (r2 != 0) goto L64
        L62:
            java.lang.String r2 = "."
        L64:
            boolean r1 = wk5.i0.l(r1, r2, r7)
            if (r1 != r5) goto L6c
            r1 = r5
            goto L6d
        L6c:
            r1 = r7
        L6d:
            if (r1 == 0) goto L70
            goto L71
        L70:
            r5 = r7
        L71:
            if (r5 != 0) goto L8a
            r16.b(r17)
            np2.b r6 = np2.b.f313277b
            java.lang.String r7 = "FinderFeedMatcher.check.1"
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            com.tencent.mm.plugin.finder.assist.m2 r13 = new com.tencent.mm.plugin.finder.assist.m2
            r13.<init>(r0)
            r14 = 60
            r15 = 0
            ah0.z.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.o2.a(android.widget.FrameLayout, int, int, java.lang.String, java.lang.CharSequence):void");
    }

    public final void b(ViewGroup viewGroup) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            a20 a20Var = a20.f118939a;
            if (((Number) a20Var.w().p()).intValue() < 1 || !((Boolean) a20Var.G().p()).booleanValue()) {
                return;
            }
            Object tag = viewGroup.getTag(R.id.e5k);
            View view = tag instanceof View ? (View) tag : null;
            if (view != null) {
                viewGroup.removeView(view);
            }
            FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
            frameLayout.setAlpha(0.5f);
            viewGroup.setTag(R.id.e5k, frameLayout);
            frameLayout.setBackgroundColor(-65536);
            TextView textView = new TextView(viewGroup.getContext());
            textView.setText("feed match error!\n by changelcai");
            textView.setTextColor(-1);
            textView.setTextSize(1, 22.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            frameLayout.addView(textView, layoutParams);
            viewGroup.addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        }
    }
}
