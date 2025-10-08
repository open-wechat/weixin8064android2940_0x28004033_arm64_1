package ea2;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f219990d;

    /* renamed from: e */
    public final /* synthetic */ ga2.f f219991e;

    /* renamed from: f */
    public final /* synthetic */ int f219992f;

    public c(d dVar, ViewGroup viewGroup, ga2.f fVar, int i16) {
        this.f219990d = dVar;
        this.f219991e = fVar;
        this.f219992f = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x008b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r8) {
        /*
            r7 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/live/mic/pk/convert/AnchorMicApplyConvert$onBindViewHolder$2$1"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r8)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r7
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            ea2.d r8 = r7.f219990d
            tb2.e r8 = r8.f219993e
            r0 = 0
            if (r8 == 0) goto L8b
            java.lang.Class<zd2.d4> r1 = zd2.d4.class
            androidx.lifecycle.c1 r8 = r8.a(r1)
            zd2.d4 r8 = (zd2.d4) r8
            java.util.List r8 = r8.f443699p
            if (r8 == 0) goto L8b
            ga2.f r1 = r7.f219991e
            monitor-enter(r8)
            java.util.Iterator r2 = r8.iterator()     // Catch: java.lang.Throwable -> L88
        L35:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L88
            if (r3 == 0) goto L5e
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L88
            r4 = r3
            xd2.p r4 = (xd2.p) r4     // Catch: java.lang.Throwable -> L88
            java.lang.String r4 = r4.f422721c     // Catch: java.lang.Throwable -> L88
            wq4.th1 r5 = r1.f236964d     // Catch: java.lang.Throwable -> L88
            if (r5 == 0) goto L56
            r6 = 0
            com.tencent.mm.protobuf.f r5 = r5.getCustom(r6)     // Catch: java.lang.Throwable -> L88
            com.tencent.mm.protocal.protobuf.FinderContact r5 = (com.tencent.mm.protocal.protobuf.FinderContact) r5     // Catch: java.lang.Throwable -> L88
            if (r5 == 0) goto L56
            java.lang.String r5 = r5.getUsername()     // Catch: java.lang.Throwable -> L88
            goto L57
        L56:
            r5 = r0
        L57:
            boolean r4 = kotlin.jvm.internal.o.b(r4, r5)     // Catch: java.lang.Throwable -> L88
            if (r4 == 0) goto L35
            goto L5f
        L5e:
            r3 = r0
        L5f:
            monitor-exit(r8)
            xd2.p r3 = (xd2.p) r3
            if (r3 == 0) goto L8b
            ea2.d r8 = r7.f219990d
            int r1 = r7.f219992f
            ga2.f r2 = r7.f219991e
            boolean r3 = r3.l()
            if (r3 == 0) goto L7c
            da2.a r8 = r8.f219994f
            if (r8 == 0) goto L8b
            wq4.th1 r2 = r2.f236964d
            r8.h(r1, r2)
            oh5.f0 r8 = oh5.f0.f319900a
            goto L8c
        L7c:
            da2.a r8 = r8.f219994f
            if (r8 == 0) goto L8b
            wq4.th1 r2 = r2.f236964d
            r8.d(r1, r2)
            oh5.f0 r8 = oh5.f0.f319900a
            goto L8c
        L88:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        L8b:
            r8 = r0
        L8c:
            if (r8 != 0) goto La4
            ea2.d r8 = r7.f219990d
            int r1 = r7.f219992f
            ga2.f r2 = r7.f219991e
            da2.a r8 = r8.f219994f
            if (r8 == 0) goto L9d
            wq4.th1 r2 = r2.f236964d
            r8.d(r1, r2)
        L9d:
            java.lang.String r8 = "AnchorMicApplyConvert"
            java.lang.String r1 = "user is null"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r1, r0)
        La4:
            java.lang.String r8 = "com/tencent/mm/plugin/finder/live/mic/pk/convert/AnchorMicApplyConvert$onBindViewHolder$2$1"
            java.lang.String r0 = "android/view/View$OnClickListener"
            java.lang.String r1 = "onClick"
            java.lang.String r2 = "(Landroid/view/View;)V"
            ie0.a.h(r7, r8, r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ea2.c.onClick(android.view.View):void");
    }
}
