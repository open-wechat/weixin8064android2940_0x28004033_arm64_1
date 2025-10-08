package pq0;

import android.graphics.PointF;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.CaptionItem;
import com.tencent.maas.moviecomposing.segments.CaptionSegment;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.n0;
import wq4.m34;

/* loaded from: classes6.dex */
public final class b extends f {

    /* renamed from: p */
    public final CaptionSegment f329797p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(CaptionSegment captionSegment) {
        super(captionSegment);
        kotlin.jvm.internal.o.g(captionSegment, "captionSegment");
        this.f329797p = captionSegment;
    }

    public final String A() {
        CaptionSegment captionSegment = this.f329797p;
        captionSegment.getClass();
        Timeline timelineD = captionSegment.D();
        String strF0 = timelineD != null ? CaptionSegment.F0(captionSegment, timelineD) : "";
        kotlin.jvm.internal.o.f(strF0, "getMainCaptionLanguage(...)");
        return strF0;
    }

    public final String B() {
        CaptionSegment captionSegment = this.f329797p;
        captionSegment.getClass();
        Timeline timelineD = captionSegment.D();
        if (timelineD != null) {
            return CaptionSegment.B0(captionSegment, timelineD);
        }
        return null;
    }

    public final boolean C(LinkedList sentences, String language, boolean z16) {
        kotlin.jvm.internal.o.g(sentences, "sentences");
        kotlin.jvm.internal.o.g(language, "language");
        m2.j("CaptionSegmentViewModel", "initLanguage, segmentID: " + this.f329848b + ", language: " + language + ", isMainLanguage: " + z16, null);
        if (language.length() == 0) {
            m2.e("CaptionSegmentViewModel", "init language, empty language", null);
            return false;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(sentences, 10));
        Iterator it = sentences.iterator();
        while (it.hasNext()) {
            m34 m34Var = (m34) it.next();
            MJTime mJTimeFromMilliseconds = MJTime.fromMilliseconds(m34Var.f404631d);
            kotlin.jvm.internal.o.f(mJTimeFromMilliseconds, "fromMilliseconds(...)");
            MJTime mJTimeFromMilliseconds2 = MJTime.fromMilliseconds(m34Var.f404632e);
            kotlin.jvm.internal.o.f(mJTimeFromMilliseconds2, "fromMilliseconds(...)");
            m2.j("CaptionSegmentViewModel", "initLanguage, text: " + m34Var.f404633f + ", timeRange: " + mJTimeFromMilliseconds.toSeconds() + ", " + mJTimeFromMilliseconds2.toSeconds(), null);
            arrayList.add(new CaptionItem(m34Var.f404633f, new MJTimeRange(mJTimeFromMilliseconds, mJTimeFromMilliseconds2)));
        }
        CaptionSegment captionSegment = this.f329797p;
        if (z16) {
            captionSegment.getClass();
            Timeline timelineD = captionSegment.D();
            if (timelineD != null) {
                CaptionSegment.y0(captionSegment, language, timelineD);
            }
        } else {
            captionSegment.getClass();
            Timeline timelineD2 = captionSegment.D();
            if (timelineD2 != null) {
                CaptionSegment.H0(captionSegment, language, timelineD2);
            }
        }
        captionSegment.getClass();
        Boolean boolG0 = Boolean.FALSE;
        Timeline timelineD3 = captionSegment.D();
        if (timelineD3 != null) {
            boolG0 = CaptionSegment.G0(captionSegment, arrayList, language, timelineD3);
        }
        return boolG0.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean D(pq0.a0 r6) {
        /*
            r5 = this;
            pq0.v r6 = r6.f329777g
            java.util.List r6 = r6.f329860h
            boolean r0 = r6 instanceof java.util.Collection
            r1 = 0
            if (r0 == 0) goto L11
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L11
            goto La5
        L11:
            java.util.Iterator r6 = r6.iterator()
        L15:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto La5
            java.lang.Object r0 = r6.next()
            pq0.b r0 = (pq0.b) r0
            com.tencent.maas.base.MJID r2 = r0.f329848b
            com.tencent.maas.base.MJID r3 = r5.f329848b
            boolean r2 = kotlin.jvm.internal.o.b(r2, r3)
            r3 = 1
            if (r2 == 0) goto L2f
        L2c:
            r0 = r1
            goto La2
        L2f:
            lq0.a r2 = r5.f329814j
            int r2 = r2.ordinal()
            if (r2 == 0) goto L75
            if (r2 == r3) goto L68
            r4 = 2
            if (r2 != r4) goto L62
            com.tencent.maas.model.time.MJTimeRange r2 = r0.i()
            com.tencent.maas.model.time.MJTimeRange r4 = r5.i()
            com.tencent.maas.model.time.MJTime r4 = r4.getEndTime()
            boolean r2 = r2.containsTime(r4)
            if (r2 == 0) goto L2c
            com.tencent.maas.model.time.MJTime r0 = r0.h()
            com.tencent.maas.model.time.MJTimeRange r2 = r5.i()
            com.tencent.maas.model.time.MJTime r2 = r2.getEndTime()
            boolean r0 = r0.equalsTo(r2)
            if (r0 == 0) goto L2c
        L60:
            r0 = r3
            goto La2
        L62:
            oh5.j r6 = new oh5.j
            r6.<init>()
            throw r6
        L68:
            com.tencent.maas.model.time.MJTimeRange r0 = r0.i()
            com.tencent.maas.model.time.MJTime r2 = r5.h()
            boolean r0 = r0.containsTime(r2)
            goto La2
        L75:
            com.tencent.maas.model.time.MJTimeRange r2 = r0.i()
            com.tencent.maas.model.time.MJTime r2 = r2.getStartTime()
            com.tencent.maas.model.time.MJTimeRange r4 = r5.i()
            com.tencent.maas.model.time.MJTime r4 = r4.getEndTime()
            boolean r2 = r2.smallThan(r4)
            if (r2 == 0) goto L2c
            com.tencent.maas.model.time.MJTimeRange r0 = r0.i()
            com.tencent.maas.model.time.MJTime r0 = r0.getEndTime()
            com.tencent.maas.model.time.MJTimeRange r2 = r5.i()
            com.tencent.maas.model.time.MJTime r2 = r2.getStartTime()
            boolean r0 = r0.bigThan(r2)
            if (r0 == 0) goto L2c
            goto L60
        La2:
            if (r0 == 0) goto L15
            r1 = r3
        La5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.b.D(pq0.a0):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean E(android.graphics.Rect r8, pq0.a0 r9, mq0.h r10) {
        /*
            r7 = this;
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            pq0.v r9 = r9.f329777g
            java.util.List r9 = r9.f329860h
            boolean r1 = r9 instanceof java.util.Collection
            r2 = 0
            if (r1 == 0) goto L16
            boolean r1 = r9.isEmpty()
            if (r1 == 0) goto L16
            goto L92
        L16:
            java.util.Iterator r9 = r9.iterator()
        L1a:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L92
            java.lang.Object r1 = r9.next()
            pq0.b r1 = (pq0.b) r1
            com.tencent.maas.base.MJID r3 = r1.f329848b
            com.tencent.maas.base.MJID r4 = r7.f329848b
            boolean r3 = kotlin.jvm.internal.o.b(r3, r4)
            r4 = 1
            if (r3 == 0) goto L33
        L31:
            r1 = r2
            goto L8f
        L33:
            com.tencent.maas.base.MJID r1 = r1.f329848b
            android.graphics.Rect r1 = r10.b(r1, r2)
            r0.set(r1)
            lq0.a r1 = r7.f329814j
            int r1 = r1.ordinal()
            if (r1 == 0) goto L76
            if (r1 == r4) goto L62
            r3 = 2
            if (r1 != r3) goto L5c
            int r1 = r0.left
            int r3 = r8.right
            if (r1 > r3) goto L53
            int r5 = r0.right
            if (r5 >= r3) goto L74
        L53:
            int r5 = r8.left
            if (r1 < r5) goto L31
            int r1 = r0.right
            if (r1 > r3) goto L31
            goto L74
        L5c:
            oh5.j r8 = new oh5.j
            r8.<init>()
            throw r8
        L62:
            int r1 = r0.left
            int r3 = r8.left
            if (r1 > r3) goto L6c
            int r5 = r0.right
            if (r5 >= r3) goto L74
        L6c:
            if (r1 < r3) goto L31
            int r1 = r0.right
            int r3 = r8.right
            if (r1 > r3) goto L31
        L74:
            r1 = r4
            goto L8f
        L76:
            int r1 = r0.left
            int r3 = r8.left
            if (r1 > r3) goto L80
            int r5 = r0.right
            if (r5 >= r3) goto L74
        L80:
            int r5 = r8.right
            if (r1 > r5) goto L88
            int r6 = r0.right
            if (r6 >= r5) goto L74
        L88:
            if (r1 < r3) goto L31
            int r1 = r0.right
            if (r1 > r5) goto L31
            goto L74
        L8f:
            if (r1 == 0) goto L1a
            r2 = r4
        L92:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.b.E(android.graphics.Rect, pq0.a0, mq0.h):boolean");
    }

    public final boolean F(String colorStyleID) {
        kotlin.jvm.internal.o.g(colorStyleID, "colorStyleID");
        CaptionSegment captionSegment = this.f329797p;
        captionSegment.getClass();
        Boolean boolC0 = Boolean.FALSE;
        Timeline timelineD = captionSegment.D();
        if (timelineD != null) {
            boolC0 = CaptionSegment.C0(captionSegment, colorStyleID, timelineD);
        }
        return boolC0.booleanValue();
    }

    public final boolean G(String fontName) {
        kotlin.jvm.internal.o.g(fontName, "fontName");
        CaptionSegment captionSegment = this.f329797p;
        captionSegment.getClass();
        Boolean boolW0 = Boolean.FALSE;
        Timeline timelineD = captionSegment.D();
        if (timelineD != null) {
            boolW0 = CaptionSegment.w0(captionSegment, fontName, timelineD);
        }
        return boolW0.booleanValue();
    }

    public final boolean H(String materialID) {
        kotlin.jvm.internal.o.g(materialID, "materialID");
        CaptionSegment captionSegment = this.f329797p;
        captionSegment.getClass();
        Timeline timelineD = captionSegment.D();
        String strM0 = timelineD != null ? CaptionSegment.M0(captionSegment, timelineD) : "";
        captionSegment.getClass();
        Timeline timelineD2 = captionSegment.D();
        String strL0 = timelineD2 != null ? CaptionSegment.L0(captionSegment, timelineD2) : "";
        captionSegment.getClass();
        Boolean boolI0 = Boolean.FALSE;
        Timeline timelineD3 = captionSegment.D();
        boolean zBooleanValue = (timelineD3 != null ? CaptionSegment.z0(captionSegment, materialID, timelineD3) : boolI0).booleanValue();
        boolean zF = F(strM0);
        captionSegment.getClass();
        Timeline timelineD4 = captionSegment.D();
        if (timelineD4 != null) {
            boolI0 = CaptionSegment.I0(captionSegment, strL0, timelineD4);
        }
        return zBooleanValue && zF && boolI0.booleanValue();
    }

    public final boolean I(String text, String language, MJTime time) {
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(language, "language");
        kotlin.jvm.internal.o.g(time, "time");
        List listT0 = n0.T0(y(language));
        CaptionItem captionItemX = x(language, time);
        int i16 = 0;
        if (captionItemX == null) {
            return false;
        }
        CaptionItem captionItem = new CaptionItem(text, captionItemX.getTimeRange());
        ArrayList arrayList = (ArrayList) listT0;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((CaptionItem) it.next()).getTimeRange().containsTime(time)) {
                break;
            }
            i16++;
        }
        if (i16 != -1) {
            arrayList.remove(i16);
        }
        arrayList.add(captionItem);
        CaptionSegment captionSegment = this.f329797p;
        captionSegment.getClass();
        Boolean boolG0 = Boolean.FALSE;
        Timeline timelineD = captionSegment.D();
        if (timelineD != null) {
            boolG0 = CaptionSegment.G0(captionSegment, listT0, language, timelineD);
        }
        return boolG0.booleanValue();
    }

    @Override // pq0.f
    public PointF s() {
        return new PointF(0.5f, 0.76f);
    }

    @Override // pq0.f
    public PointF t() {
        return new PointF(0.5f, 0.75f);
    }

    public final CaptionItem x(String language, MJTime time) {
        Object next;
        kotlin.jvm.internal.o.g(language, "language");
        kotlin.jvm.internal.o.g(time, "time");
        Iterator it = y(language).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((CaptionItem) next).getTimeRange().containsTime(time.sub(h()))) {
                break;
            }
        }
        return (CaptionItem) next;
    }

    public final List y(String str) {
        CaptionSegment captionSegment = this.f329797p;
        captionSegment.getClass();
        CaptionItem[] captionItemArrD0 = new CaptionItem[0];
        Timeline timelineD = captionSegment.D();
        if (timelineD != null) {
            captionItemArrD0 = CaptionSegment.D0(captionSegment, str, timelineD);
        }
        return ph5.z.u0(captionItemArrD0);
    }

    public final String z(String str) {
        if (str == null) {
            return null;
        }
        List listY = y(str);
        if (listY.isEmpty()) {
            return null;
        }
        return n0.e0(listY, "", null, null, 0, null, a.f329770d, 30, null);
    }
}
