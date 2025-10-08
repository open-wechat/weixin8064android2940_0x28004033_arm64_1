package dz0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.feed.ui.FinderVideoFluentTransparentActivity;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderFluentVideoView;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONException;
import pp2.db;
import wq4.q04;

@cv4.b
/* loaded from: classes9.dex */
public final class w8 extends bv4.w implements y00.v0 {

    /* renamed from: d */
    public final HashMap f217494d = new HashMap();

    public pp2.k4 Ba(String feedId_playerHash) {
        kotlin.jvm.internal.o.g(feedId_playerHash, "feedId_playerHash");
        pp2.k4 k4Var = (pp2.k4) this.f217494d.remove(feedId_playerHash);
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoSurfaceViewService", "removePlayerView " + feedId_playerHash + " ret:" + k4Var, null);
        return k4Var;
    }

    public final void Ca(String feedId_playerHash, pp2.k4 player) {
        kotlin.jvm.internal.o.g(feedId_playerHash, "feedId_playerHash");
        kotlin.jvm.internal.o.g(player, "player");
        if (ya()) {
            HashMap map = this.f217494d;
            if (map.get(feedId_playerHash) != null) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderVideoSurfaceViewService", "savePlayView invalid state ".concat(feedId_playerHash), null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderVideoSurfaceViewService", "savePlayView " + feedId_playerHash + " size:" + map.size(), null);
            map.put(feedId_playerHash, player);
        }
    }

    public void aa(Activity activity) {
        if (activity == null) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderVideoSurfaceViewService", "abortTransaction return for null. ", null);
            return;
        }
        String stringExtra = activity.getIntent().getStringExtra("intent_key_view_performer");
        if (stringExtra == null) {
            stringExtra = "";
        }
        d15.v vVarA = d15.v.f207547g.a(stringExtra);
        if (vVarA != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderVideoSurfaceViewService", "abortTransaction", null);
            fa(vVarA, false);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("FinderVideoSurfaceViewService", "abortTransaction findViewPerformer == null, mediaId: " + stringExtra + ' ', null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0043 A[PHI: r5
  0x0043: PHI (r5v8 float) = (r5v3 float), (r5v5 float) binds: [B:34:0x0041, B:40:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public oh5.o da(android.content.Context r4, int r5, int r6) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r4, r0)
            boolean r0 = r4 instanceof android.app.Activity
            if (r0 == 0) goto Lf
            android.app.Activity r4 = (android.app.Activity) r4
            android.content.Context r4 = r4.getBaseContext()
        Lf:
            android.content.res.Resources r0 = r4.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.widthPixels
            android.content.res.Resources r4 = r4.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            int r4 = r4.heightPixels
            if (r0 <= r4) goto L26
            r0 = r4
        L26:
            float r4 = (float) r6
            r1 = 1065353216(0x3f800000, float:1.0)
            float r4 = r4 * r1
            float r2 = (float) r5
            float r4 = r4 / r2
            android.widget.ImageView$ScaleType r2 = android.widget.ImageView.ScaleType.CENTER_CROP
            int r2 = r2.ordinal()
            int r5 = r5 - r6
            int r5 = java.lang.Math.abs(r5)
            r6 = 10
            if (r5 > r6) goto L3d
            r4 = r0
            goto L54
        L3d:
            r5 = 1058013184(0x3f100000, float:0.5625)
            int r6 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r6 >= 0) goto L45
        L43:
            r4 = r5
            goto L51
        L45:
            int r5 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r5 >= 0) goto L4a
            goto L51
        L4a:
            r5 = 1068009609(0x3fa88889, float:1.3166667)
            int r6 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r6 >= 0) goto L43
        L51:
            float r5 = (float) r0
            float r5 = r5 * r4
            int r4 = (int) r5
        L54:
            oh5.o r5 = new oh5.o
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.<init>(r6, r0, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w8.da(android.content.Context, int, int):oh5.o");
    }

    public final void fa(d15.v vVar, boolean z16) throws JSONException {
        float f16 = (r0.A * 1000.0f) / r0.f207494p;
        Window window = vVar.f207550a.f207480b;
        int iA = window != null ? d15.x.a(window) : 0;
        d15.b action = vVar.f207550a.f207479a;
        kotlin.jvm.internal.o.g(action, "action");
        if (d15.b.f207474e == action) {
            com.tencent.mm.sdk.platformtools.m2.j("ViewFluentReporter", "return for exit", null);
            up2.g.f374700a = null;
        } else {
            up2.e eVar = up2.g.f374700a;
            if (eVar != null) {
                eVar.h(z16, f16, iA);
            }
        }
        vVar.b(false);
    }

    public void ga(Intent intent, long j16, View view, ImageView thumbView, up2.a scene, di5.l onAnimationEndCallback) {
        di5.l lVar;
        Rect rect;
        int iIntValue;
        LinkedList<FinderMedia> media;
        FinderMedia first;
        LinkedList<FinderMedia> media2;
        FinderMedia first2;
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(thumbView, "thumbView");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(onAnimationEndCallback, "onAnimationEndCallback");
        boolean zYa = ya();
        KeyEvent.Callback callbackFindViewWithTag = view.findViewWithTag("sns_video_preview_view_tag");
        pp2.k4 k4Var = callbackFindViewWithTag instanceof pp2.k4 ? (pp2.k4) callbackFindViewWithTag : null;
        if (k4Var == null) {
            KeyEvent.Callback callbackFindViewWithTag2 = view.findViewWithTag("nearby-video-preview-view-tag");
            k4Var = callbackFindViewWithTag2 instanceof pp2.k4 ? (pp2.k4) callbackFindViewWithTag2 : null;
        }
        boolean z16 = k4Var != null && k4Var.isPlaying();
        boolean z17 = k4Var != null && k4Var.getE();
        FinderObject finderObjectYg = ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Yg(j16, "", 38, false, false, "", null);
        if (!zYa || !z16 || !z17 || finderObjectYg == null) {
            onAnimationEndCallback.invoke(Boolean.FALSE);
            pp2.q6 q6Var = k4Var instanceof pp2.q6 ? (pp2.q6) k4Var : null;
            if (q6Var == null || (lVar = ((FinderFluentVideoView) q6Var).f122751g2) == null) {
                return;
            }
            lVar.invoke(-1);
            return;
        }
        Rect rectC = d15.x.c(view, false, 1, null);
        FinderObjectDesc objectDesc = finderObjectYg.getObjectDesc();
        int width = (objectDesc == null || (media2 = objectDesc.getMedia()) == null || (first2 = media2.getFirst()) == null) ? 0 : (int) first2.getWidth();
        FinderObjectDesc objectDesc2 = finderObjectYg.getObjectDesc();
        int height = (objectDesc2 == null || (media = objectDesc2.getMedia()) == null || (first = media.getFirst()) == null) ? 0 : (int) first.getHeight();
        bv4.m mVarC = bv4.n0.c(pp2.f5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        float f16 = cl2.z.f(FinderItem.Companion.a(finderObjectYg, 0).getMediaList(), "FinderFeedFullConvert", false, 2, null);
        Point pointB = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i16 = pointB.x;
        int i17 = pointB.y;
        System.nanoTime();
        boolean z18 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!z18) {
            if (i17 >= i16) {
                i16 = i17;
            }
            i17 = i16;
        }
        Context context = view.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        int iC = i17 - nk.c((Activity) context);
        bv4.m mVarC2 = bv4.n0.c(pp2.f5.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
        oh5.l lVarA = j42.a1.a((Activity) context2, f16, iC, "fluentEnterVideo", j16, 0, 0, 32, null);
        oh5.o oVar = (oh5.o) lVarA.f319907d;
        int iIntValue2 = ((Number) oVar.f319917f).intValue();
        Object obj = lVarA.f319908e;
        if (iIntValue2 == 17) {
            oh5.l lVar2 = (oh5.l) obj;
            int iIntValue3 = ((Number) lVar2.f319908e).intValue();
            int iIntValue4 = ((iC - iIntValue3) / 2) + ((Number) oVar.f319915d).intValue();
            rect = new Rect(0, iIntValue4, ((Number) lVar2.f319907d).intValue(), iIntValue3 + iIntValue4);
        } else {
            oh5.l lVar3 = (oh5.l) obj;
            rect = new Rect(0, ((Number) oVar.f319915d).intValue(), ((Number) lVar3.f319907d).intValue(), ((Number) oVar.f319915d).intValue() + ((Number) lVar3.f319908e).intValue());
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoSurfaceViewService", "fluentEnterVideo: targetRect=" + rect + ", fromRect=" + rectC + ", videoWidth=" + width + ", videoHeight=" + height + ", ratioHW=" + f16, null);
        Context context3 = view.getContext();
        kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context3;
        kotlin.jvm.internal.o.d(k4Var);
        r8 r8Var = new r8(intent, j16, onAnimationEndCallback);
        boolean z19 = ((Number) ((o32.g) ((oh5.n) a20.Lb).getValue()).p()).intValue() == 1;
        pp2.q6 q6Var2 = k4Var instanceof pp2.q6 ? (pp2.q6) k4Var : null;
        if (q6Var2 != null) {
            q6Var2.setFluentView(true);
        }
        d15.c cVar = new d15.c(d15.b.f207473d);
        d15.g gVar = cVar.f207476a;
        gVar.f207498t = -16777216;
        cVar.e(rectC);
        cVar.i(rect);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect.width(), rect.height());
        if (((Number) oVar.f319917f).intValue() == 17) {
            int iCenterY = rect.centerY();
            Point pointB2 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            int i18 = pointB2.x;
            int i19 = pointB2.y;
            System.nanoTime();
            if (!(oj.y() || oj.Q() || oj.A())) {
                if (i19 >= i18) {
                    i18 = i19;
                }
                i19 = i18;
            }
            iIntValue = iCenterY - (i19 / 2);
        } else {
            iIntValue = ((Number) oVar.f319915d).intValue();
        }
        layoutParams.topMargin = iIntValue;
        layoutParams.bottomMargin = ((Number) oVar.f319916e).intValue();
        layoutParams.gravity = ((Number) oVar.f319917f).intValue();
        gVar.f207492n = layoutParams;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        oh5.l lVar4 = (oh5.l) obj;
        layoutParams2.width = ((Number) lVar4.f319907d).intValue();
        layoutParams2.height = ((Number) lVar4.f319908e).intValue();
        layoutParams2.gravity = 17;
        gVar.f207493o = layoutParams2;
        gVar.f207494p = 240L;
        gVar.f207496r = 3000L;
        gVar.f207503y = false;
        cVar.g(FinderVideoFluentTransparentActivity.class, false);
        cVar.f(new LinearInterpolator());
        cVar.c("key_feed_id", Long.valueOf(j16));
        cVar.c("key_video_w", Integer.valueOf(width));
        cVar.c("key_video_h", Integer.valueOf(height));
        cVar.c("key_player", k4Var);
        gVar.f207482d = new n8(z19, k4Var, width, height, j16);
        gVar.f207484f = new q8(k4Var, intent, j16, r8Var, this);
        cVar.a().g(activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object ma(long r43, java.lang.String r45, int r46, long r47, pp2.k4 r49, pp2.ma r50, kotlin.coroutines.Continuation r51) {
        /*
            Method dump skipped, instructions count: 709
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w8.ma(long, java.lang.String, int, long, pp2.k4, pp2.ma, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public pp2.k4 sa(FinderObject feed, String commentScene, long j16, pp2.k4 k4Var, pp2.ma maVar, db dbVar) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoSurfaceViewService", "getPlayerView: commentScene=" + commentScene + ", feedId=" + ah0.v.t(feed.getId()) + ", continuePlayIntervalMs=" + j16 + ", reuseVideoView=" + k4Var, null);
        FinderItem finderItemA = FinderItem.Companion.a(feed, 0);
        FinderFluentVideoView finderFluentVideoView = k4Var instanceof FinderFluentVideoView ? (FinderFluentVideoView) k4Var : null;
        if (finderFluentVideoView == null) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            finderFluentVideoView = new FinderFluentVideoView(context);
        }
        finderFluentVideoView.setContinuePlayTimeLimitMs(j16);
        FeedData feedDataB = FeedData.Companion.b(finderItemA);
        q04 q04Var = feedDataB.getMediaList().get(0);
        kotlin.jvm.internal.o.f(q04Var, "get(...)");
        finderFluentVideoView.v(ej2.h.f221756a.c(feed.getId(), q04Var, false), false, feedDataB);
        finderFluentVideoView.setVideoViewFocused(true);
        if (maVar != null) {
            finderFluentVideoView.setIMMVideoViewCallback(maVar);
        }
        finderFluentVideoView.setFullScreenEnjoy(true);
        finderFluentVideoView.setLoop(true);
        finderFluentVideoView.setMute(true);
        if (dbVar != null) {
            finderFluentVideoView.setDownloadCallback(new v8(dbVar));
        }
        Ca(ah0.v.t(feedDataB.getFeedId()) + '_' + finderFluentVideoView.hashCode(), finderFluentVideoView);
        return finderFluentVideoView;
    }

    public final boolean ya() {
        a20 a20Var = a20.f118939a;
        return (((Number) ((o32.g) ((oh5.n) a20.Kb).getValue()).p()).intValue() != 1 || oj.A() || oj.Q()) ? false : true;
    }
}
