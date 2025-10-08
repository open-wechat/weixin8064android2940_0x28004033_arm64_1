package rq0;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.base.MJID;
import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.CaptionSegment;
import com.tencent.maas.moviecomposing.segments.ContentDescSegment;
import com.tencent.maas.moviecomposing.segments.EmoticonSegment;
import com.tencent.maas.moviecomposing.segments.FancyTextSegment;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.maas.moviecomposing.segments.WhenWhereSegment;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class d0 extends ao0.p {
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public final oh5.g F;
    public final oh5.g G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J */
    public final oh5.g f347859J;
    public final oh5.g K;
    public final i L;

    /* renamed from: w */
    public final Map f347860w;

    /* renamed from: x */
    public final oh5.g f347861x;

    /* renamed from: y */
    public final oh5.g f347862y;

    /* renamed from: z */
    public final oh5.g f347863z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f347860w = ph5.c1.j(new oh5.l(bg.m.MovieTitle, Integer.valueOf(R.string.bvy)), new oh5.l(bg.m.ContentDesc, Integer.valueOf(R.string.bvx)), new oh5.l(bg.m.Narration, Integer.valueOf(R.string.lwv)), new oh5.l(bg.m.Caption, Integer.valueOf(R.string.m_r)), new oh5.l(bg.m.Music, Integer.valueOf(R.string.buk)), new oh5.l(bg.m.FancyText, Integer.valueOf(R.string.mbx)), new oh5.l(bg.m.WhenWhere, Integer.valueOf(R.string.mby)), new oh5.l(bg.m.Emoticon, Integer.valueOf(R.string.mbw)));
        this.f347861x = oh5.h.a(new s(this));
        this.f347862y = oh5.h.a(new a0(this));
        this.f347863z = oh5.h.a(new y(this));
        this.A = oh5.h.a(new c0(this));
        this.B = oh5.h.a(new p(this));
        this.C = oh5.h.a(new q(this));
        this.D = oh5.h.a(new k(this));
        this.E = oh5.h.a(new l(this));
        this.F = oh5.h.a(new v(this));
        this.G = oh5.h.a(new u(this));
        this.H = oh5.h.a(new o(this));
        this.I = oh5.h.a(new t(this));
        this.f347859J = oh5.h.a(new n(this));
        this.K = oh5.h.a(new b0(this));
        this.L = new i(new x(this));
    }

    public final void O3(qo0.d scene, Segment segment, di5.l regenerateBlock) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(segment, "segment");
        kotlin.jvm.internal.o.g(regenerateBlock, "regenerateBlock");
        String strB = do0.a.b(segment);
        if (strB != null && W3(scene, strB)) {
            com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(getContext());
            f0Var.d(R.string.m_m);
            f0Var.f(R.string.m_o);
            f0Var.f198396b.E = new m(regenerateBlock, segment);
            f0Var.e(R.string.m_n);
            f0Var.h();
        }
    }

    public final uo0.f0 P3() {
        return (uo0.f0) ((oh5.n) this.H).getValue();
    }

    public final vo0.c Q3() {
        return (vo0.c) ((oh5.n) this.B).getValue();
    }

    public final c5 R3() {
        return (c5) ((oh5.n) this.f347861x).getValue();
    }

    public final np0.j2 S3() {
        return (np0.j2) ((oh5.n) this.F).getValue();
    }

    public final ao0.p T3(bg.m mVar) {
        if (!R3().u4()) {
            return R3();
        }
        int iOrdinal = mVar.ordinal();
        return (iOrdinal == 5 || iOrdinal == 7) ? U3() : (iOrdinal == 8 || iOrdinal == 9) ? (sp0.r) ((oh5.n) this.f347863z).getValue() : R3();
    }

    public final zp0.v0 U3() {
        return (zp0.v0) ((oh5.n) this.f347862y).getValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005e A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean V3(bg.m r2) {
        /*
            r1 = this;
            java.lang.String r0 = "segmentType"
            kotlin.jvm.internal.o.g(r2, r0)
            int r2 = r2.ordinal()
            switch(r2) {
                case 5: goto L38;
                case 6: goto L38;
                case 7: goto L38;
                case 8: goto L19;
                case 9: goto L19;
                case 10: goto Ld;
                case 11: goto Le;
                case 12: goto L38;
                default: goto Ld;
            }
        Ld:
            goto L5e
        Le:
            np0.j2 r2 = r1.S3()
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            goto L5f
        L19:
            oh5.g r2 = r1.f347863z
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            sp0.r r2 = (sp0.r) r2
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            if (r2 != 0) goto L5c
            uo0.f0 r2 = r1.P3()
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            if (r2 == 0) goto L5e
            goto L5c
        L38:
            zp0.v0 r2 = r1.U3()
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            if (r2 != 0) goto L5c
            vo0.c r2 = r1.Q3()
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            if (r2 != 0) goto L5c
            uo0.f0 r2 = r1.P3()
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            if (r2 == 0) goto L5e
        L5c:
            r2 = 1
            goto L5f
        L5e:
            r2 = 0
        L5f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.d0.V3(bg.m):boolean");
    }

    public final boolean W3(qo0.d scene, String roleID) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(roleID, "roleID");
        MJMaterialInfo mJMaterialInfo = op0.c.f321272e;
        return (kotlin.jvm.internal.o.b(roleID, op0.f.a(scene == qo0.d.f338336o ? op0.c.f321272e : op0.c.f321273f)) || kotlin.jvm.internal.o.b(roleID, "")) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c0 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean X3(bg.m r2) {
        /*
            r1 = this;
            java.lang.String r0 = "segmentType"
            kotlin.jvm.internal.o.g(r2, r0)
            int r2 = r2.ordinal()
            switch(r2) {
                case 5: goto La2;
                case 6: goto L91;
                case 7: goto L72;
                case 8: goto L53;
                case 9: goto Ld;
                case 10: goto L41;
                case 11: goto L2f;
                case 12: goto Lf;
                default: goto Ld;
            }
        Ld:
            goto Lc2
        Lf:
            oh5.g r2 = r1.f347859J
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            fq0.s1 r2 = (fq0.s1) r2
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            if (r2 != 0) goto Lc0
            uo0.f0 r2 = r1.P3()
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            if (r2 == 0) goto Lc2
            goto Lc0
        L2f:
            oh5.g r2 = r1.G
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            pp0.o r2 = (pp0.o) r2
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            goto Lc3
        L41:
            oh5.g r2 = r1.I
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            mp0.n r2 = (mp0.n) r2
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            goto Lc3
        L53:
            oh5.g r2 = r1.A
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            wp0.q r2 = (wp0.q) r2
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            if (r2 != 0) goto Lc0
            uo0.f0 r2 = r1.P3()
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            if (r2 == 0) goto Lc2
            goto Lc0
        L72:
            oh5.g r2 = r1.C
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            sp0.d0 r2 = (sp0.d0) r2
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            if (r2 != 0) goto Lc0
            uo0.f0 r2 = r1.P3()
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            if (r2 == 0) goto Lc2
            goto Lc0
        L91:
            oh5.g r2 = r1.D
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            fq0.r r2 = (fq0.r) r2
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            goto Lc3
        La2:
            oh5.g r2 = r1.E
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            fq0.c1 r2 = (fq0.c1) r2
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            if (r2 != 0) goto Lc0
            uo0.f0 r2 = r1.P3()
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r2.f65158w
            boolean r2 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(r2)
            if (r2 == 0) goto Lc2
        Lc0:
            r2 = 1
            goto Lc3
        Lc2:
            r2 = 0
        Lc3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.d0.X3(bg.m):boolean");
    }

    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [boolean] */
    public final boolean Y3(Segment segment, no0.k kVar, kq0.b bVar, boolean z16) {
        MJID mjid;
        ?? r96;
        int iOrdinal = segment.C().ordinal();
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o oVar = this.L;
        MJID mjid2 = segment.f29972a;
        switch (iOrdinal) {
            case 5:
                Segment segment2 = (MovieTitleSegment) segment;
                int iOrdinal2 = kVar.ordinal();
                if (iOrdinal2 == 1) {
                    d4(segment2);
                    return true;
                }
                if (iOrdinal2 != 2) {
                    if (iOrdinal2 != 3) {
                        if (iOrdinal2 != 4) {
                            return true;
                        }
                        c4(segment2, false, bVar, R3().u4() ? U3() : R3());
                        return true;
                    }
                    bg.m mVarC = segment2.C();
                    kotlin.jvm.internal.o.f(mVarC, "getSegmentType(...)");
                    a4(segment2, bVar, T3(mVarC));
                    return true;
                }
                bg.m mVarC2 = segment2.C();
                kotlin.jvm.internal.o.f(mVarC2, "getSegmentType(...)");
                if (X3(mVarC2)) {
                    return true;
                }
                if (U3().R3() && !z16) {
                    return true;
                }
                if (!U3().R3() && !z16) {
                    c5 c5VarR3 = R3();
                    zp0.v0 v0VarU3 = U3();
                    dq0.f fVar = dq0.f.f215435d;
                    HashMap map = new HashMap();
                    map.put("KEY_PANEL_ARGS", new zp0.a(fVar, false));
                    c5.z4(c5VarR3, v0VarU3, map, false, bVar, 4, null);
                    return true;
                }
                if (U3().R3() && z16) {
                    zp0.v0.r4(U3(), null, bVar, 1, null);
                    return true;
                }
                if (U3().R3() || !z16) {
                    return true;
                }
                b4(bVar);
                Q3().e4((fq0.c1) ((oh5.n) this.E).getValue(), ph5.c1.h(new oh5.l("key_open_page", zo0.e.f446465e)), bVar, oVar);
                return true;
            case 6:
                Segment segment3 = (ContentDescSegment) segment;
                int iOrdinal3 = kVar.ordinal();
                if (iOrdinal3 == 1) {
                    d4(segment3);
                    return true;
                }
                if (iOrdinal3 != 2) {
                    if (iOrdinal3 != 4) {
                        return true;
                    }
                    c4(segment3, false, bVar, R3().u4() ? U3() : R3());
                    return true;
                }
                bg.m mVarC3 = segment3.C();
                kotlin.jvm.internal.o.f(mVarC3, "getSegmentType(...)");
                if (X3(mVarC3)) {
                    return true;
                }
                if (U3().R3() && !z16) {
                    return true;
                }
                if (!U3().R3() && !z16) {
                    c5 c5VarR32 = R3();
                    zp0.v0 v0VarU32 = U3();
                    dq0.f fVar2 = dq0.f.f215436e;
                    HashMap map2 = new HashMap();
                    map2.put("KEY_PANEL_ARGS", new zp0.a(fVar2, false));
                    c5.z4(c5VarR32, v0VarU32, map2, false, bVar, 4, null);
                }
                if (U3().R3() && z16) {
                    zp0.v0.q4(U3(), null, bVar, 1, null);
                    return true;
                }
                if (U3().R3() || !z16) {
                    return true;
                }
                MJTime mJTime = (ao0.w) G3().F.getValue();
                if (mJTime == null) {
                    mJTime = MJTime.ZeroTime;
                }
                pb pbVarL3 = L3();
                kotlin.jvm.internal.o.d(mJTime);
                pq0.c cVarY3 = pbVarL3.Y3(mJTime);
                if (cVarY3 == null || (mjid = cVarY3.f329848b) == null) {
                    return true;
                }
                b4(bVar);
                Q3().e4((fq0.r) ((oh5.n) this.D).getValue(), ph5.c1.h(new oh5.l("key_open_page", zo0.e.f446465e), new oh5.l("key_belonging_segment_id", mjid)), bVar, oVar);
                return true;
            case 7:
                FancyTextSegment fancyTextSegment = (FancyTextSegment) segment;
                int iOrdinal4 = kVar.ordinal();
                if (iOrdinal4 == 1) {
                    d4(fancyTextSegment);
                    return true;
                }
                if (iOrdinal4 != 2) {
                    if (iOrdinal4 != 3) {
                        if (iOrdinal4 != 4) {
                            return true;
                        }
                        c4(fancyTextSegment, false, bVar, R3().u4() ? U3() : R3());
                        return true;
                    }
                    bg.m mVarC4 = fancyTextSegment.C();
                    kotlin.jvm.internal.o.f(mVarC4, "getSegmentType(...)");
                    a4(fancyTextSegment, bVar, T3(mVarC4));
                    return true;
                }
                bg.m mVarC5 = fancyTextSegment.C();
                kotlin.jvm.internal.o.f(mVarC5, "getSegmentType(...)");
                if (X3(mVarC5)) {
                    return true;
                }
                if (U3().R3()) {
                    U3().u4(fancyTextSegment, bVar, xo0.c.f425694e);
                    return true;
                }
                b4(bVar);
                Q3().e4((sp0.d0) ((oh5.n) this.C).getValue(), ph5.c1.h(new oh5.l("key_open_page", zo0.e.f446465e), new oh5.l("key_segment_id", fancyTextSegment.f29972a), new oh5.l("key_edit_purpose", xo0.c.f425694e)), bVar, oVar);
                return true;
            case 8:
                WhenWhereSegment whenWhereSegment = (WhenWhereSegment) segment;
                int iOrdinal5 = kVar.ordinal();
                if (iOrdinal5 == 1) {
                    d4(whenWhereSegment);
                    return true;
                }
                if (iOrdinal5 != 2) {
                    if (iOrdinal5 != 3) {
                        return true;
                    }
                    bg.m mVarC6 = whenWhereSegment.C();
                    kotlin.jvm.internal.o.f(mVarC6, "getSegmentType(...)");
                    a4(whenWhereSegment, bVar, T3(mVarC6));
                    return true;
                }
                oh5.g gVar = this.f347863z;
                if (((sp0.r) ((oh5.n) gVar).getValue()).R3()) {
                    ((sp0.r) ((oh5.n) gVar).getValue()).f4(whenWhereSegment, bVar, xo0.c.f425694e);
                    return true;
                }
                R3().x4((wp0.q) ((oh5.n) this.A).getValue(), ph5.c1.h(new oh5.l("ket_dest_segment", whenWhereSegment)), !R3().u4(), bVar);
                return true;
            case 9:
                Segment segment4 = (EmoticonSegment) segment;
                int iOrdinal6 = kVar.ordinal();
                if (iOrdinal6 == 1) {
                    d4(segment4);
                    return true;
                }
                if (iOrdinal6 != 3) {
                    return true;
                }
                bg.m mVarC7 = segment4.C();
                kotlin.jvm.internal.o.f(mVarC7, "getSegmentType(...)");
                a4(segment4, bVar, T3(mVarC7));
                return true;
            case 10:
                int iOrdinal7 = kVar.ordinal();
                if (iOrdinal7 != 1) {
                    if (iOrdinal7 != 2) {
                        return true;
                    }
                    R3().x4((mp0.n) ((oh5.n) this.I).getValue(), ph5.c1.h(new oh5.l("key_dest_segment", mjid2)), !R3().u4(), bVar);
                    return true;
                }
                if (!(segment instanceof MusicSegment)) {
                    return true;
                }
                MusicSegment musicSegment = (MusicSegment) segment;
                Timeline timelineD = musicSegment.D();
                if (timelineD != null) {
                    MusicSegment.F1(musicSegment, timelineD);
                }
                bg.m mVarC8 = musicSegment.C();
                kotlin.jvm.internal.o.f(mVarC8, "getSegmentType(...)");
                e4(mVarC8);
                kotlinx.coroutines.l.d(getMainScope(), null, null, new r(this, null), 3, null);
                return true;
            case 11:
                if (j.f348043a[kVar.ordinal()] != 2) {
                    return true;
                }
                bg.m mVarC9 = segment.C();
                kotlin.jvm.internal.o.f(mVarC9, "getSegmentType(...)");
                if (X3(mVarC9)) {
                    return true;
                }
                if (S3().R3() && !z16) {
                    np0.j2 j2VarS3 = S3();
                    kotlin.jvm.internal.o.f(mjid2, "getSegmentID(...)");
                    j2VarS3.u4(mjid2);
                    return true;
                }
                if (!S3().R3() && !z16) {
                    R3().x4(S3(), ph5.c1.h(new oh5.l("NARRATION_SEGMENT_ID", mjid2)), !R3().u4(), bVar);
                    return true;
                }
                if (S3().R3() && z16) {
                    np0.j2 j2VarS32 = S3();
                    kotlin.jvm.internal.o.f(mjid2, "getSegmentID(...)");
                    np0.j2.z4(j2VarS32, null, mjid2, null, 5, null);
                    return true;
                }
                if (S3().R3() || !z16) {
                    return true;
                }
                b4(bVar);
                Q3().e4((pp0.o) ((oh5.n) this.G).getValue(), ph5.c1.h(new oh5.l("key_open_page", zo0.e.f446465e), new oh5.l("KEY_NARRATION_SEGMENT_ID", mjid2)), bVar, oVar);
                return true;
            case 12:
                Segment segment5 = (CaptionSegment) segment;
                int iOrdinal8 = kVar.ordinal();
                if (iOrdinal8 == 1) {
                    d4(segment5);
                    return true;
                }
                if (iOrdinal8 == 2) {
                    bg.m mVarC10 = segment5.C();
                    kotlin.jvm.internal.o.f(mVarC10, "getSegmentType(...)");
                    if (!X3(mVarC10) && (!U3().R3() || z16)) {
                        if (U3().R3() || z16) {
                            r96 = 1;
                        } else {
                            c5 c5VarR33 = R3();
                            zp0.v0 v0VarU33 = U3();
                            dq0.f fVar3 = dq0.f.f215438g;
                            HashMap map3 = new HashMap();
                            map3.put("KEY_PANEL_ARGS", new zp0.a(fVar3, false));
                            r96 = 1;
                            c5.z4(c5VarR33, v0VarU33, map3, false, bVar, 4, null);
                        }
                        if (U3().R3() && z16) {
                            zp0.v0.p4(U3(), null, bVar, null, 5, null);
                            return r96;
                        }
                        if (U3().R3() || !z16) {
                            return r96;
                        }
                        MJTime mJTime2 = (ao0.w) G3().F.getValue();
                        if (mJTime2 == null) {
                            mJTime2 = MJTime.ZeroTime;
                        }
                        pb pbVarL32 = L3();
                        kotlin.jvm.internal.o.d(mJTime2);
                        pq0.b bVarW3 = pbVarL32.W3(mJTime2);
                        if (bVarW3 == null) {
                            return r96;
                        }
                        if (!(bVarW3.x(bVarW3.A(), mJTime2) != null ? r96 : false)) {
                            return r96;
                        }
                        b4(bVar);
                        vo0.c cVarQ3 = Q3();
                        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k kVar2 = (fq0.s1) ((oh5.n) this.f347859J).getValue();
                        oh5.l[] lVarArr = new oh5.l[4];
                        lVarArr[0] = new oh5.l("key_open_page", zo0.e.f446465e);
                        lVarArr[r96] = new oh5.l("key_caption_segment_id", bVarW3.f329848b);
                        lVarArr[2] = new oh5.l("key_caption_language", bVarW3.A());
                        lVarArr[3] = new oh5.l("key_enable_dual_language_edit", Boolean.valueOf(bVarW3.B() != null ? r96 : false));
                        cVarQ3.e4(kVar2, ph5.c1.h(lVarArr), bVar, oVar);
                        return r96;
                    }
                }
                break;
        }
        return true;
    }

    public final boolean a4(Segment segment, kq0.b bVar, ao0.p pVar) {
        if (P3().R3()) {
            return false;
        }
        HashMap mapH = ph5.c1.h(new oh5.l("key_dest_segment_id", segment.f29972a));
        boolean z16 = !R3().u4();
        if (pVar instanceof com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k) {
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.d4((com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k) pVar, P3(), mapH, bVar, null, new w(pVar, segment), 8, null);
        } else {
            if (!(pVar instanceof c5)) {
                return false;
            }
            ((c5) pVar).x4(P3(), mapH, z16, bVar);
        }
        return true;
    }

    public final void b4(kq0.b bVar) {
        c5.z4(R3(), Q3(), null, !R3().u4(), bVar, 2, null);
    }

    public final boolean c4(Segment segment, boolean z16, kq0.b entrance, ao0.p parentUIC) {
        kotlin.jvm.internal.o.g(segment, "segment");
        kotlin.jvm.internal.o.g(entrance, "entrance");
        kotlin.jvm.internal.o.g(parentUIC, "parentUIC");
        oh5.g gVar = this.K;
        if (((ap0.a0) ((oh5.n) gVar).getValue()).R3() || !(segment instanceof bg.n)) {
            return false;
        }
        ap0.a0 a0Var = (ap0.a0) ((oh5.n) gVar).getValue();
        pb pbVarL3 = L3();
        kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
        y8 y8VarG3 = G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        tq0.g gVar2 = new tq0.g(segment, a0Var, pbVarL3, y8VarG3, getMainScope());
        String strR = is4.a.r(getContext(), R.string.mc0);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        ap0.j jVar = ap0.j.f8454e;
        HashMap map = new HashMap();
        map.put("KEY_TIMBRE_ARGS", new ap0.h(segment, gVar2, strR, jVar, z16, false, true));
        if (parentUIC instanceof c5) {
            b4(entrance);
            Q3().e4((ap0.a0) ((oh5.n) gVar).getValue(), map, entrance, this.L);
        } else {
            if (!(parentUIC instanceof com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k)) {
                return false;
            }
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.d4((com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k) parentUIC, (ap0.a0) ((oh5.n) gVar).getValue(), map, null, null, null, 28, null);
        }
        return true;
    }

    public final boolean d4(Segment segment) {
        bg.m mVarC = segment.C();
        kotlin.jvm.internal.o.f(mVarC, "getSegmentType(...)");
        k9 k9VarJ3 = J3();
        MJID mjid = segment.f29972a;
        kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
        boolean zX3 = k9.X3(k9VarJ3, mjid, false, false, 6, null);
        e4(mVarC);
        return zX3;
    }

    public final void e4(bg.m segmentType) {
        kotlin.jvm.internal.o.g(segmentType, "segmentType");
        Integer num = (Integer) this.f347860w.get(segmentType);
        if (num != null) {
            String string = js4.m.a(getContext()).getString(num.intValue());
            kotlin.jvm.internal.o.f(string, "getString(...)");
            s65.a1.f(new z(this, string));
        }
    }
}
