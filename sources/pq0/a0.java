package pq0;

import android.util.Size;
import bv4.n0;
import com.tencent.maas.base.MJID;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.ComposingFactory;
import com.tencent.maas.moviecomposing.ComposingSession;
import com.tencent.maas.moviecomposing.Storyline;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.maas.moviecomposing.segments.TransitionDesc;
import com.tencent.maas.moviecomposing.segments.TransitionSegment;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingTransitionDisplayDurationMs;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import js0.m0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import ph5.p0;

/* loaded from: classes6.dex */
public final class a0 {
    public final androidx.lifecycle.j0 A;
    public final androidx.lifecycle.j0 B;
    public final androidx.lifecycle.j0 C;
    public final ConcurrentHashMap D;
    public AudioCacheInfo E;
    public int F;
    public final ArrayList G;
    public final oq0.g H;
    public final e I;

    /* renamed from: a */
    public final ComposingSession f329771a;

    /* renamed from: b */
    public final Timeline f329772b;

    /* renamed from: c */
    public final x0 f329773c;

    /* renamed from: d */
    public final o0 f329774d;

    /* renamed from: e */
    public final xo0.b f329775e;

    /* renamed from: f */
    public final HashMap f329776f;

    /* renamed from: g */
    public final v f329777g;

    /* renamed from: h */
    public final MJTime f329778h;

    /* renamed from: i */
    public final MJTime f329779i;

    /* renamed from: j */
    public final MJTime f329780j;

    /* renamed from: k */
    public final MJTime f329781k;

    /* renamed from: l */
    public final MJTime f329782l;

    /* renamed from: m */
    public xo0.b f329783m;

    /* renamed from: n */
    public final MJTime f329784n;

    /* renamed from: o */
    public final androidx.lifecycle.j0 f329785o;

    /* renamed from: p */
    public final androidx.lifecycle.j0 f329786p;

    /* renamed from: q */
    public final androidx.lifecycle.j0 f329787q;

    /* renamed from: r */
    public final androidx.lifecycle.j0 f329788r;

    /* renamed from: s */
    public final androidx.lifecycle.j0 f329789s;

    /* renamed from: t */
    public final androidx.lifecycle.j0 f329790t;

    /* renamed from: u */
    public final androidx.lifecycle.j0 f329791u;

    /* renamed from: v */
    public final androidx.lifecycle.j0 f329792v;

    /* renamed from: w */
    public final androidx.lifecycle.j0 f329793w;

    /* renamed from: x */
    public final androidx.lifecycle.j0 f329794x;

    /* renamed from: y */
    public final androidx.lifecycle.j0 f329795y;

    /* renamed from: z */
    public final androidx.lifecycle.j0 f329796z;

    public a0(float f16, ComposingSession composingSession, Timeline timeline, List assetPaths, x0 mainScope, o0 uiDispatcher, xo0.b originAspectRatio, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 32) != 0) {
            o0 o0Var = p1.f293214a;
            uiDispatcher = kotlinx.coroutines.internal.b0.f293133a;
        }
        kotlin.jvm.internal.o.g(composingSession, "composingSession");
        kotlin.jvm.internal.o.g(timeline, "timeline");
        kotlin.jvm.internal.o.g(assetPaths, "assetPaths");
        kotlin.jvm.internal.o.g(mainScope, "mainScope");
        kotlin.jvm.internal.o.g(uiDispatcher, "uiDispatcher");
        kotlin.jvm.internal.o.g(originAspectRatio, "originAspectRatio");
        this.f329771a = composingSession;
        this.f329772b = timeline;
        this.f329773c = mainScope;
        this.f329774d = uiDispatcher;
        this.f329775e = originAspectRatio;
        this.f329776f = new HashMap();
        MJTime mJTime = timeline.f29857c;
        kotlin.jvm.internal.o.f(mJTime, "getMinSegmentPreservedDuration(...)");
        this.f329778h = mJTime;
        this.f329779i = MJTime.fromSeconds(0.3d);
        this.f329780j = MJTime.fromSeconds(0.5d);
        this.f329781k = MJTime.fromSeconds(0.3d);
        this.f329782l = MJTime.fromSeconds(60.0d);
        this.f329783m = originAspectRatio;
        ((m0) ((zj0.h0) n0.c(zj0.h0.class))).getClass();
        this.f329784n = MJTime.fromMilliseconds(((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).lb(new RepairerConfigMovieComposingTransitionDisplayDurationMs()));
        this.f329785o = new androidx.lifecycle.j0();
        this.f329786p = new androidx.lifecycle.j0();
        this.f329787q = new androidx.lifecycle.j0(MJTime.InvalidTime);
        this.f329794x = new androidx.lifecycle.j0(lq0.e.f299255d);
        this.f329795y = new androidx.lifecycle.j0();
        this.f329796z = new androidx.lifecycle.j0();
        this.A = new androidx.lifecycle.j0();
        Boolean bool = Boolean.FALSE;
        this.B = new androidx.lifecycle.j0(bool);
        this.C = new androidx.lifecycle.j0(bool);
        this.D = new ConcurrentHashMap();
        ArrayList arrayList = new ArrayList();
        this.G = arrayList;
        float f17 = 48;
        this.H = new oq0.g(this, new Size((int) (js4.m.a(a3.f181960a).getDisplayMetrics().density * f17), (int) (js4.m.a(a3.f181960a).getDisplayMetrics().density * f17)), new y(this), mainScope);
        this.I = new e();
        Storyline storyline = timeline.f29855a;
        kotlin.jvm.internal.o.f(storyline, "getStoryline(...)");
        this.f329777g = new v(storyline);
        boolean z16 = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_finder_mj_publisher_digizoom_default_val, 0) == 1;
        m2.j("TimelineViewModel", "initImageDigiZoom: " + z16, null);
        R(z16);
        timeline.x();
        float f18 = f16 * 60.0f;
        this.f329788r = new androidx.lifecycle.j0(Float.valueOf(f18));
        this.f329789s = new androidx.lifecycle.j0(Float.valueOf(f18));
        this.f329790t = new androidx.lifecycle.j0(Float.valueOf(f18));
        this.f329791u = new androidx.lifecycle.j0(Float.valueOf(f18));
        this.f329792v = new androidx.lifecycle.j0(Float.valueOf(f18));
        this.f329793w = new androidx.lifecycle.j0(Float.valueOf(f18));
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = assetPaths.iterator();
        while (it.hasNext()) {
            String strB = ComposingFactory.b((MJAssetInfo) it.next());
            if (strB != null) {
                arrayList2.add(strB);
            }
        }
        this.G.addAll(arrayList2);
        f0 f0Var = new f0(this);
        d0 d0Var = new d0(this);
        h0 h0Var = new h0(this);
        e0 e0Var = new e0(this);
        lq0.e eVar = lq0.e.f299255d;
        HashMap map = this.f329776f;
        map.put(0, f0Var);
        map.put(1, d0Var);
        map.put(4, d0Var);
        map.put(2, h0Var);
        map.put(5, h0Var);
        map.put(3, e0Var);
        map.put(6, e0Var);
    }

    public final boolean A() {
        r rVarN = n();
        if (!(rVarN != null && rVarN.m())) {
            return false;
        }
        switch (r().ordinal()) {
        }
        return false;
    }

    public final boolean B() {
        String strP = this.f329772b.p("ImageDigiZoomEnabled");
        if (strP == null) {
            if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_finder_mj_publisher_digizoom_default_val, 0) == 1) {
                return true;
            }
        } else {
            String lowerCase = strP.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 49) {
                if (iHashCode != 121) {
                    if (iHashCode != 119527) {
                        if (iHashCode == 3569038 && lowerCase.equals("true")) {
                            return true;
                        }
                    } else if (lowerCase.equals("yes")) {
                        return true;
                    }
                } else if (lowerCase.equals("y")) {
                    return true;
                }
            } else if (lowerCase.equals("1")) {
                return true;
            }
        }
        return false;
    }

    public final boolean C(MJTime time) {
        kotlin.jvm.internal.o.g(time, "time");
        MJTime mJTime = this.I.f329804b;
        return mJTime.isValid() && time.sub(mJTime).bigThan(this.f329782l);
    }

    public final boolean D(MJID segmentID) {
        int iIndexOf;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        v vVar = this.f329777g;
        r rVarG = vVar.g(segmentID);
        if (rVarG == null || (iIndexOf = ((ArrayList) vVar.f329857e).indexOf(rVarG)) < 0) {
            return false;
        }
        ph5.c0.g(vVar.f329857e);
        return iIndexOf == 0;
    }

    public final boolean E(MJID segmentID) {
        int iIndexOf;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        v vVar = this.f329777g;
        r rVarG = vVar.g(segmentID);
        return rVarG != null && (iIndexOf = ((ArrayList) vVar.f329857e).indexOf(rVarG)) >= 0 && iIndexOf == ((ArrayList) vVar.f329857e).size() - 1;
    }

    public final boolean F() {
        MusicSegment musicSegmentM = this.f329772b.f29855a.m();
        if (musicSegmentM == null) {
            return false;
        }
        this.E = null;
        this.F = 0;
        MJID mjid = musicSegmentM.f29972a;
        kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
        return G(mjid, true, lq0.e.f299255d);
    }

    public final boolean G(MJID segmentID, boolean z16, lq0.e targetEditingState) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        kotlin.jvm.internal.o.g(targetEditingState, "targetEditingState");
        if (!h(segmentID)) {
            h(segmentID);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return false;
        }
        this.f329772b.w(segmentID);
        int iOrdinal = targetEditingState.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            r rVarN = n();
            if (rVarN != null) {
                rVarN.f329851e = lq0.b.f299244d;
            }
            M(null);
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        O(targetEditingState);
        if (z16) {
            MJTime mJTime = (MJTime) this.f329786p.getValue();
            if (mJTime == null) {
                mJTime = MJTime.InvalidTime;
            }
            kotlin.jvm.internal.o.d(mJTime);
            i0.a(this, mJTime);
        }
        J(nq0.d.f313321f.a(nq0.d.f313320e), null);
        return true;
    }

    public final void H() {
        androidx.lifecycle.j0 j0Var = this.f329795y;
        p0 p0Var = p0.f327427d;
        EnumSet enumSetOf = EnumSet.of(nq0.d.f313319d);
        kotlin.jvm.internal.o.f(enumSetOf, "of(...)");
        j0Var.setValue(new nq0.c(p0Var, p0Var, p0Var, enumSetOf, null));
    }

    public final void I(f segmentVM) {
        kotlin.jvm.internal.o.g(segmentVM, "segmentVM");
        if (segmentVM.f329850d) {
            MJTime mJTimeC = this.f329777g.c();
            MJTimeRange mJTimeRangeI = segmentVM.i();
            MJTime startTime = mJTimeRangeI.getStartTime();
            MJTime mJTime = MJTime.ZeroTime;
            if (startTime.smallThan(mJTime)) {
                MJTime mJTimeAdd = mJTimeRangeI.getDuration().add(mJTimeRangeI.getStartTime());
                kotlin.jvm.internal.o.f(mJTimeAdd, "add(...)");
                segmentVM.w(mJTimeAdd);
            }
            if (mJTimeRangeI.getEndTime().bigThan(mJTimeC)) {
                MJTime startTime2 = mJTimeRangeI.getStartTime();
                if (!startTime2.bigThan(mJTime)) {
                    startTime2 = null;
                }
                if (startTime2 != null) {
                    mJTime = startTime2;
                }
                MJTime mJTimeSub = mJTimeC.sub(mJTime);
                kotlin.jvm.internal.o.f(mJTimeSub, "sub(...)");
                segmentVM.v(mJTimeSub);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:225:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x012a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J(java.util.EnumSet r22, nq0.e r23) {
        /*
            Method dump skipped, instructions count: 871
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.a0.J(java.util.EnumSet, nq0.e):void");
    }

    public final r K(MJID mjid) {
        return this.f329777g.g(mjid);
    }

    public final boolean L(AudioCacheInfo audioCacheInfo, String filePath, float f16, boolean z16) {
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(audioCacheInfo, "audioCacheInfo");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        this.E = audioCacheInfo;
        MJID mjid = null;
        m2.j("TimelineViewModel", "[selectMusic] " + audioCacheInfo.f146508t + " duration:" + audioCacheInfo.f146505q + " mirBegin:" + audioCacheInfo.E + " mirEnd:" + audioCacheInfo.F, null);
        MJMusicInfo mJMusicInfoA = ao0.u.a(audioCacheInfo, false);
        Timeline timeline = this.f329772b;
        MusicSegment musicSegmentM = timeline.f29855a.m();
        if (musicSegmentM != null) {
            Timeline timelineD = musicSegmentM.D();
            String strD1 = timelineD != null ? MusicSegment.D1(musicSegmentM, timelineD) : "";
            MJTime mJTimeZ = musicSegmentM.z();
            Boolean boolI1 = Boolean.FALSE;
            Timeline timelineD2 = musicSegmentM.D();
            boolean zBooleanValue = (timelineD2 != null ? MusicSegment.K1(musicSegmentM, mJMusicInfoA, filePath, strD1, mJTimeZ, true, timelineD2) : boolI1).booleanValue();
            if (z16) {
                Timeline timelineD3 = musicSegmentM.D();
                if (timelineD3 != null) {
                    boolI1 = MusicSegment.I1(musicSegmentM, timelineD3);
                }
                boolI1.booleanValue();
            } else {
                Timeline timelineD4 = musicSegmentM.D();
                if (timelineD4 != null) {
                    MusicSegment.F1(musicSegmentM, timelineD4);
                }
            }
            if (zBooleanValue) {
                J(nq0.d.f313321f.a(nq0.d.f313320e), null);
                o oVarO = o();
                if (oVarO != null) {
                    oVarO.B(f16);
                }
            }
            return zBooleanValue;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(timeline.g(mJMusicInfoA, filePath, "", MJTime.ZeroTime, timeline.l(), true));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        MJID mjid2 = (MJID) objM311constructorimpl;
        if (mjid2 != null) {
            J(nq0.d.f313321f.a(nq0.d.f313320e), null);
            mjid = mjid2;
        }
        o oVarO2 = o();
        if (oVarO2 != null) {
            MusicSegment musicSegment = oVarO2.f329834q;
            musicSegment.getClass();
            Timeline timelineD5 = musicSegment.D();
            if (timelineD5 != null) {
                MusicSegment.M1(musicSegment, true, timelineD5);
            }
            musicSegment.getClass();
            Timeline timelineD6 = musicSegment.D();
            if (timelineD6 != null) {
                MusicSegment.z1(musicSegment, true, timelineD6);
            }
            oVarO2.B(f16);
            if (z16) {
                musicSegment.getClass();
                Boolean boolI12 = Boolean.FALSE;
                Timeline timelineD7 = musicSegment.D();
                if (timelineD7 != null) {
                    boolI12 = MusicSegment.I1(musicSegment, timelineD7);
                }
                boolI12.booleanValue();
            } else {
                musicSegment.getClass();
                Timeline timelineD8 = musicSegment.D();
                if (timelineD8 != null) {
                    MusicSegment.F1(musicSegment, timelineD8);
                }
            }
        }
        return mjid != null;
    }

    public final void M(r rVar) {
        this.f329785o.setValue(rVar);
    }

    public final void N(MJTime playheadTime, boolean z16) {
        kotlin.jvm.internal.o.g(playheadTime, "playheadTime");
        if (z16) {
            this.f329787q.setValue(playheadTime);
        }
        androidx.lifecycle.j0 j0Var = this.f329786p;
        MJTime mJTime = (MJTime) j0Var.getValue();
        boolean z17 = false;
        if (mJTime != null && mJTime.equalsTo(playheadTime)) {
            z17 = true;
        }
        if (z17) {
            return;
        }
        j0Var.setValue(playheadTime);
    }

    public final void O(lq0.e state) {
        kotlin.jvm.internal.o.g(state, "state");
        this.f329794x.setValue(state);
    }

    public final oh5.l P() {
        Object objM311constructorimpl;
        r rVarN = n();
        p0 p0Var = p0.f327427d;
        if (rVarN == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return new oh5.l(Boolean.FALSE, p0Var);
        }
        androidx.lifecycle.j0 j0Var = this.f329786p;
        MJTime mJTime = (MJTime) j0Var.getValue();
        if (mJTime == null) {
            return new oh5.l(Boolean.FALSE, p0Var);
        }
        ArrayList arrayList = new ArrayList();
        if (!rVarN.k(mJTime)) {
            return new oh5.l(Boolean.FALSE, p0Var);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf(ph5.h0.v(arrayList, this.f329772b.z(rVarN.f329848b, mJTime, true))));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("TimelineViewModel", "Failed to call timeline.splitSegment. e:" + thM314exceptionOrNullimpl, null);
            return new oh5.l(Boolean.FALSE, p0Var);
        }
        J(nq0.d.f313321f.a(nq0.d.f313320e), null);
        MJTime mJTime2 = (MJTime) j0Var.getValue();
        if (mJTime2 == null) {
            mJTime2 = MJTime.InvalidTime;
        }
        kotlin.jvm.internal.o.d(mJTime2);
        i0.a(this, mJTime2);
        return new oh5.l(Boolean.TRUE, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q(com.tencent.maas.moviecomposing.TimelineOpDesc r9, nq0.a r10) {
        /*
            r8 = this;
            pq0.v r0 = r8.f329777g
            r0.h()
            r1 = 0
            r0.i(r1)
            com.tencent.maas.model.time.MJTime r2 = r9.getPlayheadTime()
            java.lang.String r3 = "getPlayheadTime(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            java.lang.String r3 = r9.getFocusedSegmentID()
            if (r3 == 0) goto L1d
            com.tencent.maas.base.MJID r3 = com.tencent.maas.base.MJID.of(r3)
            goto L1e
        L1d:
            r3 = 0
        L1e:
            if (r3 == 0) goto L3e
            boolean r4 = r8.h(r3)
            if (r4 == 0) goto L3e
            pq0.r r3 = r8.K(r3)
            if (r3 == 0) goto L66
            r8.l(r3)
            com.tencent.maas.model.time.MJTimeRange r4 = r3.i()
            boolean r4 = r4.containsTime(r2)
            if (r4 != 0) goto L66
            com.tencent.maas.model.time.MJTime r2 = r3.h()
            goto L66
        L3e:
            pq0.r r3 = pq0.i0.b(r8, r2)
            if (r3 == 0) goto L60
            pq0.r r4 = r8.n()
            boolean r4 = kotlin.jvm.internal.o.b(r3, r4)
            if (r4 != 0) goto L60
            pq0.r r4 = r8.n()
            if (r4 != 0) goto L55
            goto L59
        L55:
            lq0.b r5 = lq0.b.f299244d
            r4.f329851e = r5
        L59:
            lq0.b r4 = lq0.b.f299245e
            r3.f329851e = r4
            r8.M(r3)
        L60:
            if (r3 == 0) goto L66
            com.tencent.maas.model.time.MJTime r2 = r3.h()
        L66:
            r3 = 1
            r8.N(r2, r3)
            pq0.r r4 = r8.n()
            if (r4 == 0) goto Lce
            boolean r5 = r4.m()
            if (r5 == 0) goto L9e
            androidx.lifecycle.j0 r5 = r8.f329794x
            java.lang.Object r6 = r5.getValue()
            lq0.e r7 = lq0.e.f299257f
            if (r6 == r7) goto L88
            java.lang.Object r5 = r5.getValue()
            lq0.e r6 = lq0.e.f299260i
            if (r5 != r6) goto L89
        L88:
            r1 = r3
        L89:
            if (r1 == 0) goto L9e
            boolean r0 = r0.d(r4)
            if (r0 == 0) goto L93
            lq0.e r7 = lq0.e.f299260i
        L93:
            r8.O(r7)
            pq0.r r0 = r8.n()
            r8.v(r0)
            goto Lce
        L9e:
            boolean r1 = r0.d(r4)
            if (r1 == 0) goto Lbd
            bg.m r0 = bg.m.Music
            bg.m r1 = r4.f329849c
            if (r1 != r0) goto Lb7
            lq0.e r0 = lq0.e.f299260i
            r8.O(r0)
            pq0.r r0 = r8.n()
            r8.v(r0)
            goto Lce
        Lb7:
            lq0.e r0 = lq0.e.f299255d
            r8.O(r0)
            goto Lce
        Lbd:
            boolean r0 = r0.e(r4)
            if (r0 == 0) goto Lc9
            lq0.e r0 = lq0.e.f299255d
            r8.O(r0)
            goto Lce
        Lc9:
            lq0.e r0 = lq0.e.f299255d
            r8.O(r0)
        Lce:
            androidx.lifecycle.j0 r0 = r8.f329796z
            nq0.f r1 = new nq0.f
            java.lang.String r9 = r9.getTitle()
            java.lang.String r3 = "getTitle(...)"
            kotlin.jvm.internal.o.f(r9, r3)
            r1.<init>(r10, r9, r2)
            r0.setValue(r1)
            r8.S()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.a0.Q(com.tencent.maas.moviecomposing.TimelineOpDesc, nq0.a):void");
    }

    public final void R(boolean z16) {
        Timeline timelineD;
        this.f329772b.y("ImageDigiZoomEnabled", z16 ? "1" : "0");
        for (r rVar : this.f329777g.f329857e) {
            if (rVar.f329849c == bg.m.ImageClip) {
                Segment segment = rVar.f329847a;
                ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
                if (clipSegment != null && (timelineD = clipSegment.D()) != null) {
                    ClipSegment.y0(clipSegment, z16, timelineD);
                }
            }
        }
    }

    public final void S() {
        androidx.lifecycle.j0 j0Var = this.B;
        ComposingSession composingSession = this.f329771a;
        j0Var.setValue(Boolean.valueOf(composingSession.b()));
        this.C.setValue(Boolean.valueOf(composingSession.a()));
    }

    public final MJTime a(MJTime targetTime) {
        kotlin.jvm.internal.o.g(targetTime, "targetTime");
        MJTime mJTimeA = this.f329772b.a(targetTime);
        kotlin.jvm.internal.o.f(mJTimeA, "alignTimeToVideoFrameBoundary(...)");
        return mJTimeA;
    }

    public final void b(double d16) {
        r rVarN = n();
        c cVar = rVarN instanceof c ? (c) rVarN : null;
        if (cVar != null) {
            cVar.C(d16);
        }
        EnumSet enumSetOf = EnumSet.of(nq0.d.f313321f);
        kotlin.jvm.internal.o.f(enumSetOf, "of(...)");
        J(enumSetOf, null);
    }

    public final void c(lq0.a edge) {
        kotlin.jvm.internal.o.g(edge, "edge");
        n();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        r rVarN = n();
        f fVar = rVarN instanceof f ? (f) rVarN : null;
        if (fVar == null) {
            return;
        }
        fVar.f329814j = edge;
        fVar.f329815k = lq0.d.f299252e;
        fVar.f329817m = lq0.c.f299247d;
        fVar.f329811g = fVar.f();
        MJTime ZeroTime = MJTime.ZeroTime;
        kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
        fVar.f329812h = ZeroTime;
        fVar.f329813i = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(pq0.j0 r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "transitionSegmentVM"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "transitionId"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "Blank"
            boolean r0 = kotlin.jvm.internal.o.b(r5, r0)
            r1 = 1
            if (r0 == 0) goto L16
            return r1
        L16:
            boolean r0 = r4.p()
            r2 = 0
            if (r0 != 0) goto L30
            com.tencent.maas.moviecomposing.segments.TransitionSegment r0 = r4.f329824f
            com.tencent.maas.moviecomposing.segments.TransitionDesc r0 = r0.I()
            if (r0 == 0) goto L2b
            boolean r0 = r0.f29975b
            if (r0 != r1) goto L2b
            r0 = r1
            goto L2c
        L2b:
            r0 = r2
        L2c:
            if (r0 == 0) goto L30
            r0 = r1
            goto L31
        L30:
            r0 = r2
        L31:
            com.tencent.maas.moviecomposing.segments.TransitionDesc r5 = com.tencent.maas.moviecomposing.segments.TransitionDesc.b(r5)
            boolean r5 = r5.f29975b
            if (r0 != 0) goto L3b
            if (r5 != 0) goto L41
        L3b:
            boolean r5 = r4.p()
            if (r5 == 0) goto L43
        L41:
            r5 = r1
            goto L44
        L43:
            r5 = r2
        L44:
            com.tencent.maas.model.time.MJTime r4 = r3.t(r4)
            if (r5 == 0) goto L52
            boolean r4 = r4.isValid()
            if (r4 == 0) goto L51
            goto L52
        L51:
            r1 = r2
        L52:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.a0.d(pq0.j0, java.lang.String):boolean");
    }

    public final boolean e(MJTime duration) {
        MJTime duration2;
        kotlin.jvm.internal.o.g(duration, "duration");
        Iterator it = ((ArrayList) this.f329777g.f329857e).iterator();
        while (true) {
            if (!it.hasNext()) {
                return true;
            }
            r rVar = (r) it.next();
            bg.m mVar = rVar.f329849c;
            if (mVar != bg.m.Transition && mVar != bg.m.ImageClip) {
                Segment segment = rVar.f329847a;
                MJTimeRange mJTimeRangeT0 = null;
                ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
                if (clipSegment != null) {
                    mJTimeRangeT0 = MJTimeRange.InvalidTimeRange;
                    Timeline timelineD = clipSegment.D();
                    if (timelineD != null) {
                        mJTimeRangeT0 = ClipSegment.T0(clipSegment, timelineD);
                    }
                }
                if ((mJTimeRangeT0 == null || (duration2 = mJTimeRangeT0.getDuration()) == null || !duration2.smallThan(duration)) ? false : true) {
                    return false;
                }
            }
        }
    }

    public final void f(boolean z16) {
        Timeline timelineD;
        Iterator it = ((ArrayList) this.f329777g.f329857e).iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            if (ao0.i0.b(rVar.f329847a)) {
                Segment segment = rVar.f329847a;
                ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
                if (clipSegment != null && (timelineD = clipSegment.D()) != null) {
                    ClipSegment.I0(clipSegment, z16, timelineD);
                }
            }
        }
    }

    public final void g() {
        o oVarO = o();
        if (oVarO == null) {
            return;
        }
        Iterator it = this.f329777g.f329857e.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long flicks = ((r) next).i().getEndTime().getFlicks();
            do {
                Object next2 = it.next();
                long flicks2 = ((r) next2).i().getEndTime().getFlicks();
                if (flicks < flicks2) {
                    next = next2;
                    flicks = flicks2;
                }
            } while (it.hasNext());
        }
        MJTime endTime = ((r) next).i().getEndTime();
        if (oVarO.i().getEndTime().bigThan(endTime)) {
            MJTime mJTimeSub = endTime.sub(oVarO.h());
            kotlin.jvm.internal.o.f(mJTimeSub, "sub(...)");
            oVarO.v(mJTimeSub);
        }
    }

    public final boolean h(MJID mjid) {
        return this.f329777g.b(mjid);
    }

    public final void i() {
        n();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        r rVarN = n();
        f fVar = rVarN instanceof f ? (f) rVarN : null;
        if (fVar == null) {
            return;
        }
        int iOrdinal = fVar.f329814j.ordinal();
        Timeline timeline = this.f329772b;
        if (iOrdinal == 1) {
            MJTime mJTimeA = timeline.a(fVar.f());
            kotlin.jvm.internal.o.f(mJTimeA, "alignTimeToVideoFrameBoundary(...)");
            fVar.w(mJTimeA);
        } else if (iOrdinal == 2) {
            MJTime mJTimeA2 = timeline.a(fVar.f());
            kotlin.jvm.internal.o.f(mJTimeA2, "alignTimeToVideoFrameBoundary(...)");
            fVar.v(mJTimeA2);
        }
        fVar.f329816l = fVar.i();
        fVar.f329814j = lq0.a.f299240d;
        fVar.f329815k = lq0.d.f299251d;
        fVar.f329817m = lq0.c.f299247d;
        fVar.f329813i = false;
        EnumSet enumSetOf = EnumSet.of(nq0.d.f313320e, nq0.d.f313321f);
        kotlin.jvm.internal.o.f(enumSetOf, "of(...)");
        J(enumSetOf, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final pq0.r j(pq0.j0 r6) {
        /*
            r5 = this;
            com.tencent.maas.model.time.MJTimeRange r6 = r6.i()
            pq0.v r0 = r5.f329777g
            java.util.List r0 = r0.f329857e
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L37
            java.lang.Object r1 = r0.next()
            r2 = r1
            pq0.r r2 = (pq0.r) r2
            com.tencent.maas.model.time.MJTimeRange r3 = r2.i()
            com.tencent.maas.model.time.MJTime r3 = r3.getStartTime()
            com.tencent.maas.model.time.MJTime r4 = r6.getEndTime()
            boolean r3 = r3.equalsTo(r4)
            if (r3 == 0) goto L33
            bg.m r3 = bg.m.Transition
            bg.m r2 = r2.f329849c
            if (r2 == r3) goto L33
            r2 = 1
            goto L34
        L33:
            r2 = 0
        L34:
            if (r2 == 0) goto Lc
            goto L38
        L37:
            r1 = 0
        L38:
            pq0.r r1 = (pq0.r) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.a0.j(pq0.j0):pq0.r");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final pq0.r k(pq0.j0 r6) {
        /*
            r5 = this;
            com.tencent.maas.model.time.MJTimeRange r6 = r6.i()
            pq0.v r0 = r5.f329777g
            java.util.List r0 = r0.f329857e
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L37
            java.lang.Object r1 = r0.next()
            r2 = r1
            pq0.r r2 = (pq0.r) r2
            com.tencent.maas.model.time.MJTimeRange r3 = r2.i()
            com.tencent.maas.model.time.MJTime r3 = r3.getEndTime()
            com.tencent.maas.model.time.MJTime r4 = r6.getStartTime()
            boolean r3 = r3.equalsTo(r4)
            if (r3 == 0) goto L33
            bg.m r3 = bg.m.Transition
            bg.m r2 = r2.f329849c
            if (r2 == r3) goto L33
            r2 = 1
            goto L34
        L33:
            r2 = 0
        L34:
            if (r2 == 0) goto Lc
            goto L38
        L37:
            r1 = 0
        L38:
            pq0.r r1 = (pq0.r) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.a0.k(pq0.j0):pq0.r");
    }

    public final void l(r segmentVM) {
        kotlin.jvm.internal.o.g(segmentVM, "segmentVM");
        if (kotlin.jvm.internal.o.b(segmentVM, n())) {
            return;
        }
        r rVarN = n();
        if (rVarN != null) {
            rVarN.f329851e = lq0.b.f299244d;
        }
        M(segmentVM);
    }

    public final oq0.p m(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        return this.H.d(segmentID);
    }

    public final r n() {
        return (r) this.f329785o.getValue();
    }

    public final o o() {
        Object next;
        Iterator it = this.f329777g.f329858f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((r) next).f329849c == bg.m.Music) {
                break;
            }
        }
        if (next instanceof o) {
            return (o) next;
        }
        return null;
    }

    public final com.tencent.maas.moviecomposing.m0 p(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        ConcurrentHashMap concurrentHashMap = this.D;
        if (concurrentHashMap.containsKey(segmentID)) {
            return (com.tencent.maas.moviecomposing.m0) concurrentHashMap.get(segmentID);
        }
        return null;
    }

    public final MJTimeRange q() {
        MJTimeRange mJTimeRangeN = this.f329777g.f329853a.n();
        kotlin.jvm.internal.o.f(mJTimeRangeN, "getPresentationTimeRange(...)");
        return mJTimeRangeN;
    }

    public final lq0.e r() {
        lq0.e eVar = (lq0.e) this.f329794x.getValue();
        return eVar == null ? lq0.e.f299255d : eVar;
    }

    public final float s(mq0.i layoutType) {
        kotlin.jvm.internal.o.g(layoutType, "layoutType");
        int iOrdinal = layoutType.ordinal();
        if (iOrdinal == 0) {
            Float f16 = (Float) this.f329789s.getValue();
            if (f16 == null) {
                return 1.0f;
            }
            return f16.floatValue();
        }
        if (iOrdinal == 1) {
            Float f17 = (Float) this.f329793w.getValue();
            if (f17 == null) {
                return 1.0f;
            }
            return f17.floatValue();
        }
        if (iOrdinal == 2) {
            Float f18 = (Float) this.f329792v.getValue();
            if (f18 == null) {
                return 1.0f;
            }
            return f18.floatValue();
        }
        if (iOrdinal == 3) {
            Float f19 = (Float) this.f329790t.getValue();
            if (f19 == null) {
                return 1.0f;
            }
            return f19.floatValue();
        }
        if (iOrdinal != 4) {
            Float f26 = (Float) this.f329788r.getValue();
            if (f26 == null) {
                return 1.0f;
            }
            return f26.floatValue();
        }
        Float f27 = (Float) this.f329791u.getValue();
        if (f27 == null) {
            return 1.0f;
        }
        return f27.floatValue();
    }

    public final MJTime t(j0 j0Var) {
        r rVarK = k(j0Var);
        c cVar = rVarK instanceof c ? (c) rVarK : null;
        if (cVar == null) {
            MJTime InvalidTime = MJTime.InvalidTime;
            kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
            return InvalidTime;
        }
        r rVarJ = j(j0Var);
        c cVar2 = rVarJ instanceof c ? (c) rVarJ : null;
        if (cVar2 == null) {
            MJTime InvalidTime2 = MJTime.InvalidTime;
            kotlin.jvm.internal.o.f(InvalidTime2, "InvalidTime");
            return InvalidTime2;
        }
        MJTime mJTimeF = cVar.f();
        ClipSegment clipSegment = cVar.f329799p;
        clipSegment.getClass();
        MJTime mJTimeB0 = MJTime.ZeroTime;
        Timeline timelineD = clipSegment.D();
        MJTime mJTimeQ = timelineD != null ? ElementSegment.Q(clipSegment, timelineD) : mJTimeB0;
        kotlin.jvm.internal.o.f(mJTimeQ, "getTransInDuration(...)");
        MJTime mJTimeSub = mJTimeF.sub(mJTimeQ);
        MJTime mJTime = this.f329778h;
        MJTime mJTimeSub2 = mJTimeSub.sub(mJTime);
        MJTime mJTimeF2 = cVar2.f();
        ClipSegment clipSegment2 = cVar2.f329799p;
        clipSegment2.getClass();
        Timeline timelineD2 = clipSegment2.D();
        if (timelineD2 != null) {
            mJTimeB0 = ElementSegment.b0(clipSegment2, timelineD2);
        }
        kotlin.jvm.internal.o.f(mJTimeB0, "getTransOutDuration(...)");
        MJTime mJTimeSub3 = mJTimeF2.sub(mJTimeB0).sub(mJTime);
        if (!mJTimeSub2.smallThan(mJTimeSub3)) {
            mJTimeSub2 = mJTimeSub3;
        }
        if (!mJTimeSub2.bigThan(this.f329779i)) {
            MJTime mJTime2 = MJTime.InvalidTime;
            kotlin.jvm.internal.o.d(mJTime2);
            return mJTime2;
        }
        MJTime mJTime3 = this.f329780j;
        if (mJTimeSub2.bigThan(mJTime3)) {
            mJTimeSub2 = mJTime3;
        }
        kotlin.jvm.internal.o.d(mJTimeSub2);
        return mJTimeSub2;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.maas.model.time.MJTimeRange u(pq0.j0 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "transitionSegmentVM"
            kotlin.jvm.internal.o.g(r6, r0)
            pq0.r r0 = r5.k(r6)
            com.tencent.maas.model.time.MJTime r1 = r5.f329784n
            if (r0 == 0) goto L3f
            com.tencent.maas.model.time.MJTimeRange r2 = r0.i()
            com.tencent.maas.model.time.MJTime r2 = r2.getEndTime()
            com.tencent.maas.model.time.MJTime r2 = r2.sub(r1)
            com.tencent.maas.model.time.MJTimeRange r3 = r0.i()
            com.tencent.maas.model.time.MJTime r3 = r3.getStartTime()
            boolean r2 = r2.bigThan(r3)
            if (r2 == 0) goto L35
            com.tencent.maas.model.time.MJTimeRange r0 = r0.i()
            com.tencent.maas.model.time.MJTime r0 = r0.getEndTime()
            com.tencent.maas.model.time.MJTime r0 = r0.sub(r1)
            goto L3d
        L35:
            com.tencent.maas.model.time.MJTimeRange r0 = r0.i()
            com.tencent.maas.model.time.MJTime r0 = r0.getStartTime()
        L3d:
            if (r0 != 0) goto L47
        L3f:
            com.tencent.maas.model.time.MJTimeRange r0 = r6.i()
            com.tencent.maas.model.time.MJTime r0 = r0.getStartTime()
        L47:
            pq0.r r2 = r5.j(r6)
            if (r2 == 0) goto L7e
            com.tencent.maas.model.time.MJTimeRange r3 = r2.i()
            com.tencent.maas.model.time.MJTime r3 = r3.getStartTime()
            com.tencent.maas.model.time.MJTime r3 = r3.add(r1)
            com.tencent.maas.model.time.MJTimeRange r4 = r2.i()
            com.tencent.maas.model.time.MJTime r4 = r4.getEndTime()
            boolean r3 = r3.smallThan(r4)
            if (r3 == 0) goto L74
            com.tencent.maas.model.time.MJTimeRange r2 = r2.i()
            com.tencent.maas.model.time.MJTime r2 = r2.getStartTime()
            com.tencent.maas.model.time.MJTime r1 = r2.add(r1)
            goto L7c
        L74:
            com.tencent.maas.model.time.MJTimeRange r1 = r2.i()
            com.tencent.maas.model.time.MJTime r1 = r1.getEndTime()
        L7c:
            if (r1 != 0) goto L86
        L7e:
            com.tencent.maas.model.time.MJTimeRange r6 = r6.i()
            com.tencent.maas.model.time.MJTime r1 = r6.getEndTime()
        L86:
            com.tencent.maas.model.time.MJTimeRange r6 = com.tencent.maas.model.time.MJTimeRange.fromStartEnd(r0, r1)
            java.lang.String r0 = "fromStartEnd(...)"
            kotlin.jvm.internal.o.f(r6, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.a0.u(pq0.j0):com.tencent.maas.model.time.MJTimeRange");
    }

    public final Integer v(r rVar) {
        if (rVar == null) {
            return null;
        }
        return Integer.valueOf(((ArrayList) this.f329777g.f329858f).indexOf(rVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(java.util.List r6) {
        /*
            r5 = this;
            java.lang.String r0 = "assetIds"
            kotlin.jvm.internal.o.g(r6, r0)
            androidx.lifecycle.j0 r0 = r5.f329786p
            java.lang.Object r0 = r0.getValue()
            com.tencent.maas.model.time.MJTime r0 = (com.tencent.maas.model.time.MJTime) r0
            if (r0 == 0) goto L19
            boolean r1 = r0.isValid()
            if (r1 == 0) goto L16
            goto L17
        L16:
            r0 = 0
        L17:
            if (r0 != 0) goto L1b
        L19:
            com.tencent.maas.model.time.MJTime r0 = com.tencent.maas.model.time.MJTime.PositiveInfinityTime
        L1b:
            com.tencent.maas.moviecomposing.Timeline r1 = r5.f329772b
            r2 = 0
            com.tencent.maas.base.MJID[] r0 = r1.s(r6, r0, r2)
            java.util.ArrayList r1 = r5.G
            r1.addAll(r6)
            nq0.d r6 = nq0.d.f313321f
            java.util.EnumSet r6 = java.util.EnumSet.of(r6)
            java.lang.String r1 = "of(...)"
            kotlin.jvm.internal.o.f(r6, r1)
            nq0.e r1 = nq0.e.f313323d
            r5.J(r6, r1)
            int r6 = r0.length
        L39:
            if (r2 >= r6) goto L5f
            r1 = r0[r2]
            pq0.r r1 = r5.K(r1)
            if (r1 != 0) goto L44
            goto L4a
        L44:
            bg.m r3 = bg.m.Transition
            bg.m r4 = r1.f329849c
            if (r4 != r3) goto L4d
        L4a:
            int r2 = r2 + 1
            goto L39
        L4d:
            pq0.r r6 = r5.n()
            if (r6 != 0) goto L54
            goto L58
        L54:
            lq0.b r0 = lq0.b.f299244d
            r6.f329851e = r0
        L58:
            lq0.b r6 = lq0.b.f299245e
            r1.f329851e = r6
            r5.M(r1)
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.a0.w(java.util.List):void");
    }

    public final void x(j0 j0Var, String str) {
        if (kotlin.jvm.internal.o.b(str, "Blank")) {
            j0Var.getClass();
            TransitionDesc transitionDescA = TransitionDesc.a();
            TransitionSegment transitionSegment = j0Var.f329824f;
            transitionSegment.getClass();
            Timeline timelineD = transitionSegment.D();
            if (timelineD != null) {
                TransitionSegment.H(transitionSegment, transitionDescA, timelineD);
            }
            MJTime ZeroTime = MJTime.ZeroTime;
            kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
            transitionSegment.getClass();
            Timeline timelineD2 = transitionSegment.D();
            if (timelineD2 != null) {
                TransitionSegment.F(transitionSegment, ZeroTime, timelineD2);
                return;
            }
            return;
        }
        MJTime mJTimeT = t(j0Var);
        if (d(j0Var, str)) {
            boolean zP = j0Var.p();
            TransitionDesc transitionDescB = TransitionDesc.b(str);
            TransitionSegment transitionSegment2 = j0Var.f329824f;
            transitionSegment2.getClass();
            Timeline timelineD3 = transitionSegment2.D();
            if (timelineD3 != null) {
                TransitionSegment.H(transitionSegment2, transitionDescB, timelineD3);
            }
            if (zP || (j0Var.f().bigThan(mJTimeT) && mJTimeT.isValid())) {
                transitionSegment2.getClass();
                Timeline timelineD4 = transitionSegment2.D();
                if (timelineD4 != null) {
                    TransitionSegment.F(transitionSegment2, mJTimeT, timelineD4);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean y() {
        /*
            r6 = this;
            pq0.v r0 = r6.f329777g
            java.util.List r0 = r0.f329857e
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L14
            r1 = r0
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L14
            goto L52
        L14:
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r0 = r0.iterator()
        L1a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L52
            java.lang.Object r1 = r0.next()
            pq0.r r1 = (pq0.r) r1
            com.tencent.maas.moviecomposing.segments.Segment r4 = r1.f329847a
            boolean r4 = ao0.i0.b(r4)
            if (r4 == 0) goto L37
            com.tencent.maas.moviecomposing.segments.Segment r1 = r1.f329847a
            boolean r4 = r1 instanceof com.tencent.maas.moviecomposing.segments.ClipSegment
            if (r4 == 0) goto L37
            com.tencent.maas.moviecomposing.segments.ClipSegment r1 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r1
            goto L38
        L37:
            r1 = 0
        L38:
            if (r1 == 0) goto L4e
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            com.tencent.maas.moviecomposing.Timeline r5 = r1.D()
            if (r5 == 0) goto L46
            java.lang.Boolean r4 = com.tencent.maas.moviecomposing.segments.ClipSegment.d1(r1, r5)
        L46:
            boolean r1 = r4.booleanValue()
            if (r1 != 0) goto L4e
            r1 = r2
            goto L4f
        L4e:
            r1 = r3
        L4f:
            if (r1 == 0) goto L1a
            r3 = r2
        L52:
            r0 = r3 ^ 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.a0.y():boolean");
    }

    public final boolean z() {
        r rVarN = n();
        if (rVarN != null) {
            return this.f329777g.e(rVarN);
        }
        return false;
    }
}
