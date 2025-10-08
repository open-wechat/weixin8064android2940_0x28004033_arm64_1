package rq0;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.PointF;
import android.util.SizeF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.AspectRatio;
import com.tencent.maas.moviecomposing.ExportSession;
import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.Storyline;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.uic.MovieComposingConfig;
import com.tencent.mm.mj_publisher.finder.widgets.MovieComposingPlayerCoverView;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingAspectRatioMinValue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c5 extends ao0.p {
    public final oh5.g A;
    public final oh5.g B;
    public MovieComposingConfig C;
    public final ArrayList D;
    public View E;
    public WeakReference F;
    public FrameLayout G;
    public FrameLayout H;
    public FrameLayout I;

    /* renamed from: J */
    public FrameLayout f347826J;
    public View K;
    public ImageView L;
    public TextView M;
    public ViewGroup N;
    public final ao0.z P;
    public final oh5.g Q;
    public final oh5.g R;
    public final oh5.g S;
    public final oh5.g T;
    public final oh5.g U;
    public final oh5.g V;
    public final oh5.g W;
    public com.tencent.maas.moviecomposing.c X;
    public volatile ExportSession Y;
    public com.tencent.mm.ui.widget.dialog.r3 Z;

    /* renamed from: l1 */
    public final oh5.g f347827l1;

    /* renamed from: p0 */
    public final sq0.e f347828p0;

    /* renamed from: p1 */
    public final oh5.g f347829p1;

    /* renamed from: q1 */
    public final com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.m f347830q1;

    /* renamed from: r1 */
    public final zn0.c f347831r1;

    /* renamed from: w */
    public volatile p1 f347832w;

    /* renamed from: x */
    public final kotlinx.coroutines.x0 f347833x;

    /* renamed from: x0 */
    public final oh5.g f347834x0;

    /* renamed from: y */
    public volatile kotlinx.coroutines.q2 f347835y;

    /* renamed from: y0 */
    public final oh5.g f347836y0;

    /* renamed from: z */
    public final t3 f347837z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f347832w = p1.f348233d;
        this.f347833x = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.y(1).plus(kotlinx.coroutines.r3.a(null, 1, null)));
        this.f347837z = new t3(this);
        this.A = oh5.h.a(new m2(this));
        this.B = oh5.h.a(new y1(this));
        this.D = new ArrayList();
        this.P = new ao0.z();
        this.Q = oh5.h.a(new x4(this));
        this.R = oh5.h.a(new u4(this));
        this.S = oh5.h.a(new c2(this));
        this.T = oh5.h.a(new h3(this));
        this.U = oh5.h.a(new u3(this, activity));
        this.V = oh5.h.a(new g3(this));
        this.W = oh5.h.a(new e3(this));
        this.f347828p0 = new sq0.e(getContext(), new i2(this));
        this.f347834x0 = oh5.h.a(new w3(this));
        this.f347836y0 = oh5.h.a(new f3(activity));
        this.f347827l1 = oh5.h.a(new c4(this));
        this.f347829p1 = oh5.h.a(new v3(this));
        this.f347830q1 = new d2(this);
        this.f347831r1 = new zn0.c();
    }

    public static final void O3(c5 c5Var) {
        pq0.a0 a0Var;
        Timeline timelineI4 = c5Var.L3().i4();
        if (timelineI4 == null) {
            return;
        }
        MJTime mJTimeL = timelineI4.l();
        kotlin.jvm.internal.o.f(mJTimeL, "getDuration(...)");
        if (mJTimeL.toSeconds() < 6.0d && (a0Var = c5Var.L3().f348262w) != null) {
            List list = a0Var.f329777g.f329857e;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (true) {
                pq0.c cVar = null;
                if (!it.hasNext()) {
                    break;
                }
                pq0.r rVar = (pq0.r) it.next();
                if (rVar.f329849c == bg.m.ImageClip && (rVar instanceof pq0.c)) {
                    cVar = (pq0.c) rVar;
                }
                if (cVar != null) {
                    arrayList.add(cVar);
                }
            }
            pq0.a0 a0Var2 = c5Var.L3().f348262w;
            if (a0Var2 != null) {
                List list2 = a0Var2.f329777g.f329857e;
                ArrayList arrayList2 = new ArrayList();
                Iterator it5 = ((ArrayList) list2).iterator();
                while (it5.hasNext()) {
                    pq0.r rVar2 = (pq0.r) it5.next();
                    bg.m mVar = rVar2.f329849c;
                    pq0.c cVar2 = ((mVar == bg.m.MovieClip || mVar == bg.m.VideoClip) && (rVar2 instanceof pq0.c)) ? (pq0.c) rVar2 : null;
                    if (cVar2 != null) {
                        arrayList2.add(cVar2);
                    }
                }
                Iterator it6 = arrayList2.iterator();
                double seconds = 0.0d;
                while (it6.hasNext()) {
                    seconds += ((pq0.c) it6.next()).f().toSeconds();
                }
                MJTime mJTimeB = timelineI4.b(MJTime.fromSeconds((6.0d - seconds) / arrayList.size()));
                kotlin.jvm.internal.o.f(mJTimeB, "alignTimeToVideoFrameBoundaryForward(...)");
                Iterator it7 = arrayList.iterator();
                while (it7.hasNext()) {
                    ((pq0.c) it7.next()).v(mJTimeB);
                }
            }
        }
    }

    public static final Object P3(c5 c5Var, AudioCacheInfo audioCacheInfo, Continuation continuation) {
        c5Var.getClass();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new q1(c5Var, audioCacheInfo, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object Q3(rq0.c5 r4, kotlinx.coroutines.q2 r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof rq0.u1
            if (r0 == 0) goto L16
            r0 = r7
            rq0.u1 r0 = (rq0.u1) r0
            int r1 = r0.f348373h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f348373h = r1
            goto L1b
        L16:
            rq0.u1 r0 = new rq0.u1
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r4 = r0.f348371f
            uh5.a r7 = uh5.a.f373049d
            int r1 = r0.f348373h
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L3b
            if (r1 != r3) goto L33
            java.lang.Object r5 = r0.f348370e
            kotlinx.coroutines.q2 r5 = (kotlinx.coroutines.q2) r5
            java.lang.Object r6 = r0.f348369d
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Throwable -> L5b
            goto L56
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L5b
            if (r5 == 0) goto L55
            boolean r4 = r5.a()     // Catch: java.lang.Throwable -> L5b
            if (r4 == 0) goto L56
            r0.f348369d = r6     // Catch: java.lang.Throwable -> L5b
            r0.f348370e = r5     // Catch: java.lang.Throwable -> L5b
            r0.f348373h = r3     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r4 = kotlinx.coroutines.u2.d(r5, r0)     // Catch: java.lang.Throwable -> L5b
            if (r4 != r7) goto L56
            goto L8b
        L55:
            r5 = r2
        L56:
            java.lang.Object r4 = kotlin.Result.m311constructorimpl(r5)     // Catch: java.lang.Throwable -> L5b
            goto L66
        L5b:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m311constructorimpl(r4)
        L66:
            java.lang.Throwable r4 = kotlin.Result.m314exceptionOrNullimpl(r4)
            if (r4 == 0) goto L89
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r6)
            java.lang.String r6 = " cancelAndJoinSafely error: "
            r5.append(r6)
            java.lang.String r4 = r4.getMessage()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "MovieComp.MainComposingUIC"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r4, r2)
        L89:
            oh5.f0 r7 = oh5.f0.f319900a
        L8b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.c5.Q3(rq0.c5, kotlinx.coroutines.q2, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:240:0x03d2, B:253:0x0404], limit reached: 129 */
    /* JADX WARN: Path cross not found for [B:246:0x03ea, B:253:0x0404], limit reached: 129 */
    /* JADX WARN: Removed duplicated region for block: B:142:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:268:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v31, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r1v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object, kotlinx.coroutines.e1] */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:186:0x0243 -> B:259:0x044f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:198:0x02a8 -> B:259:0x044f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:215:0x0338 -> B:258:0x043e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:217:0x035a -> B:219:0x035e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object R3(rq0.c5 r28, kotlin.coroutines.Continuation r29) {
        /*
            Method dump skipped, instructions count: 1123
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.c5.R3(rq0.c5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0063  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x00c4 -> B:92:0x00c7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object S3(rq0.c5 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.c5.S3(rq0.c5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void T3(c5 c5Var) {
        Timeline timelineI4;
        Storyline storyline;
        Segment[] segmentArrL;
        float fDoubleValue;
        AspectRatio aspectRatioO1;
        Timeline timelineI42 = c5Var.L3().i4();
        if (timelineI42 == null || (timelineI4 = c5Var.L3().i4()) == null || (storyline = timelineI4.f29855a) == null || (segmentArrL = storyline.l()) == null) {
            return;
        }
        for (Segment segment : segmentArrL) {
            ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
            double dQ = timelineI42.q();
            Double dValueOf = (clipSegment == null || (aspectRatioO1 = clipSegment.o1()) == null) ? null : Double.valueOf(aspectRatioO1.f29812b);
            if (clipSegment != null && dValueOf != null && ao0.i0.a(clipSegment)) {
                js0.m0 m0Var = (js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class));
                m0Var.getClass();
                float fPa = !zj0.h0.na(m0Var, false, 1, null) ? 0.0f : ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Pa(new RepairerConfigMovieComposingAspectRatioMinValue());
                float fMa = ((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).ma();
                if (dValueOf.doubleValue() < fPa) {
                    fDoubleValue = (float) (dQ / dValueOf.doubleValue());
                } else {
                    double d16 = fMa;
                    fDoubleValue = dValueOf.doubleValue() > d16 ? (float) (dValueOf.doubleValue() / d16) : 1.0f;
                }
                clipSegment.t0(new PointF(clipSegment.o0().x * fDoubleValue, clipSegment.o0().y * fDoubleValue));
            }
        }
    }

    public static final mo0.e U3(c5 c5Var) {
        return (mo0.e) ((oh5.n) c5Var.f347836y0).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object V3(rq0.c5 r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof rq0.n2
            if (r0 == 0) goto L16
            r0 = r8
            rq0.n2 r0 = (rq0.n2) r0
            int r1 = r0.f348161g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f348161g = r1
            goto L1b
        L16:
            rq0.n2 r0 = new rq0.n2
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.f348159e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f348161g
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L36
            if (r2 != r4) goto L2e
            kotlin.ResultKt.throwOnFailure(r8)
            goto L86
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.f348158d
            rq0.c5 r6 = (rq0.c5) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L72
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            com.tencent.mm.vfs.r6 r8 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r7 = com.tencent.mm.vfs.z7.a(r7)
            r8.<init>(r7)
            boolean r7 = r8.m()
            if (r7 == 0) goto L53
            r8.l()
        L53:
            r6.C4()
            r6.g4()
            r7 = 0
            int[] r7 = new int[r7]
            rq0.h4 r8 = new rq0.h4
            r2 = 2131771443(0x7f104033, float:1.9174217E38)
            r8.<init>(r6, r2, r7, r3)
            r6.v4(r8)
            r0.f348158d = r6
            r0.f348161g = r5
            java.lang.Object r7 = r6.E4(r0)
            if (r7 != r1) goto L72
            goto L88
        L72:
            kotlinx.coroutines.o0 r7 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r7 = kotlinx.coroutines.internal.b0.f293133a
            rq0.o2 r8 = new rq0.o2
            r8.<init>(r6, r3)
            r0.f348158d = r3
            r0.f348161g = r4
            java.lang.Object r6 = kotlinx.coroutines.l.g(r7, r8, r0)
            if (r6 != r1) goto L86
            goto L88
        L86:
            oh5.f0 r1 = oh5.f0.f319900a
        L88:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.c5.V3(rq0.c5, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object W3(rq0.c5 r4, kotlinx.coroutines.q2 r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof rq0.z2
            if (r0 == 0) goto L16
            r0 = r7
            rq0.z2 r0 = (rq0.z2) r0
            int r1 = r0.f348539h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f348539h = r1
            goto L1b
        L16:
            rq0.z2 r0 = new rq0.z2
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r4 = r0.f348537f
            uh5.a r7 = uh5.a.f373049d
            int r1 = r0.f348539h
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L3b
            if (r1 != r3) goto L33
            java.lang.Object r5 = r0.f348536e
            kotlinx.coroutines.q2 r5 = (kotlinx.coroutines.q2) r5
            java.lang.Object r6 = r0.f348535d
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Throwable -> L5e
            goto L59
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L5e
            if (r5 == 0) goto L58
            boolean r4 = r5.a()     // Catch: java.lang.Throwable -> L5e
            if (r4 == 0) goto L59
            r0.f348535d = r6     // Catch: java.lang.Throwable -> L5e
            r0.f348536e = r5     // Catch: java.lang.Throwable -> L5e
            r0.f348539h = r3     // Catch: java.lang.Throwable -> L5e
            r4 = r5
            kotlinx.coroutines.b3 r4 = (kotlinx.coroutines.b3) r4     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r4 = r4.S(r0)     // Catch: java.lang.Throwable -> L5e
            if (r4 != r7) goto L59
            goto L8e
        L58:
            r5 = r2
        L59:
            java.lang.Object r4 = kotlin.Result.m311constructorimpl(r5)     // Catch: java.lang.Throwable -> L5e
            goto L69
        L5e:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m311constructorimpl(r4)
        L69:
            java.lang.Throwable r4 = kotlin.Result.m314exceptionOrNullimpl(r4)
            if (r4 == 0) goto L8c
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r6)
            java.lang.String r6 = " joinSafely error: "
            r5.append(r6)
            java.lang.String r4 = r4.getMessage()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "MovieComp.MainComposingUIC"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r4, r2)
        L8c:
            oh5.f0 r7 = oh5.f0.f319900a
        L8e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.c5.W3(rq0.c5, kotlinx.coroutines.q2, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object X3(rq0.c5 r22, zn0.g r23, com.tencent.maas.moviecomposing.Timeline r24, com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r25, java.lang.String r26, com.tencent.maas.model.time.MJTime r27, java.lang.String r28, java.lang.String r29, boolean r30, kotlin.coroutines.Continuation r31) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.c5.X3(rq0.c5, zn0.g, com.tencent.maas.moviecomposing.Timeline, com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo, java.lang.String, com.tencent.maas.model.time.MJTime, java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x00a7 -> B:66:0x00aa). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object Y3(rq0.c5 r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.c5.Y3(rq0.c5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void a4(c5 c5Var, String str) {
        kotlinx.coroutines.x0 x0Var = c5Var.f347833x;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        c5Var.f347835y = kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new j3(c5Var, str, null), 2, null);
    }

    public static final Object b4(c5 c5Var, Continuation continuation) {
        p1 p1Var = c5Var.f347832w;
        p1 p1Var2 = p1.f348237h;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (p1Var != p1Var2) {
            com.tencent.mm.sdk.platformtools.m2.e("MovieComp.MainComposingUIC", "releasePlaybackSessionUnderPlaybackState >> but state is " + c5Var.f347832w, null);
        } else {
            c5Var.J4(p1.f348238i);
            c5Var.f347835y = kotlinx.coroutines.l.d(c5Var.getLifecycleScope(), null, null, new d4(c5Var, null), 3, null);
        }
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c4(rq0.c5 r15, com.tencent.maas.moviecomposing.Timeline r16, java.lang.String r17, com.tencent.maas.instamovie.MJExportSettings r18, kotlin.coroutines.Continuation r19) {
        /*
            r0 = r15
            r1 = r19
            r15.getClass()
            boolean r2 = r1 instanceof rq0.l4
            if (r2 == 0) goto L19
            r2 = r1
            rq0.l4 r2 = (rq0.l4) r2
            int r3 = r2.f348116n
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L19
            int r3 = r3 - r4
            r2.f348116n = r3
            goto L1e
        L19:
            rq0.l4 r2 = new rq0.l4
            r2.<init>(r15, r1)
        L1e:
            java.lang.Object r1 = r2.f348114i
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f348116n
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L51
            if (r4 == r6) goto L39
            if (r4 != r5) goto L31
            kotlin.ResultKt.throwOnFailure(r1)
            goto Lbf
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            java.lang.Object r0 = r2.f348112g
            com.tencent.maas.instamovie.MJExportSettings r0 = (com.tencent.maas.instamovie.MJExportSettings) r0
            java.lang.Object r4 = r2.f348111f
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r7 = r2.f348110e
            com.tencent.maas.moviecomposing.Timeline r7 = (com.tencent.maas.moviecomposing.Timeline) r7
            java.lang.Object r8 = r2.f348109d
            rq0.c5 r8 = (rq0.c5) r8
            kotlin.ResultKt.throwOnFailure(r1)
            r9 = r0
            r10 = r7
            r0 = r8
            r8 = r4
            goto L76
        L51:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.o0 r1 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r1 = kotlinx.coroutines.internal.b0.f293133a
            rq0.r4 r4 = new rq0.r4
            r7 = 0
            r4.<init>(r15, r7)
            r2.f348109d = r0
            r7 = r16
            r2.f348110e = r7
            r8 = r17
            r2.f348111f = r8
            r9 = r18
            r2.f348112g = r9
            r2.f348116n = r6
            java.lang.Object r1 = kotlinx.coroutines.l.g(r1, r4, r2)
            if (r1 != r3) goto L75
            goto Lc0
        L75:
            r10 = r7
        L76:
            r7 = r1
            com.tencent.maas.moviecomposing.ExportSession r7 = (com.tencent.maas.moviecomposing.ExportSession) r7
            r2.f348109d = r0
            r2.f348110e = r10
            r2.f348111f = r8
            r2.f348112g = r9
            r2.f348113h = r7
            r2.f348116n = r5
            kotlinx.coroutines.r r1 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r2 = uh5.f.b(r2)
            r1.<init>(r2, r6)
            r1.j()
            rq0.n4 r2 = new rq0.n4
            r2.<init>(r7, r0, r8)
            r1.l(r2)
            kotlin.jvm.internal.f0 r2 = new kotlin.jvm.internal.f0
            r2.<init>()
            r2.f292775d = r6
            com.tencent.maas.moviecomposing.Storyline r4 = r10.f29855a
            com.tencent.maas.model.time.MJTimeRange r11 = r4.n()
            rq0.o4 r12 = new rq0.o4
            r12.<init>(r2, r0)
            rq0.p4 r13 = new rq0.p4
            r13.<init>(r2, r0)
            rq0.q4 r14 = new rq0.q4
            r14.<init>(r1)
            r7.c(r8, r9, r10, r11, r12, r13, r14)
            java.lang.Object r1 = r1.i()
            if (r1 != r3) goto Lbf
            goto Lc0
        Lbf:
            r3 = r1
        Lc0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.c5.c4(rq0.c5, com.tencent.maas.moviecomposing.Timeline, java.lang.String, com.tencent.maas.instamovie.MJExportSettings, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void d4(c5 c5Var) {
        c5Var.getClass();
        c5Var.J4(p1.f348236g);
        c5Var.f347835y = kotlinx.coroutines.l.d(c5Var.getLifecycleScope(), null, null, new s4(c5Var, null), 3, null);
    }

    public static final Object e4(c5 c5Var, boolean z16, boolean z17, Continuation continuation) {
        Object objS = ((kotlinx.coroutines.b3) kotlinx.coroutines.l.d(c5Var.f347833x, null, null, new w4(c5Var, z17, z16, null), 3, null)).S(continuation);
        return objS == uh5.a.f373049d ? objS : oh5.f0.f319900a;
    }

    public static /* synthetic */ void z4(c5 c5Var, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k kVar, Map map, boolean z16, kq0.b bVar, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            map = null;
        }
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        if ((i16 & 8) != 0) {
            bVar = kq0.b.f293544e;
        }
        c5Var.x4(kVar, map, z16, bVar);
    }

    public final Object A4(Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new z3(this, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object B4(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof rq0.a4
            if (r0 == 0) goto L13
            r0 = r6
            rq0.a4 r0 = (rq0.a4) r0
            int r1 = r0.f347766f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f347766f = r1
            goto L18
        L13:
            rq0.a4 r0 = new rq0.a4
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f347764d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f347766f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r6 = kotlinx.coroutines.internal.b0.f293133a
            rq0.b4 r2 = new rq0.b4
            r4 = 0
            r2.<init>(r5, r4)
            r0.f347766f = r3
            java.lang.Object r6 = kotlinx.coroutines.l.g(r6, r2, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            java.lang.String r0 = "withContext(...)"
            kotlin.jvm.internal.o.f(r6, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.c5.B4(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void C4() {
        try {
            Result.Companion companion = Result.INSTANCE;
            ExportSession exportSession = this.Y;
            if (exportSession != null) {
                exportSession.b();
            }
            this.Y = null;
            Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }

    public final void D4() {
        com.tencent.mm.sdk.platformtools.m2.j("MovieComp.MainComposingUIC", "reportPreparePlaybackSessionFinished", null);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).cb("SCRecordToMC", "MJShootComposing", ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).ma(), 0);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).cb("SCAssetGenerateToMC", "MJShootComposing", ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).ma(), 0);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).cb("MCImport", "MJShootComposing", "", 0);
    }

    public final Object E4(Continuation continuation) throws Throwable {
        PlaybackSession playbackSessionB4 = G3().b4();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (playbackSessionB4 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MovieComp.MainComposingUIC", "restartPlaybackSession: ", null);
            Object objJ4 = j4(false, G3().Y3(), continuation);
            if (objJ4 == uh5.a.f373049d) {
                return objJ4;
            }
        }
        return f0Var;
    }

    public final void J4(p1 p1Var) {
        if (this.f347832w == p1Var) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MovieComp.MainComposingUIC", "state: " + this.f347832w + " -> " + p1Var, null);
        this.f347832w = p1Var;
        this.f347835y = null;
        kotlinx.coroutines.l.d(getMainScope(), null, null, new t4(this, p1Var, null), 3, null);
    }

    public final boolean K4() {
        pq0.a0 a0Var = L3().f348262w;
        if ((a0Var == null || a0Var.f329771a.b()) ? false : true) {
            i4(false);
            return false;
        }
        Activity context = getContext();
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198335s = c05.b.a(context).getString(R.string.lle);
        aVar.f198338v = c05.b.a(context).getString(R.string.lkr);
        aVar.W = js4.m.a(getContext()).getColor(R.color.acu, null);
        aVar.E = new i4(this);
        aVar.f198339w = c05.b.a(context).getString(R.string.apj);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var2 = aVar.f198329m;
        if (a0Var2 != null) {
            a0Var2.a(g0Var.f198412r);
        }
        g0Var.show();
        return true;
    }

    public final Object L4(String str, Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new k4(this, str, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    public final void M4(boolean z16) {
        ImageView imageView = this.L;
        if (imageView != null) {
            imageView.setVisibility(z16 ? 0 : 8);
        } else {
            kotlin.jvm.internal.o.o("playButton");
            throw null;
        }
    }

    public final void N4(boolean z16) {
        TextView textView = this.M;
        if (textView != null) {
            textView.setVisibility(z16 ? 0 : 8);
        } else {
            kotlin.jvm.internal.o.o("tvPlayerTime");
            throw null;
        }
    }

    public final void f4(float f16, int i16) {
        float width = r4().getWidth();
        float height = ((r4().getHeight() + ((h) N3(h.class)).f347983w) - i16) - M3().S3();
        boolean z16 = f16 > width / height;
        float height2 = r4().getHeight();
        SizeF sizeF = (f16 > (width / height2) ? 1 : (f16 == (width / height2) ? 0 : -1)) > 0 ? new SizeF(width, width / f16) : new SizeF(height2 * f16, height2);
        SizeF sizeF2 = z16 ? new SizeF(width, width / f16) : new SizeF(height * f16, height);
        mr0.b.b(s4(), f16, sizeF.getWidth(), sizeF.getHeight());
        mr0.b.b(q4(), f16, sizeF.getWidth(), sizeF.getHeight());
        mr0.b.b(p4(), f16, sizeF.getWidth(), sizeF.getHeight());
        q4().setTranslationY(0.0f);
        p4().setTranslationY(0.0f);
        q4().setScaleX(1.0f);
        q4().setScaleY(1.0f);
        p4().setScaleX(1.0f);
        p4().setScaleY(1.0f);
        float f17 = (-(height2 - height)) / 2;
        q4().setTranslationY(f17);
        p4().setTranslationY(f17);
        if (!(sizeF.getWidth() == sizeF2.getWidth())) {
            float width2 = sizeF2.getWidth() / sizeF.getWidth();
            q4().setScaleX(width2);
            q4().setScaleY(width2);
            p4().setScaleX(width2);
            p4().setScaleY(width2);
        }
        s4().invalidate();
        s4().requestLayout();
    }

    public final void g4() {
        uq0.k kVar = this.f347828p0.f357926c;
        if (kVar.isShowing()) {
            kVar.dismiss();
        }
    }

    public final Object h4(Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new e2(this, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    public final void i4(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MovieComp.MainComposingUIC", "reportExitMovieComposing", null);
        Timeline timelineI4 = L3().i4();
        if (timelineI4 != null) {
            p5 p5VarE3 = E3();
            int iB4 = L3().b4();
            int iD4 = L3().d4();
            p5VarE3.getClass();
            js0.m7 m7Var = (js0.m7) p5VarE3.O3();
            m7Var.getClass();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.b1(m7Var, timelineI4, iB4, iD4, null), 3, null);
        }
        if (m4().a()) {
            bv4.m mVarC = bv4.n0.c(w00.e.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            w00.e.t2((w00.e) mVarC, "MCToSC", "MJShootComposing", null, 0, 12, null);
        }
        bv4.m mVarC2 = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        w00.e.i4((w00.e) mVarC2, "andr_MJ_Edit_Video_Cancel", null, 2, null);
        kotlinx.coroutines.l.d(getMainScope(), null, null, new f2(this, z16, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00f5 A[Catch: all -> 0x00c9, Exception -> 0x00cd, TRY_LEAVE, TryCatch #14 {Exception -> 0x00cd, all -> 0x00c9, blocks: (B:191:0x00c0, B:202:0x00f1, B:204:0x00f5), top: B:277:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0131 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0177 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0191 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x01a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x01d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x01e5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01fb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x01fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x020d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0226 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v3, types: [ao0.p, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v35, types: [java.lang.Object, rq0.c5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, rq0.c5] */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j4(boolean r19, com.tencent.maas.model.time.MJTime r20, kotlin.coroutines.Continuation r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.c5.j4(boolean, com.tencent.maas.model.time.MJTime, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final yo0.d k4() {
        return (yo0.d) ((oh5.n) this.A).getValue();
    }

    public final TextView l4() {
        return (TextView) ((oh5.n) this.W).getValue();
    }

    public final MovieComposingConfig m4() {
        MovieComposingConfig movieComposingConfig = this.C;
        if (movieComposingConfig != null) {
            return movieComposingConfig;
        }
        kotlin.jvm.internal.o.o("movieComposingConfig");
        throw null;
    }

    public final MovieComposingPlayerCoverView n4() {
        return (MovieComposingPlayerCoverView) this.U.getValue();
    }

    public final jq0.n o4() {
        return (jq0.n) ((oh5.n) this.f347827l1).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        hi3.k.f261943a.c(new hi3.f(m4().f65269p ? 1 : 3));
        if (F3().onBackPressed() || yo0.e.b((yo0.e) ((oh5.n) this.B).getValue(), false, 1, null)) {
            return true;
        }
        K4();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        v4(new k3(this, null));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        kotlinx.coroutines.l.d(getMainScope(), null, null, new q3(this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (((o1) ((oh5.n) this.f8215o).getValue()).f348203w) {
            return;
        }
        kotlinx.coroutines.l.d(this.f347833x, null, null, new y2(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x01cf  */
    @Override // ao0.p, com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onViewCreated(android.view.View r34) {
        /*
            Method dump skipped, instructions count: 1425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.c5.onViewCreated(android.view.View):void");
    }

    public final FrameLayout p4() {
        FrameLayout frameLayout = this.f347826J;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("scalableReferenceContainer");
        throw null;
    }

    public final FrameLayout q4() {
        FrameLayout frameLayout = this.I;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("scalableVideoContainer");
        throw null;
    }

    public final FrameLayout r4() {
        FrameLayout frameLayout = this.G;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("topAreaContainer");
        throw null;
    }

    public final ViewGroup s4() {
        ViewGroup viewGroup = this.N;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("videoContainer");
        throw null;
    }

    public final SizeF t4() {
        return new SizeF(s4().getWidth(), s4().getHeight());
    }

    public final boolean u4() {
        return (((q4().getScaleY() > 1.0f ? 1 : (q4().getScaleY() == 1.0f ? 0 : -1)) == 0) ^ true) || (((q4().getTranslationY() > 0.0f ? 1 : (q4().getTranslationY() == 0.0f ? 0 : -1)) == 0) ^ true);
    }

    public final void v4(di5.l lVar) {
        kotlinx.coroutines.x0 mainScope = getMainScope();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(mainScope, kotlinx.coroutines.internal.b0.f293133a, null, new c3(lVar, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w4() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.c5.w4():void");
    }

    public final void x4(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k panelUIC, Map map, boolean z16, kq0.b entrance) {
        kotlin.jvm.internal.o.g(panelUIC, "panelUIC");
        kotlin.jvm.internal.o.g(entrance, "entrance");
        if (panelUIC.R3()) {
            return;
        }
        if (z16) {
            u0 u0VarC3 = C3();
            u0VarC3.getClass();
            if (u0VarC3.U3().d()) {
                if (entrance == kq0.b.f293545f) {
                    u0VarC3.a4();
                } else {
                    u0VarC3.R3(false);
                }
            }
        }
        yo0.e.c((yo0.e) ((oh5.n) this.B).getValue(), panelUIC, map, new kq0.e(entrance, kq0.d.f293554f), z16 ? this.f347830q1 : null, null, false, 48, null);
    }
}
