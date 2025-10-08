package oq0;

import android.graphics.Rect;
import android.util.Size;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.k0;
import com.tencent.maas.moviecomposing.layout.OffsetRange;
import com.tencent.maas.moviecomposing.m0;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import pq0.a0;

/* loaded from: classes12.dex */
public final class n {

    /* renamed from: a */
    public final h f321399a;

    /* renamed from: b */
    public final o0 f321400b;

    /* renamed from: c */
    public final o0 f321401c;

    /* renamed from: d */
    public a0 f321402d;

    /* renamed from: e */
    public Size f321403e;

    /* renamed from: f */
    public mq0.h f321404f;

    /* renamed from: g */
    public boolean f321405g;

    /* renamed from: h */
    public boolean f321406h;

    /* renamed from: i */
    public final ConcurrentHashMap f321407i;

    /* renamed from: j */
    public boolean f321408j;

    public n(h thumbnailProviderCallback, o0 uiDispatcher, o0 ioDispatcher, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 2) != 0) {
            o0 o0Var = p1.f293214a;
            uiDispatcher = b0.f293133a;
        }
        ioDispatcher = (i16 & 4) != 0 ? p1.f293216c : ioDispatcher;
        kotlin.jvm.internal.o.g(thumbnailProviderCallback, "thumbnailProviderCallback");
        kotlin.jvm.internal.o.g(uiDispatcher, "uiDispatcher");
        kotlin.jvm.internal.o.g(ioDispatcher, "ioDispatcher");
        this.f321399a = thumbnailProviderCallback;
        this.f321400b = uiDispatcher;
        this.f321401c = ioDispatcher;
        this.f321407i = new ConcurrentHashMap();
    }

    public final void a(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        a0 a0Var = this.f321402d;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("timelineVM");
            throw null;
        }
        m0 m0VarP = a0Var.p(segmentID);
        if (m0VarP != null) {
            m0VarP.a();
        }
        ConcurrentHashMap concurrentHashMap = this.f321407i;
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            r rVar = (r) ((Map.Entry) it.next()).getKey();
            if (kotlin.jvm.internal.o.b(rVar.f321415a, segmentID)) {
                concurrentHashMap.remove(rVar);
            }
        }
    }

    public final Size b() {
        Size size = this.f321403e;
        if (size != null) {
            return size;
        }
        kotlin.jvm.internal.o.o("thumbnailSize");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(com.tencent.maas.base.MJID r13, boolean r14, kotlin.coroutines.Continuation r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof oq0.j
            if (r0 == 0) goto L13
            r0 = r15
            oq0.j r0 = (oq0.j) r0
            int r1 = r0.f321387f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f321387f = r1
            goto L18
        L13:
            oq0.j r0 = new oq0.j
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.f321385d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f321387f
            r3 = 1
            oh5.f0 r4 = oh5.f0.f319900a
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L93
            goto L93
        L2a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L32:
            kotlin.ResultKt.throwOnFailure(r15)
            pq0.a0 r15 = r12.f321402d
            java.lang.String r2 = "timelineVM"
            r5 = 0
            if (r15 == 0) goto L98
            com.tencent.maas.moviecomposing.m0 r15 = r15.p(r13)
            if (r15 == 0) goto L45
            if (r14 != 0) goto L45
            return r4
        L45:
            pq0.a0 r15 = r12.f321402d
            if (r15 == 0) goto L94
            pq0.v r15 = r15.f329777g
            pq0.r r15 = r15.g(r13)
            if (r15 == 0) goto L54
            com.tencent.maas.moviecomposing.segments.Segment r15 = r15.f329847a
            goto L55
        L54:
            r15 = r5
        L55:
            boolean r2 = r15 instanceof com.tencent.maas.moviecomposing.segments.ClipSegment
            if (r2 == 0) goto L5c
            r5 = r15
            com.tencent.maas.moviecomposing.segments.ClipSegment r5 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r5
        L5c:
            r10 = r5
            if (r10 != 0) goto L60
            return r4
        L60:
            bg.m r15 = r10.C()
            bg.m r2 = bg.m.ImageClip
            if (r15 == r2) goto L79
            bg.m r15 = r10.C()
            bg.m r2 = bg.m.MovieClip
            if (r15 == r2) goto L79
            bg.m r15 = r10.C()
            bg.m r2 = bg.m.VideoClip
            if (r15 == r2) goto L79
            return r4
        L79:
            kotlinx.coroutines.o0 r15 = r12.f321401c     // Catch: java.lang.Exception -> L93
            oq0.l r2 = new oq0.l     // Catch: java.lang.Exception -> L93
            if (r14 == 0) goto L81
            r9 = r3
            goto L83
        L81:
            r14 = 0
            r9 = r14
        L83:
            r11 = 0
            r6 = r2
            r7 = r12
            r8 = r13
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L93
            r0.f321387f = r3     // Catch: java.lang.Exception -> L93
            java.lang.Object r13 = kotlinx.coroutines.l.g(r15, r2, r0)     // Catch: java.lang.Exception -> L93
            if (r13 != r1) goto L93
            return r1
        L93:
            return r4
        L94:
            kotlin.jvm.internal.o.o(r2)
            throw r5
        L98:
            kotlin.jvm.internal.o.o(r2)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oq0.n.c(com.tencent.maas.base.MJID, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        a0 a0Var = this.f321402d;
        if (a0Var != null) {
            a0Var.H.f(segmentID);
        } else {
            kotlin.jvm.internal.o.o("timelineVM");
            throw null;
        }
    }

    public final void e(MJID segmentID, Rect screenVisibleRect) {
        k0 k0Var;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        kotlin.jvm.internal.o.g(screenVisibleRect, "screenVisibleRect");
        a0 a0Var = this.f321402d;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("timelineVM");
            throw null;
        }
        if (a0Var.h(segmentID)) {
            mq0.h hVar = this.f321404f;
            if (hVar == null) {
                kotlin.jvm.internal.o.o("timelineCalc");
                throw null;
            }
            Rect rectB = hVar.b(segmentID, false);
            a0 a0Var2 = this.f321402d;
            if (a0Var2 == null) {
                kotlin.jvm.internal.o.o("timelineVM");
                throw null;
            }
            m0 m0VarP = a0Var2.p(segmentID);
            if (m0VarP != null && rectB.width() > 0) {
                int iWidth = screenVisibleRect.width();
                int i16 = screenVisibleRect.left;
                int i17 = screenVisibleRect.right;
                int i18 = rectB.left;
                while (i18 < rectB.right) {
                    int width = b().getWidth() + i18;
                    double d16 = i18;
                    OffsetRange offsetRange = new OffsetRange(d16, width - d16);
                    MJTimeRange mJTimeRangeF = f(segmentID, offsetRange);
                    r rVar = new r(segmentID, mJTimeRangeF);
                    int i19 = i16 - iWidth;
                    ConcurrentHashMap concurrentHashMap = this.f321407i;
                    if (width <= i19 || i18 >= i17 + iWidth) {
                        if (concurrentHashMap.containsKey(rVar)) {
                            q qVar = (q) concurrentHashMap.get(rVar);
                            if (qVar == null || (k0Var = qVar.f321411a) == null) {
                                return;
                            }
                            if ((!k0Var.equals(k0.f29950b)) && !k0Var.equals(k0.f29951c)) {
                                k0Var.toString();
                                m0VarP.b(k0Var);
                            }
                            concurrentHashMap.remove(rVar);
                        } else {
                            continue;
                        }
                    } else if (!concurrentHashMap.containsKey(rVar)) {
                        concurrentHashMap.put(rVar, new q(null, mJTimeRangeF, null, null));
                        k0 k0VarD = m0VarP.d(mJTimeRangeF, new m(this, rVar, segmentID, offsetRange));
                        Objects.toString(k0VarD);
                        segmentID.toString();
                        offsetRange.toString();
                        o.c(mJTimeRangeF);
                        q qVar2 = (q) concurrentHashMap.get(rVar);
                        if (qVar2 != null) {
                            qVar2.f321411a = k0VarD;
                        }
                    }
                    i18 = width;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.maas.model.time.MJTimeRange f(com.tencent.maas.base.MJID r11, com.tencent.maas.moviecomposing.layout.OffsetRange r12) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oq0.n.f(com.tencent.maas.base.MJID, com.tencent.maas.moviecomposing.layout.OffsetRange):com.tencent.maas.model.time.MJTimeRange");
    }
}
