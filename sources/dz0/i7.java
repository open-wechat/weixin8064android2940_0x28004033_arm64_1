package dz0;

import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import pp2.eb;
import wq4.jp1;
import wq4.rz3;
import wq4.tz3;
import wq4.uz3;

/* loaded from: classes3.dex */
public final class i7 implements ta {

    /* renamed from: b */
    public static final i7 f217222b = new i7();

    @Override // dz0.ta
    public void a(View view, AppCompatActivity contextActivity, eb feedData, up2.a scene, di5.p onAnimationEndCallback) {
        rz3 rz3Var;
        rz3 rz3Var2;
        com.tencent.mm.protobuf.g gVar;
        rz3 rz3Var3;
        tz3 tz3Var;
        com.tencent.mm.protobuf.g gVar2;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(contextActivity, "contextActivity");
        kotlin.jvm.internal.o.g(feedData, "feedData");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(onAnimationEndCallback, "onAnimationEndCallback");
        StringBuilder sb6 = new StringBuilder("fluentLiveClick objectUserName: ");
        String str = feedData.f329436a;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFluentAnimUti", sb6.toString(), null);
        boolean z16 = str.length() > 0;
        jp1 jp1Var = feedData.f329439d;
        if (z16) {
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (com.tencent.mm.sdk.platformtools.x8.D0(str, np2.c.e(context))) {
                bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                na.n4((na) mVarC, contextActivity, feedData.f329437b, feedData.f329438c, jp1Var == null ? new jp1() : jp1Var, null, null, null, null, feedData.f329440e, null, null, 1776, null);
                return;
            }
        }
        y72.e eVar = y72.e.f432722a;
        if ((eVar.d() && !eVar.a(feedData)) && !gp.b.m(contextActivity, false, null)) {
            ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
            if (qb2.f8.f334356a.c()) {
                KeyEvent.Callback callbackFindViewWithTag = view.findViewWithTag("nearby-live-preview-view-tag");
                dc5.f fVar = callbackFindViewWithTag instanceof dc5.f ? (dc5.f) callbackFindViewWithTag : null;
                if (fVar == null) {
                    ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                    Object objI = viewGroup != null ? j42.a1.i(viewGroup, R.id.td4, "nearby-live-preview-view-tag") : null;
                    fVar = objI instanceof dc5.f ? (dc5.f) objI : null;
                }
                View viewFindViewById = view.findViewById(R.id.o70);
                if (viewFindViewById == null) {
                    viewFindViewById = feedData.f329442g;
                }
                View view2 = viewFindViewById;
                boolean zY = ah0.v.y(jp1Var != null ? (int) jp1Var.getLong(32) : 0, 256);
                boolean z17 = fVar != null && fVar.isPlaying();
                boolean z18 = jp1Var != null && jp1Var.getInteger(2) == 1;
                boolean z19 = fVar != null && fVar.getIsFirstFrameRendered();
                TextureView textureView = fVar != null ? fVar.getTextureView() : null;
                boolean z26 = (textureView != null ? textureView.getSurfaceTexture() : null) != null;
                StringBuilder sb7 = new StringBuilder("startSwitchOutFromSquare animation for feed:");
                long j16 = feedData.f329437b;
                sb7.append(ah0.v.t(j16));
                sb7.append(" liveStatusOpen:");
                sb7.append(z18);
                sb7.append(" isPlaying:");
                sb7.append(z17);
                sb7.append(" isAudioMode");
                sb7.append(zY);
                sb7.append(" isFirstFrameRendered:");
                sb7.append(z19);
                sb7.append(" isSurfaceTextureAvailable:");
                sb7.append(z26);
                sb7.append("  liveView:");
                sb7.append(fVar);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFluentAnimUti", sb7.toString(), null);
                if (z17 && z19 && !zY && z18 && z26) {
                    com.tencent.mm.sdk.platformtools.m2.s("FinderLiveFluentAnimUti", "startSwitchOutFromSquare video animation for feed:" + ah0.v.t(j16) + " liveView:" + fVar, null);
                    if (fVar == null) {
                        onAnimationEndCallback.invoke(Boolean.FALSE, null);
                        return;
                    }
                    g7 g7Var = new g7(onAnimationEndCallback);
                    long j17 = feedData.f329437b;
                    if (!((f82.j0) bv4.n0.c(f82.j0.class)).q9()) {
                        up2.g.f374700a = new up2.e(feedData.f329437b, up2.f.f374696e, up2.d.f374671i, scene.ordinal(), -1L);
                        y72.j jVar = new y72.j(scene, j17, jp1Var != null ? jp1Var.getLong(0) : 0L, view, fVar.getC(), fVar.getD(), fVar.getE(), (xh0.w) fVar.d(), fVar.getTextureView(), false, false);
                        jVar.f432740m = view.findViewById(R.id.icp);
                        y72.m.f432745a.i(contextActivity, jVar).b(new d7(g7Var));
                        return;
                    }
                    up2.g.f374700a = new up2.e(feedData.f329437b, up2.f.f374697f, up2.d.f374669g, scene.ordinal(), -1L);
                    Object objK = fVar.k();
                    yh0.c cVar = objK instanceof yh0.c ? (yh0.c) objK : null;
                    if (cVar == null) {
                        return;
                    }
                    int c16 = fVar.getC();
                    int d16 = fVar.getD();
                    Rect rectB = g82.a.f236748a.b(c16, d16);
                    boolean zF = fVar.f();
                    fVar.stop();
                    ((f82.j0) bv4.n0.c(f82.j0.class)).sa(contextActivity, j17, zF ? fVar.getCoverView() : fVar.p(), rectB, c16, d16, cVar, ph5.c1.h(new oh5.l("key_enter_type", 2), new oh5.l("key_enter_scene", scene), new oh5.l("key_enter_square_preview_mode", Integer.valueOf(zF ? 1 : 0))), feedData.f329443h, new c7(cVar, g7Var));
                    return;
                }
                if (!z18 || view2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("FinderLiveFluentAnimUti", "startSwitchOutFromSquare no animation for feed:" + ah0.v.t(j16) + " liveView:" + fVar, null);
                    onAnimationEndCallback.invoke(Boolean.FALSE, null);
                    return;
                }
                h7 h7Var = new h7(onAnimationEndCallback);
                long j18 = feedData.f329437b;
                String string = jp1Var != null && jp1Var.getInteger(42) == 1 ? "" : jp1Var != null ? jp1Var.getString(3) : null;
                f82.j0 j0Var = (f82.j0) bv4.n0.c(f82.j0.class);
                if (j0Var.q9()) {
                    up2.g.f374700a = new up2.e(feedData.f329437b, up2.f.f374697f, up2.d.f374671i, scene.ordinal(), -1L);
                    Rect rectB2 = g82.a.f236748a.b(view2.getWidth(), view2.getHeight());
                    oh5.l[] lVarArr = new oh5.l[5];
                    lVarArr[0] = new oh5.l("key_enter_type", 1);
                    lVarArr[1] = new oh5.l("liveUrl", string);
                    if (jp1Var == null || (tz3Var = (tz3) jp1Var.getCustom(23)) == null || (gVar2 = tz3Var.f411177m) == null) {
                        rz3Var3 = null;
                    } else {
                        uz3 uz3Var = new uz3();
                        uz3Var.parseFrom(gVar2.g());
                        rz3Var3 = uz3Var.f412116f;
                    }
                    lVarArr[2] = new oh5.l("liveSdkChannelParams", rz3Var3);
                    String strD = vi0.g0.f381988a.d(string);
                    lVarArr[3] = new oh5.l("playerInfoData", new xh0.g0(strD == null ? "" : strD, feedData.f329441f, jp1Var != null ? jp1Var.getLong(0) : 0L, feedData.f329437b, SystemClock.elapsedRealtime(), feedData.f329439d));
                    lVarArr[4] = new oh5.l("key_enter_scene", scene);
                    j0Var.ma(contextActivity, j18, view2, rectB2, ph5.c1.h(lVarArr), new e7(h7Var));
                    return;
                }
                up2.g.f374700a = new up2.e(feedData.f329437b, up2.f.f374696e, up2.d.f374671i, scene.ordinal(), -1L);
                long j19 = jp1Var != null ? jp1Var.getLong(0) : 0L;
                ViewParent parent = view2.getParent();
                kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup2 = (ViewGroup) parent;
                String str2 = string == null ? "" : string;
                boolean z27 = !((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(jp1Var);
                if (jp1Var != null) {
                    tz3 tz3Var2 = (tz3) jp1Var.getCustom(23);
                    if (tz3Var2 == null || (gVar = tz3Var2.f411177m) == null) {
                        rz3Var2 = null;
                    } else {
                        uz3 uz3Var2 = new uz3();
                        uz3Var2.parseFrom(gVar.g());
                        rz3Var2 = uz3Var2.f412116f;
                    }
                    rz3Var = rz3Var2;
                } else {
                    rz3Var = null;
                }
                String strD2 = vi0.g0.f381988a.d(string);
                y72.r rVarI = y72.m.f432745a.i(contextActivity, new y72.g(scene, j18, j19, viewGroup2, view2, str2, z27, rz3Var, new xh0.g0(strD2 == null ? "" : strD2, feedData.f329441f, jp1Var != null ? jp1Var.getLong(0) : 0L, j18, SystemClock.elapsedRealtime(), feedData.f329439d)));
                com.tencent.mm.sdk.platformtools.m2.s("FinderLiveFluentAnimUti", "startSwitchOutFromSquare image animation for feed:".concat(ah0.v.t(j16)), null);
                rVarI.b(new f7(h7Var));
                return;
            }
        }
        onAnimationEndCallback.invoke(Boolean.FALSE, null);
    }

    @Override // dz0.ta
    public void b(View clickedRootView, AppCompatActivity contextActivity, BaseFinderFeed feed, up2.a scene, di5.p onAnimationEndCallback) {
        kotlin.jvm.internal.o.g(clickedRootView, "clickedRootView");
        kotlin.jvm.internal.o.g(contextActivity, "contextActivity");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(onAnimationEndCallback, "onAnimationEndCallback");
        a(clickedRootView, contextActivity, new eb(feed.getFeedObject().getUserName(), feed.getFeedObject().getId(), feed.getFeedObject().getObjectNonceId(), feed.getFeedObject().getLiveInfo(), feed.c0(), feed.getFeedObject().getNickName(), null, null, 192, null), scene, onAnimationEndCallback);
    }

    public final void c(View view, AppCompatActivity contextActivity, BaseFinderFeed feed, up2.a scene, di5.p onAnimationEndCallback) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(contextActivity, "contextActivity");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(onAnimationEndCallback, "onAnimationEndCallback");
        a(view, contextActivity, new eb(feed.getFeedObject().getUserName(), feed.getFeedObject().getId(), feed.getFeedObject().getObjectNonceId(), feed.getFeedObject().getLiveInfo(), feed.c0(), feed.getFeedObject().getNickName(), null, null, 192, null), scene, onAnimationEndCallback);
    }
}
