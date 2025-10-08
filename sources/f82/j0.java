package f82;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.live.core.view.LiveVideoViewCompatCover;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.rtmp.ui.TXCloudVideoView;
import java.util.Map;
import org.json.JSONException;
import wq4.jp1;
import wq4.tz3;
import wq4.uz3;
import x52.c2;
import y00.y0;

@cv4.b
/* loaded from: classes3.dex */
public final class j0 extends bv4.w implements y00.n0 {

    /* renamed from: d */
    public long f227257d;

    public static void Fa(j0 j0Var, d15.v vVar, xh0.w wVar, y0 y0Var, di5.a aVar, int i16, Object obj) {
        TXCloudVideoView videoView;
        di5.a aVar2 = (i16 & 8) != 0 ? null : aVar;
        j0Var.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.j("FinderLiveSurfaceViewService", "handlePlayerInPlaying==start", null);
        LiveVideoViewCompatCover liveVideoViewCompatCover = (LiveVideoViewCompatCover) vVar.f207552c;
        if (liveVideoViewCompatCover == null || (videoView = liveVideoViewCompatCover.getVideoView()) == null) {
            return;
        }
        ((xh0.t) wVar).I(videoView, new f0(y0Var, vVar, aVar2, jElapsedRealtime));
    }

    public static final oh5.l aa(j0 j0Var, Context context, int i16, int i17) {
        j0Var.getClass();
        if (i16 <= 0 || i17 <= 0) {
            return new oh5.l(-1, -1);
        }
        boolean z16 = i16 >= i17;
        int i18 = nk.b(context).x;
        int i19 = nk.b(context).y;
        if (i18 < i19) {
            return new oh5.l(-1, Integer.valueOf(z16 ? (i17 * i18) / i16 : -1));
        }
        return new oh5.l(Integer.valueOf(z16 ? (i16 * i19) / i17 : -1), -1);
    }

    public static final void da(j0 j0Var, d15.v vVar, boolean z16) throws JSONException {
        j0Var.getClass();
        float f16 = (r3.A * 1000.0f) / r3.f207494p;
        Window window = vVar.f207550a.f207480b;
        int iA = window != null ? d15.x.a(window) : 0;
        d15.b action = vVar.f207550a.f207479a;
        kotlin.jvm.internal.o.g(action, "action");
        if (d15.b.f207474e == action) {
            m2.j("ViewFluentReporter", "return for exit", null);
            up2.g.f374700a = null;
        } else {
            up2.e eVar = up2.g.f374700a;
            if (eVar != null) {
                eVar.h(z16, f16, iA);
            }
        }
    }

    public final void Ba(ni0.s sVar, aj0.c cVar, int i16, int i17) {
        m2.j("FinderLiveSurfaceViewService", "[onChangeResolution] videoWidth=" + i16 + " videoHeight=" + i17, null);
        if (sVar != null) {
            sVar.J1 = i16;
        }
        if (sVar != null) {
            sVar.K1 = i17;
        }
        if (sVar != null) {
            sVar.M1 = (i16 * 1.0f) / i17;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("EVT_PARAM1", i16);
        bundle.putInt("EVT_PARAM2", i17);
        cVar.statusChange(aj0.b.K1, bundle);
    }

    public final void Ca(y0 y0Var, Rect rect, Rect rect2, Activity activity, long j16, int i16, int i17, xh0.w wVar, Map map, di5.q qVar) {
        if (rect2.isEmpty()) {
            rect2.set(g82.a.f236748a.b(i16, i17));
        }
        d15.c cVar = new d15.c(d15.b.f207473d);
        cVar.f207476a.f207498t = y0Var != null ? y0Var.f428604a : -16777216;
        cVar.e(rect);
        cVar.i(rect2);
        long j17 = y0Var != null ? y0Var.f428605b : 240L;
        d15.g gVar = cVar.f207476a;
        gVar.f207494p = j17;
        gVar.f207496r = 3000L;
        gVar.f207503y = false;
        cVar.f207476a.f207480b = activity != null ? activity.getWindow() : null;
        cVar.f207476a.f207481c = activity != null ? activity.getWindow() : null;
        cVar.g(OccupyFinderUI2.class, false);
        cVar.f(new LinearInterpolator());
        cVar.c("key_feed_id", Long.valueOf(j16));
        cVar.c("key_video_w", Integer.valueOf(i16));
        cVar.c("key_video_h", Integer.valueOf(i17));
        cVar.c("key_player", wVar);
        cVar.d(map);
        cVar.f207476a.f207483e = b0.f227209d;
        cVar.f207476a.f207482d = new c0(map, j16);
        cVar.f207476a.f207484f = new e0(wVar, y0Var, qVar, j16, this);
        cVar.a().g(activity);
    }

    public Object fa(jp1 jp1Var) {
        tz3 tz3Var;
        com.tencent.mm.protobuf.g gVar;
        if (jp1Var == null || (tz3Var = (tz3) jp1Var.getCustom(23)) == null || (gVar = tz3Var.f411177m) == null) {
            return null;
        }
        uz3 uz3Var = new uz3();
        uz3Var.parseFrom(gVar.g());
        return uz3Var.f412116f;
    }

    public Object ga(String streamId, String nickname, long j16, long j17, jp1 jp1Var) {
        kotlin.jvm.internal.o.g(streamId, "streamId");
        kotlin.jvm.internal.o.g(nickname, "nickname");
        return new xh0.g0(streamId, nickname, j16, j17, SystemClock.elapsedRealtime(), jp1Var);
    }

    public void ma(Activity activity, long j16, View clickView, Rect targetRect, Map extraParams, di5.p enterLiveCall) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(clickView, "clickView");
        kotlin.jvm.internal.o.g(targetRect, "targetRect");
        kotlin.jvm.internal.o.g(extraParams, "extraParams");
        kotlin.jvm.internal.o.g(enterLiveCall, "enterLiveCall");
        if (targetRect.isEmpty()) {
            targetRect.set(g82.a.f236748a.b(clickView.getWidth(), clickView.getHeight()));
        }
        d15.c cVar = new d15.c(d15.b.f207473d);
        cVar.f207476a.f207498t = -16777216;
        cVar.f207476a.f207488j.set(d15.x.c(clickView, false, 1, null));
        cVar.i(targetRect);
        d15.g gVar = cVar.f207476a;
        gVar.f207494p = 240L;
        gVar.f207496r = 3000L;
        gVar.f207503y = true;
        cVar.b(activity.getResources().getDimensionPixelOffset(R.dimen.cn));
        cVar.f207476a.f207480b = activity.getWindow();
        cVar.g(OccupyFinderUI2.class, false);
        cVar.f207476a.f207502x = false;
        cVar.f(new LinearInterpolator());
        cVar.c("key_feed_id", Long.valueOf(j16));
        cVar.d(extraParams);
        cVar.f207476a.f207482d = new r(clickView, targetRect);
        cVar.f207476a.f207483e = s.f227303d;
        cVar.f207476a.f207484f = new t(this, enterLiveCall, j16);
        cVar.a().g(activity);
    }

    public boolean q9() {
        c2 c2Var = c2.f420104a;
        return (((Number) ((o32.g) ((oh5.n) c2.U).getValue()).p()).intValue() != 1 || oj.A() || oj.Q()) ? false : true;
    }

    public void sa(Activity activity, long j16, View clickView, Rect targetRect, int i16, int i17, xh0.w player, Map extraParams, y0 y0Var, di5.q enterLiveCall) {
        kotlin.jvm.internal.o.g(clickView, "clickView");
        kotlin.jvm.internal.o.g(targetRect, "targetRect");
        kotlin.jvm.internal.o.g(player, "player");
        kotlin.jvm.internal.o.g(extraParams, "extraParams");
        kotlin.jvm.internal.o.g(enterLiveCall, "enterLiveCall");
        Ca(y0Var, d15.x.c(clickView, false, 1, null), targetRect, activity, j16, i16, i17, player, extraParams, enterLiveCall);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.b02 ya(android.content.Context r5, long r6, long r8) {
        /*
            r4 = this;
            wq4.b02 r0 = new wq4.b02
            r0.<init>()
            java.lang.Class<nz.q> r1 = nz.q.class
            bv4.m r1 = bv4.n0.c(r1)
            nz.q r1 = (nz.q) r1
            mz.m r1 = (mz.m) r1
            r1.getClass()
            java.lang.String r1 = ex1.a.f224471n
            if (r5 == 0) goto L1e
            boolean r2 = r5 instanceof androidx.appcompat.app.AppCompatActivity
            if (r2 == 0) goto L1b
            goto L1c
        L1b:
            r5 = 0
        L1c:
            if (r5 != 0) goto L24
        L1e:
            com.tencent.mm.plugin.finder.assist.w1 r5 = com.tencent.mm.plugin.finder.assist.w1.f97146a
            android.content.Context r5 = r5.b()
        L24:
            boolean r2 = r5 instanceof androidx.appcompat.app.AppCompatActivity
            if (r2 == 0) goto L4f
            r2 = r5
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            d05.z r3 = d05.z.f207384a
            d05.v r2 = r3.a(r2)
            java.lang.Class<pp2.k9> r3 = pp2.k9.class
            d05.c r2 = r2.c(r3)
            pp2.k9 r2 = (pp2.k9) r2
            com.tencent.mm.plugin.finder.viewmodel.component.jz r2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r2
            int r2 = r2.f126830m
            if (r2 != 0) goto L49
            boolean r3 = r5 instanceof com.tencent.mm.plugin.finder.ui.MMFinderUI
            if (r3 == 0) goto L49
            com.tencent.mm.plugin.finder.ui.MMFinderUI r5 = (com.tencent.mm.plugin.finder.ui.MMFinderUI) r5
            int r2 = r5.getA()
        L49:
            if (r2 == 0) goto L4f
            java.lang.String r1 = java.lang.String.valueOf(r2)
        L4f:
            r5 = 0
            r0.set(r5, r1)
            r1 = 3
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r0.set(r1, r6)
            r6 = 4
            java.lang.Long r7 = java.lang.Long.valueOf(r8)
            r0.set(r6, r7)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "SurfaceView_"
            r6.<init>(r7)
            long r7 = nt0.kc.c()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r7 = 1
            r0.set(r7, r6)
            r6 = 5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r0.set(r6, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f82.j0.ya(android.content.Context, long, long):wq4.b02");
    }
}
