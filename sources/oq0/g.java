package oq0;

import android.graphics.Bitmap;
import android.util.Size;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.m0;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import pq0.a0;

/* loaded from: classes12.dex */
public final class g {

    /* renamed from: a */
    public final a0 f321376a;

    /* renamed from: b */
    public final Size f321377b;

    /* renamed from: c */
    public final a f321378c;

    /* renamed from: d */
    public final x0 f321379d;

    /* renamed from: e */
    public final ConcurrentHashMap f321380e;

    public g(a0 timelineVM, Size thumbnailSize, a coverThumbnailProviderCallback, x0 mainScope) {
        kotlin.jvm.internal.o.g(timelineVM, "timelineVM");
        kotlin.jvm.internal.o.g(thumbnailSize, "thumbnailSize");
        kotlin.jvm.internal.o.g(coverThumbnailProviderCallback, "coverThumbnailProviderCallback");
        kotlin.jvm.internal.o.g(mainScope, "mainScope");
        this.f321376a = timelineVM;
        this.f321377b = thumbnailSize;
        this.f321378c = coverThumbnailProviderCallback;
        this.f321379d = mainScope;
        this.f321380e = new ConcurrentHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(oq0.g r8, com.tencent.maas.base.MJID r9, kotlin.coroutines.Continuation r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof oq0.d
            if (r0 == 0) goto L16
            r0 = r10
            oq0.d r0 = (oq0.d) r0
            int r1 = r0.f321369f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f321369f = r1
            goto L1b
        L16:
            oq0.d r0 = new oq0.d
            r0.<init>(r8, r10)
        L1b:
            java.lang.Object r10 = r0.f321367d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f321369f
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L42
            goto L42
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            kotlin.ResultKt.throwOnFailure(r10)
            pq0.a0 r10 = r8.f321376a
            com.tencent.maas.moviecomposing.m0 r2 = r10.p(r9)
            if (r2 == 0) goto L44
            r8.b(r9)
        L42:
            r1 = r3
            goto L85
        L44:
            pq0.v r10 = r10.f329777g
            pq0.r r10 = r10.g(r9)
            r2 = 0
            if (r10 == 0) goto L50
            com.tencent.maas.moviecomposing.segments.Segment r10 = r10.f329847a
            goto L51
        L50:
            r10 = r2
        L51:
            boolean r5 = r10 instanceof com.tencent.maas.moviecomposing.segments.ClipSegment
            if (r5 == 0) goto L58
            com.tencent.maas.moviecomposing.segments.ClipSegment r10 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r10
            goto L59
        L58:
            r10 = r2
        L59:
            if (r10 != 0) goto L5c
            goto L42
        L5c:
            bg.m r5 = bg.m.ImageClip
            bg.m r6 = bg.m.VideoClip
            bg.m r7 = bg.m.MovieClip
            bg.m[] r5 = new bg.m[]{r5, r6, r7}
            bg.m r6 = r10.C()
            java.lang.String r7 = "getSegmentType(...)"
            kotlin.jvm.internal.o.f(r6, r7)
            boolean r5 = ph5.z.E(r5, r6)
            if (r5 != 0) goto L76
            goto L42
        L76:
            kotlinx.coroutines.o0 r5 = kotlinx.coroutines.p1.f293216c     // Catch: java.lang.Exception -> L42
            oq0.e r6 = new oq0.e     // Catch: java.lang.Exception -> L42
            r6.<init>(r10, r8, r9, r2)     // Catch: java.lang.Exception -> L42
            r0.f321369f = r4     // Catch: java.lang.Exception -> L42
            java.lang.Object r8 = kotlinx.coroutines.l.g(r5, r6, r0)     // Catch: java.lang.Exception -> L42
            if (r8 != r1) goto L42
        L85:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oq0.g.a(oq0.g, com.tencent.maas.base.MJID, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        m0 m0VarP = this.f321376a.p(segmentID);
        if (m0VarP == null) {
            kotlinx.coroutines.l.d(this.f321379d, null, null, new b(this, segmentID, null), 3, null);
        } else {
            m0VarP.d(e(segmentID), new c(this, segmentID));
        }
    }

    public final Bitmap c(Bitmap bitmap) {
        Size size = this.f321377b;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (height == 0 || width == 0) {
            return null;
        }
        try {
            int width2 = (width - size.getWidth()) / 2;
            if (width2 < 0) {
                width2 = 0;
            }
            int height2 = (height - size.getHeight()) / 2;
            if (height2 < 0) {
                height2 = 0;
            }
            int width3 = size.getWidth();
            int height3 = size.getHeight();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height3));
            arrayList.add(Integer.valueOf(width3));
            arrayList.add(Integer.valueOf(height2));
            arrayList.add(Integer.valueOf(width2));
            arrayList.add(bitmap);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/timeline/thumbnail/MJCoverThumbnailProvider", "getCenterCropBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/mj_publisher/finder/movie_composing/timeline/thumbnail/MJCoverThumbnailProvider", "getCenterCropBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            return bitmapCreateBitmap;
        } catch (Exception e16) {
            m2.e("MJCoverThumbnailProvider", "getCenterCropBitmap: ", e16);
            return null;
        }
    }

    public final p d(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        if (this.f321376a.h(segmentID)) {
            return (p) this.f321380e.get(segmentID);
        }
        return null;
    }

    public final MJTimeRange e(MJID mjid) {
        MJTimeRange mJTimeRangeJ;
        MJTimeRange mJTimeRange = new MJTimeRange(MJTime.ZeroTime, MJTime.fromSeconds(1.0d));
        pq0.r rVarK = this.f321376a.K(mjid);
        return rVarK == null ? mJTimeRange : (rVarK.f329849c == bg.m.ImageClip || (mJTimeRangeJ = rVarK.j()) == null) ? mJTimeRange : new MJTimeRange(mJTimeRangeJ.getStartTime(), MJTime.fromSeconds(1.0d));
    }

    public final void f(MJID segmentID) {
        String strE0;
        bg.m mVar;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        ConcurrentHashMap concurrentHashMap = this.f321380e;
        if (concurrentHashMap.containsKey(segmentID)) {
            p pVar = (p) concurrentHashMap.get(segmentID);
            if ((pVar != null ? pVar.f321409a : null) != null) {
                return;
            }
        }
        a0 a0Var = this.f321376a;
        pq0.r rVarK = a0Var.K(segmentID);
        Segment segment = rVarK != null ? rVarK.f329847a : null;
        ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
        if (clipSegment != null) {
            Timeline timelineD = clipSegment.D();
            strE0 = timelineD != null ? ClipSegment.E0(clipSegment, timelineD) : "";
        } else {
            strE0 = null;
        }
        String str = strE0 != null ? strE0 : "";
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            pq0.r rVarK2 = a0Var.K(segmentID);
            if (rVarK2 == null || (mVar = rVarK2.f329849c) == null) {
                mVar = bg.m.None;
            }
            if (mVar == bg.m.MovieClip || mVar == bg.m.VideoClip) {
                if (str.length() > 0) {
                    kotlinx.coroutines.l.d(this.f321379d, p1.f293216c, null, new f(this, segmentID, str, null), 2, null);
                }
            }
        }
    }
}
