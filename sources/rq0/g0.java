package rq0;

import android.view.View;
import com.tencent.maas.base.MJID;
import com.tencent.maas.base.Rect2;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.segments.Segment;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class g0 implements oo0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f347947a;

    public g0(u0 u0Var) {
        this.f347947a = u0Var;
    }

    public final void a(Segment segment) {
        u0 u0Var = this.f347947a;
        PlaybackSession playbackSessionX3 = u0Var.X3();
        if (playbackSessionX3 != null) {
            jq0.t tVar = (jq0.t) ((oh5.n) u0Var.H).getValue();
            tVar.getClass();
            kotlin.jvm.internal.o.g(segment, "segment");
            ((jq0.l) tVar.f282088a).b(Integer.valueOf(((int) tVar.f282093f.top) - ((int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 10))));
            tVar.f282095h = true;
            Rect2 rect2 = tVar.f282090c;
            Objects.toString(rect2);
            playbackSessionX3.beginTrackingSafeArea(segment.f29972a, rect2, tVar);
        }
    }

    public final void b() {
        u0 u0Var = this.f347947a;
        PlaybackSession playbackSessionX3 = u0Var.X3();
        if (playbackSessionX3 != null) {
            jq0.t tVar = (jq0.t) ((oh5.n) u0Var.H).getValue();
            tVar.getClass();
            jq0.l lVar = (jq0.l) tVar.f282088a;
            lVar.b(null);
            String safaPlaceTip = tVar.f282091d;
            kotlin.jvm.internal.o.f(safaPlaceTip, "safaPlaceTip");
            lVar.c(safaPlaceTip, false);
            playbackSessionX3.endTrackingSafeArea();
            tVar.f282095h = false;
            lVar.a();
        }
    }

    public Vec2 c() {
        u0 u0Var = this.f347947a;
        View view = u0Var.E;
        if (view != null) {
            u0Var.L.set(view.getScaleX(), view.getScaleY());
        }
        return u0Var.L;
    }

    public boolean d() {
        PlaybackSession playbackSessionX3 = this.f347947a.X3();
        return playbackSessionX3 != null && playbackSessionX3.isHandleBoxEnabled();
    }

    public boolean e(Segment segment) {
        kotlin.jvm.internal.o.g(segment, "segment");
        MJID mjid = segment.f29972a;
        kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
        u0 u0Var = this.f347947a;
        if (!u0Var.Y3(mjid)) {
            return false;
        }
        MJTime mJTimeY3 = u0Var.G3().Y3();
        MJTimeRange mJTimeRangeB = segment.B();
        kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
        return mJTimeRangeB.containsTime(mJTimeY3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object f(boolean r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof rq0.e0
            if (r0 == 0) goto L13
            r0 = r6
            rq0.e0 r0 = (rq0.e0) r0
            int r1 = r0.f347893g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f347893g = r1
            goto L18
        L13:
            rq0.e0 r0 = new rq0.e0
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f347891e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f347893g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.f347890d
            rq0.g0 r5 = (rq0.g0) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.f347890d = r4
            r0.f347893g = r3
            rq0.u0 r6 = r4.f347947a
            java.lang.Object r5 = rq0.u0.P3(r6, r5, r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            r5 = r4
        L44:
            r5.b()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.g0.f(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
