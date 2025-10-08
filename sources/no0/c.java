package no0;

import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import bg.m;
import com.tencent.maas.base.MJID;
import com.tencent.maas.base.Rect2;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.handlebox.model.MJHandleBoxItem;
import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.r;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z;
import cp0.i1;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.Objects;
import jq0.l;
import kotlin.jvm.internal.o;
import np0.j2;
import oh5.n;
import ph5.n0;
import pq0.a0;
import pq0.i0;
import rq0.b7;
import rq0.d0;
import rq0.f0;
import rq0.g0;
import rq0.pb;
import rq0.u0;
import zp0.v0;

/* loaded from: classes6.dex */
public final class c implements mo0.a {

    /* renamed from: a, reason: collision with root package name */
    public final oo0.a f312941a;

    /* renamed from: b, reason: collision with root package name */
    public final PointF f312942b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect2 f312943c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f312944d;

    public c(d handleBoxChange, oo0.a handleBoxCallback) {
        o.g(handleBoxChange, "handleBoxChange");
        o.g(handleBoxCallback, "handleBoxCallback");
        this.f312941a = handleBoxCallback;
        this.f312942b = new PointF();
        this.f312943c = new Rect2(new Vec2(0.0f, 0.0f), new Vec2(0.0f, 0.0f));
        this.f312944d = new ArrayList();
        PlaybackSession playbackSessionX3 = ((g0) handleBoxCallback).f347947a.X3();
        if (playbackSessionX3 != null) {
            playbackSessionX3.setOnHandleBoxSettingsChangeCallback(handleBoxChange);
        }
        i iVar = g.f312950a;
        ((LinkedHashMap) iVar.f312953a).clear();
        iVar.a(m.MovieTitle);
        iVar.a(m.WhenWhere);
        iVar.a(m.ContentDesc);
        iVar.a(m.Caption);
        iVar.a(m.FancyText);
        iVar.a(m.Emoticon);
        iVar.a(m.Narration);
        iVar.a(m.Music);
    }

    @Override // mo0.a
    public void a(float f16, float f17) {
        if (d("onMove")) {
            a aVarH = h();
            ElementSegment elementSegment = aVarH != null ? aVarH.f312936a : null;
            if (elementSegment == null) {
                return;
            }
            oo0.a aVar = this.f312941a;
            if (((g0) aVar).e(elementSegment) && elementSegment.x()) {
                Vec2 vec2C = ((g0) aVar).c();
                float f18 = -(f16 / vec2C.f29312x);
                float f19 = -(f17 / vec2C.f29313y);
                Rect2 renderViewRect2 = l();
                g0 g0Var = (g0) aVar;
                g0Var.getClass();
                o.g(renderViewRect2, "renderViewRect2");
                if (elementSegment.q0()) {
                    g0Var.a(elementSegment);
                    Objects.toString(elementSegment.m0());
                    u0 u0Var = g0Var.f347947a;
                    PlaybackSession playbackSessionX3 = u0Var.X3();
                    if (playbackSessionX3 == null) {
                        return;
                    }
                    PointF pointFCalcPoint = playbackSessionX3.calcPoint(elementSegment.m0());
                    o.f(pointFCalcPoint, "calcPoint(...)");
                    jq0.k kVarT3 = u0Var.T3();
                    PointF pointFL0 = elementSegment.l0();
                    o.f(pointFL0, "getLayerNormalizedPosition(...)");
                    kVarT3.getClass();
                    float f26 = pointFL0.x * renderViewRect2.getSize().f29312x;
                    float f27 = pointFL0.y * renderViewRect2.getSize().f29313y;
                    float fD = kVarT3.d(kVarT3.f282068j, renderViewRect2.getSize().f29312x, f26, f18);
                    float fD2 = kVarT3.d(kVarT3.f282069k, renderViewRect2.getSize().f29313y, f27, f19);
                    PointF pointF = kVarT3.f282065g;
                    pointF.set(pointFCalcPoint.x + fD, pointFCalcPoint.y + fD2);
                    ((l) kVarT3.f282061c).a();
                    PointF pointFCalcRenderCoord = playbackSessionX3.calcRenderCoord(pointF);
                    o.f(pointFCalcRenderCoord, "calcRenderCoord(...)");
                    pb pbVarL3 = u0Var.L3();
                    MJID mjid = elementSegment.f29972a;
                    o.f(mjid, "getSegmentID(...)");
                    pbVarL3.getClass();
                    a0 a0Var = pbVarL3.f348262w;
                    boolean z16 = false;
                    if (a0Var != null) {
                        pq0.f fVarE = i0.e(a0Var, mjid);
                        if (fVarE != null && fVarE.o(pointFCalcRenderCoord)) {
                            EnumSet enumSetOf = EnumSet.of(nq0.d.f313319d);
                            o.f(enumSetOf, "of(...)");
                            a0Var.J(enumSetOf, null);
                            z16 = true;
                        }
                    }
                    if (elementSegment.C() == m.ContentDesc || elementSegment.C() == m.Narration || elementSegment.C() == m.Caption) {
                        u0Var.L3().P3(elementSegment);
                    }
                    if (z16) {
                        u0Var.G3().S3();
                    }
                }
            }
        }
    }

    @Override // mo0.a
    public void b() throws Resources.NotFoundException {
        if (d("onEnd")) {
            a aVarH = h();
            ElementSegment elementSegment = aVarH != null ? aVarH.f312936a : null;
            if (elementSegment != null && elementSegment.x()) {
                g0 g0Var = (g0) this.f312941a;
                g0Var.getClass();
                u0 u0Var = g0Var.f347947a;
                pb pbVarL3 = u0Var.L3();
                o.f(pbVarL3, "<get-timelineUIC>(...)");
                String string = js4.m.a(u0Var.getContext()).getString(R.string.lm7);
                o.f(string, "getString(...)");
                pbVarL3.l4(string, null);
                u0Var.T3().e();
                g0Var.b();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0273 A[PHI: r0
  0x0273: PHI (r0v133 float) = 
  (r0v59 float)
  (r0v70 float)
  (r0v81 float)
  (r0v92 float)
  (r0v103 float)
  (r0v114 float)
  (r0v125 float)
  (r0v141 float)
 binds: [B:175:0x0271, B:157:0x0234, B:139:0x01f6, B:121:0x01b8, B:103:0x017a, B:85:0x013c, B:67:0x00fe, B:49:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x027a A[PHI: r0
  0x027a: PHI (r0v137 float) = 
  (r0v59 float)
  (r0v70 float)
  (r0v81 float)
  (r0v92 float)
  (r0v103 float)
  (r0v114 float)
  (r0v125 float)
  (r0v141 float)
 binds: [B:175:0x0271, B:157:0x0234, B:139:0x01f6, B:121:0x01b8, B:103:0x017a, B:85:0x013c, B:67:0x00fe, B:49:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0166  */
    @Override // mo0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(float r18, float r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: no0.c.c(float, float, boolean):void");
    }

    public final boolean d(String str) {
        return i() && !j();
    }

    public final void e(boolean z16) {
        if (i()) {
            g0 g0Var = (g0) this.f312941a;
            kotlinx.coroutines.l.d(g0Var.f347947a.getMainScope(), null, null, new f0(g0Var, z16, null), 3, null);
        }
        n(null);
    }

    public final MJHandleBoxItem.MJRectCorner f(PointF location) {
        if (!i()) {
            return MJHandleBoxItem.MJRectCorner.MJRectCornerInvalid;
        }
        Rect2 rect2L = l();
        p(rect2L);
        Objects.toString(location);
        g0 g0Var = (g0) this.f312941a;
        g0Var.getClass();
        o.g(location, "location");
        PlaybackSession playbackSessionX3 = g0Var.f347947a.X3();
        MJHandleBoxItem.MJRectCorner mJRectCornerFindHandleBoxRectCorner = playbackSessionX3 != null ? playbackSessionX3.findHandleBoxRectCorner(location, rect2L) : null;
        return mJRectCornerFindHandleBoxRectCorner == null ? MJHandleBoxItem.MJRectCorner.MJRectCornerInvalid : mJRectCornerFindHandleBoxRectCorner;
    }

    public final MJID g(PointF pointF) {
        PlaybackSession.SegmentIDAndFrame segmentIDAndFrame;
        g0 g0Var = (g0) this.f312941a;
        g0Var.getClass();
        o.g(pointF, "pointF");
        u0 u0Var = g0Var.f347947a;
        b7 b7Var = (b7) u0Var.G3().A.getValue();
        if (b7Var == null || b7Var == b7.f347806e || b7Var == b7.f347807f || b7Var == b7.f347811m || b7Var == b7.f347812n) {
            return null;
        }
        PlaybackSession playbackSessionX3 = u0Var.X3();
        String str = (playbackSessionX3 == null || (segmentIDAndFrame = playbackSessionX3.getSegmentIDAndFrame(pointF)) == null) ? null : segmentIDAndFrame.f29840a;
        if (str == null || str.length() == 0) {
            return null;
        }
        return MJID.of(str);
    }

    public final a h() {
        return (a) n0.Y(this.f312944d, 0);
    }

    public final boolean i() {
        return ((g0) this.f312941a).d();
    }

    public final boolean j() {
        return ((i1) ((n) ((g0) this.f312941a).f347947a.C).getValue()).R3();
    }

    public final PointF k(float f16, float f17) {
        oo0.a aVar = this.f312941a;
        u0 u0Var = ((g0) aVar).f347947a;
        View view = u0Var.E;
        Rect rect = u0Var.K;
        if (view != null) {
            view.getHitRect(rect);
        }
        Vec2 vec2C = ((g0) aVar).c();
        float f18 = rect.left;
        float f19 = rect.right;
        float f26 = rect.top;
        float f27 = rect.bottom;
        if (f18 <= f16 && f16 <= f19) {
            if (f26 <= f17 && f17 <= f27) {
                float f28 = (f16 - f18) / vec2C.f29312x;
                float f29 = (f17 - f26) / vec2C.f29313y;
                rect.toString();
                PointF pointF = this.f312942b;
                pointF.set(f28, f29);
                return pointF;
            }
        }
        return null;
    }

    public final Rect2 l() {
        u0 u0Var = ((g0) this.f312941a).f347947a;
        View view = u0Var.D;
        Rect rect = u0Var.f348364J;
        if (view != null) {
            view.getHitRect(rect);
        }
        Rect2 rect2 = this.f312943c;
        rect2.getSize().set(rect.width(), rect.height());
        return rect2;
    }

    public final void m(boolean z16, Segment segment) {
        u0 u0Var = ((g0) this.f312941a).f347947a;
        if (!u0Var.W3().u4()) {
            u0Var.R3(z16);
            return;
        }
        q qVar = (q) u0Var.W3().k4().f438117b.j();
        boolean z17 = false;
        if ((qVar == null ? false : qVar instanceof r) && z.a(qVar)) {
            z17 = true;
        }
        if (z17) {
            return;
        }
        u0.Q3(u0Var);
    }

    public final void n(ElementSegment elementSegment) {
        ArrayList arrayList = this.f312944d;
        arrayList.clear();
        if (elementSegment != null) {
            arrayList.add(new a(elementSegment));
        }
    }

    public final boolean o(Segment segment, boolean z16) throws Resources.NotFoundException {
        if (!segment.y() || !segment.x()) {
            return true;
        }
        n((ElementSegment) segment);
        g0 g0Var = (g0) this.f312941a;
        g0Var.getClass();
        u0 u0Var = g0Var.f347947a;
        d0 d0VarB3 = u0Var.B3();
        m mVarC = segment.C();
        o.f(mVarC, "getSegmentType(...)");
        if (!d0VarB3.V3(mVarC) && u0Var.W3().u4()) {
            u0.Q3(u0Var);
        }
        oh5.g gVar = u0Var.f348368z;
        if (((v0) ((n) gVar).getValue()).R3()) {
            v0 v0Var = (v0) ((n) gVar).getValue();
            v0Var.getClass();
            int iOrdinal = segment.C().ordinal();
            if (iOrdinal == 5) {
                dq0.f fVar = dq0.f.f215435d;
                zp0.g gVar2 = (zp0.g) v0Var.f65158w;
                if (gVar2 != null) {
                    gVar2.C(fVar);
                }
            } else if (iOrdinal == 6) {
                dq0.f fVar2 = dq0.f.f215436e;
                zp0.g gVar3 = (zp0.g) v0Var.f65158w;
                if (gVar3 != null) {
                    gVar3.C(fVar2);
                }
            } else if (iOrdinal == 7) {
                dq0.f fVar3 = dq0.f.f215437f;
                zp0.g gVar4 = (zp0.g) v0Var.f65158w;
                if (gVar4 != null) {
                    gVar4.C(fVar3);
                }
            } else if (iOrdinal == 12) {
                dq0.f fVar4 = dq0.f.f215438g;
                zp0.g gVar5 = (zp0.g) v0Var.f65158w;
                if (gVar5 != null) {
                    gVar5.C(fVar4);
                }
            }
        } else {
            oh5.g gVar6 = u0Var.A;
            if (((sp0.r) ((n) gVar6).getValue()).R3()) {
                sp0.r rVar = (sp0.r) ((n) gVar6).getValue();
                rVar.getClass();
                rVar.B = segment;
            } else {
                oh5.g gVar7 = u0Var.B;
                if (((j2) ((n) gVar7).getValue()).R3()) {
                    j2 j2Var = (j2) ((n) gVar7).getValue();
                    MJID mjid = segment.f29972a;
                    o.f(mjid, "getSegmentID(...)");
                    j2Var.u4(mjid);
                }
            }
        }
        u0.O3(u0Var, segment, z16);
        return true;
    }

    @Override // mo0.a
    public boolean onDoubleTap(float f16, float f17) {
        return false;
    }

    @Override // mo0.a
    public boolean onDown(float f16, float f17) {
        if (j()) {
            return false;
        }
        if (i()) {
            return true;
        }
        PointF pointFK = k(f16, f17);
        if (pointFK == null) {
            return false;
        }
        MJHandleBoxItem.MJRectCorner mJRectCornerF = f(pointFK);
        Objects.toString(mJRectCornerF);
        if (mJRectCornerF != MJHandleBoxItem.MJRectCorner.MJRectCornerInvalid) {
            return true;
        }
        MJID mjidG = g(pointFK);
        if (mjidG == null) {
            return false;
        }
        g0 g0Var = (g0) this.f312941a;
        g0Var.getClass();
        Segment segmentT3 = g0Var.f347947a.L3().T3(mjidG);
        if (segmentT3 == null || !segmentT3.x()) {
            return false;
        }
        mjidG.toString();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    @Override // mo0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onSingleTap(float r8, float r9) {
        /*
            r7 = this;
            boolean r0 = r7.j()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            android.graphics.PointF r8 = r7.k(r8, r9)
            r9 = 0
            if (r8 != 0) goto L13
            r7.m(r1, r9)
            return r1
        L13:
            com.tencent.maas.handlebox.model.MJHandleBoxItem$MJRectCorner r0 = r7.f(r8)
            java.util.Objects.toString(r0)
            com.tencent.maas.handlebox.model.MJHandleBoxItem$MJRectCorner r2 = com.tencent.maas.handlebox.model.MJHandleBoxItem.MJRectCorner.MJRectCornerInvalid
            r3 = 1
            if (r0 != r2) goto L20
            goto L3d
        L20:
            java.lang.String r2 = "toucheSingleTabCorner"
            boolean r2 = r7.d(r2)
            if (r2 != 0) goto L2a
            goto L3d
        L2a:
            no0.a r2 = r7.h()
            if (r2 == 0) goto L33
            com.tencent.maas.moviecomposing.segments.ElementSegment r2 = r2.f312936a
            goto L34
        L33:
            r2 = r9
        L34:
            if (r2 != 0) goto L37
            goto L3d
        L37:
            boolean r4 = r2.x()
            if (r4 != 0) goto L3f
        L3d:
            r0 = r1
            goto L80
        L3f:
            oo0.a r4 = r7.f312941a
            r5 = r4
            rq0.g0 r5 = (rq0.g0) r5
            r5.getClass()
            java.lang.String r6 = "corner"
            kotlin.jvm.internal.o.g(r0, r6)
            no0.k r0 = no0.g.a(r2, r0)
            no0.k r6 = no0.k.f312957e
            if (r0 != r6) goto L56
            r0 = r1
            goto L65
        L56:
            rq0.u0 r5 = r5.f347947a
            rq0.d0 r5 = r5.B3()
            kq0.b r6 = kq0.b.f293545f
            r5.getClass()
            r5.Y3(r2, r0, r6, r1)
            r0 = r3
        L65:
            if (r0 == 0) goto L7f
            no0.a r0 = r7.h()
            if (r0 == 0) goto L7f
            com.tencent.maas.moviecomposing.segments.ElementSegment r0 = r0.f312936a
            if (r0 != 0) goto L72
            goto L7f
        L72:
            r7.n(r0)
            rq0.g0 r4 = (rq0.g0) r4
            r4.getClass()
            rq0.u0 r2 = r4.f347947a
            rq0.u0.O3(r2, r0, r1)
        L7f:
            r0 = r3
        L80:
            if (r0 == 0) goto L83
            return r3
        L83:
            com.tencent.maas.base.MJID r0 = r7.g(r8)
            if (r0 != 0) goto L8d
            r7.m(r1, r9)
            return r1
        L8d:
            boolean r8 = r7.r(r0, r8, r3, r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: no0.c.onSingleTap(float, float):boolean");
    }

    public final String p(Rect2 rect2) {
        return "Rect2(" + rect2.getOrigin().f29312x + ", " + rect2.getOrigin().f29313y + " - " + rect2.getSize().f29312x + ", " + rect2.getSize().f29313y + ')';
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object q(boolean r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof no0.b
            if (r0 == 0) goto L13
            r0 = r6
            no0.b r0 = (no0.b) r0
            int r1 = r0.f312940g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f312940g = r1
            goto L18
        L13:
            no0.b r0 = new no0.b
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f312938e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f312940g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.f312937d
            no0.c r5 = (no0.c) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r4.i()
            if (r6 == 0) goto L4b
            r0.f312937d = r4
            r0.f312940g = r3
            oo0.a r6 = r4.f312941a
            rq0.g0 r6 = (rq0.g0) r6
            java.lang.Object r5 = r6.f(r5, r0)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            r5 = r4
        L4c:
            r6 = 0
            r5.n(r6)
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: no0.c.q(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean r(com.tencent.maas.base.MJID r17, android.graphics.PointF r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: no0.c.r(com.tencent.maas.base.MJID, android.graphics.PointF, boolean, boolean):boolean");
    }
}
