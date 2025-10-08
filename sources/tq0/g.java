package tq0;

import ap0.a0;
import bg.m;
import bg.n;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.r6;
import ho0.s;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.x0;
import oh5.f0;
import rq0.pb;
import rq0.y8;

/* loaded from: classes6.dex */
public final class g implements ap0.a {

    /* renamed from: a, reason: collision with root package name */
    public final Segment f366533a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f366534b;

    /* renamed from: c, reason: collision with root package name */
    public final pb f366535c;

    /* renamed from: d, reason: collision with root package name */
    public final y8 f366536d;

    /* renamed from: e, reason: collision with root package name */
    public final x0 f366537e;

    /* renamed from: f, reason: collision with root package name */
    public final a f366538f;

    /* JADX WARN: Multi-variable type inference failed */
    public g(Segment originSegment, a0 timbrePanelUIC, pb timelineUIC, y8 playbackControlUIC, x0 mainScope) {
        o.g(originSegment, "originSegment");
        o.g(timbrePanelUIC, "timbrePanelUIC");
        o.g(timelineUIC, "timelineUIC");
        o.g(playbackControlUIC, "playbackControlUIC");
        o.g(mainScope, "mainScope");
        this.f366533a = originSegment;
        this.f366534b = timbrePanelUIC;
        this.f366535c = timelineUIC;
        this.f366536d = playbackControlUIC;
        this.f366537e = mainScope;
        this.f366538f = new a(this, (n) originSegment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object h(g gVar, Segment segment, String str, String str2, String str3, Continuation continuation) {
        gVar.getClass();
        m2.j("ElementSegmentTextReadL", "applyAdjustableSpeech: roleFilePath " + str3 + " roleID " + str + " roleFilePath " + str3, null);
        o.e(segment, "null cannot be cast to non-null type com.tencent.maas.moviecomposing.segments.TextToSpeechAdjustable");
        n nVar = (n) segment;
        nVar.k(str, str2);
        String strE = nVar.e();
        o.f(strE, "getAudioFilePath(...)");
        if (strE.length() == 0) {
            nVar.i(str3);
        } else {
            nVar.h(str3);
        }
        Object objT3 = y8.T3(gVar.f366536d, null, null, false, continuation, 7, null);
        return objT3 == uh5.a.f373049d ? objT3 : f0.f319900a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0078 -> B:23:0x007a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0087 -> B:27:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0089 -> B:28:0x0091). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object i(tq0.g r7, op0.c r8, java.util.List r9, kotlin.coroutines.Continuation r10) {
        /*
            r7.getClass()
            boolean r0 = r10 instanceof tq0.f
            if (r0 == 0) goto L16
            r0 = r10
            tq0.f r0 = (tq0.f) r0
            int r1 = r0.f366532m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f366532m = r1
            goto L1b
        L16:
            tq0.f r0 = new tq0.f
            r0.<init>(r7, r10)
        L1b:
            java.lang.Object r10 = r0.f366530h
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f366532m
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r7 = r0.f366529g
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r0.f366528f
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.Object r9 = r0.f366527e
            op0.c r9 = (op0.c) r9
            java.lang.Object r2 = r0.f366526d
            tq0.g r2 = (tq0.g) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7a
        L3a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L42:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r9 = r9.iterator()
            r6 = r8
            r8 = r7
            r7 = r9
            r9 = r6
        L52:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L97
            java.lang.Object r2 = r7.next()
            com.tencent.maas.moviecomposing.segments.Segment r2 = (com.tencent.maas.moviecomposing.segments.Segment) r2
            boolean r4 = r9.b()
            if (r4 == 0) goto L7d
            r0.f366526d = r8
            r0.f366527e = r9
            r0.f366528f = r10
            r0.f366529g = r7
            r0.f366532m = r3
            java.lang.String r4 = "onTimbreAudition"
            java.lang.Object r2 = r8.j(r2, r4, r0)
            if (r2 != r1) goto L78
            goto L9a
        L78:
            r2 = r8
            r8 = r10
        L7a:
            r10 = r8
            r8 = r2
            goto L90
        L7d:
            com.tencent.maas.base.MJID r4 = r2.f29972a
            com.tencent.maas.moviecomposing.segments.Segment r5 = r8.f366533a
            com.tencent.maas.base.MJID r5 = r5.f29972a
            boolean r4 = kotlin.jvm.internal.o.b(r4, r5)
            if (r4 != 0) goto L90
            com.tencent.maas.material.MJMaterialInfo r4 = r9.f321275a
            ko0.t r2 = do0.a.f(r2, r4)
            goto L91
        L90:
            r2 = 0
        L91:
            if (r2 == 0) goto L52
            r10.add(r2)
            goto L52
        L97:
            r1 = r10
            java.util.List r1 = (java.util.List) r1
        L9a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tq0.g.i(tq0.g, op0.c, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ap0.a
    public void a(MJID segmentID, String roleID) {
        o.g(segmentID, "segmentID");
        o.g(roleID, "roleID");
        m2.j("ElementSegmentTextReadL", "onError: segmentID " + segmentID + " roleID " + roleID, null);
    }

    @Override // ap0.a
    public void b(MJID segmentID) {
        o.g(segmentID, "segmentID");
        m2.j("ElementSegmentTextReadL", "onSubmitted: segmentID " + segmentID, null);
    }

    @Override // ap0.a
    public void c(op0.c timbreInfo) {
        o.g(timbreInfo, "timbreInfo");
        Segment segment = timbreInfo.f321276b;
        Segment segmentK = k(segment != null ? segment.f29972a : null);
        if (segmentK == null) {
            String str = z.f182616a;
            segmentK = null;
        }
        if (segmentK == null) {
            return;
        }
        m2.j("ElementSegmentTextReadL", "onCancelTimbre: segmentType " + segmentK.C(), null);
        m mVarC = segmentK.C();
        o.f(mVarC, "getSegmentType(...)");
        a0 a0Var = this.f366534b;
        a0Var.getClass();
        ap0.g gVar = (ap0.g) a0Var.C.get(mVarC);
        if (gVar != null) {
            ((s) ((oh5.n) gVar.f8444d).getValue()).a();
        }
        l.d(this.f366537e, null, null, new c(this, segmentK, null), 3, null);
    }

    @Override // ap0.a
    public void d(op0.c timbreInfo) {
        o.g(timbreInfo, "timbreInfo");
        Segment segment = timbreInfo.f321276b;
        Segment segmentK = k(segment != null ? segment.f29972a : null);
        if (segmentK == null) {
            String str = z.f182616a;
            segmentK = null;
        }
        if (segmentK == null) {
            return;
        }
        m2.j("ElementSegmentTextReadL", "onTimbreAudition: ", null);
        l.d(this.f366537e, null, null, new e(timbreInfo, this, segmentK, null), 3, null);
    }

    @Override // ap0.a
    public void e(do0.e roleResult) {
        Segment segment;
        r6 r6Var;
        o.g(roleResult, "roleResult");
        m2.j("ElementSegmentTextReadL", "onRoleResult: roleResult " + roleResult, null);
        Segment segmentK = k(roleResult.f215122a);
        if (segmentK == null) {
            String str = z.f182616a;
            segment = null;
        } else {
            segment = segmentK;
        }
        if (segment == null || (r6Var = roleResult.f215125d) == null) {
            return;
        }
        l.d(this.f366537e, null, null, new d(this, segment, roleResult, r6Var, null), 3, null);
    }

    @Override // ap0.a
    public boolean f(op0.c timbreInfo) {
        Segment segment;
        o.g(timbreInfo, "timbreInfo");
        Segment segment2 = timbreInfo.f321276b;
        Segment segmentK = k(segment2 != null ? segment2.f29972a : null);
        if (segmentK == null) {
            String str = z.f182616a;
            segment = null;
        } else {
            segment = segmentK;
        }
        boolean z16 = true;
        if (segment == null) {
            return true;
        }
        int iOrdinal = segment.C().ordinal();
        if (iOrdinal != 5) {
            if (iOrdinal == 6) {
                List listV3 = this.f366535c.V3();
                l.d(this.f366537e, null, null, new b(this, timbreInfo, listV3, segment, null), 3, null);
                if (listV3.size() > 1 && !timbreInfo.b()) {
                    z16 = false;
                }
            } else if (iOrdinal != 7) {
                m2.e("ElementSegmentTextReadL", "onApplyTimbre:  why segmentType " + segment.C(), null);
            }
        }
        m2.j("ElementSegmentTextReadL", "onApplyTimbre: segmentType " + segment.C() + " result " + z16, null);
        return z16;
    }

    @Override // ap0.a
    public void g(op0.c timbreInfo) {
        o.g(timbreInfo, "timbreInfo");
        m2.j("ElementSegmentTextReadL", "onPreSelect: ", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object j(Segment segment, String str, Continuation continuation) {
        o.e(segment, "null cannot be cast to non-null type com.tencent.maas.moviecomposing.segments.TextToSpeechAdjustable");
        n nVar = (n) segment;
        m2.j("ElementSegmentTextReadL", "clearSpeech: tag " + str, null);
        nVar.d();
        nVar.f();
        Object objT3 = y8.T3(this.f366536d, null, null, false, continuation, 7, null);
        return objT3 == uh5.a.f373049d ? objT3 : f0.f319900a;
    }

    public final Segment k(MJID mjid) {
        if (mjid == null) {
            return null;
        }
        Segment segmentT3 = this.f366535c.T3(mjid);
        if (segmentT3 instanceof n) {
            return segmentT3;
        }
        return null;
    }
}
