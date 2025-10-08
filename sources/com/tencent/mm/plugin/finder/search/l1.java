package com.tencent.mm.plugin.finder.search;

import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.a6;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.convert.xe;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.qa;
import java.util.ArrayList;
import nt0.kc;
import org.json.JSONException;
import wq4.al2;
import wq4.jp1;
import wq4.jt1;
import wq4.mu0;
import wq4.zd2;
import xm2.n9;
import xm2.o9;

/* loaded from: classes2.dex */
public final class l1 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ BaseFinderFeed f118318d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f118319e;

    /* renamed from: f */
    public final /* synthetic */ FinderFeedSearchUI f118320f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f118321g;

    /* renamed from: h */
    public final /* synthetic */ int f118322h;

    public l1(BaseFinderFeed baseFinderFeed, di5.a aVar, FinderFeedSearchUI finderFeedSearchUI, c75.s0 s0Var, int i16) {
        this.f118318d = baseFinderFeed;
        this.f118319e = aVar;
        this.f118320f = finderFeedSearchUI;
        this.f118321g = s0Var;
        this.f118322h = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, Resources.NotFoundException {
        mu0 mu0Var;
        FinderJumpInfo finderJumpInfo;
        String string;
        o9 videoView;
        StringBuilder sb6 = new StringBuilder("getMoreMenuItemSelectedListener feed ");
        BaseFinderFeed feed = this.f118318d;
        sb6.append(feed);
        sb6.append(' ');
        sb6.append(i16);
        sb6.append(" menuItem:");
        sb6.append(menuItem.getItemId());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", sb6.toString(), null);
        di5.a aVar = this.f118319e;
        if (aVar != null) {
            aVar.invoke();
        }
        int itemId = menuItem.getItemId();
        dl2.l lVar = dl2.l.f214847a;
        int i17 = this.f118322h;
        r7 r7Var = r7.f97042a;
        c75.s0 s0Var = this.f118321g;
        fk2.n3 n3Var = fk2.n3.f230498a;
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        FinderFeedSearchUI activity = this.f118320f;
        switch (itemId) {
            case 99:
                int iIndexOf = activity.f118119z.indexOf(feed);
                if (iIndexOf >= 0) {
                    RecyclerView recyclerView = activity.L;
                    if (recyclerView == null) {
                        kotlin.jvm.internal.o.o("recyclerView");
                        throw null;
                    }
                    androidx.recyclerview.widget.k2 itemAnimator = recyclerView.getItemAnimator();
                    androidx.recyclerview.widget.z zVar = new androidx.recyclerview.widget.z();
                    zVar.f7810d = 2000L;
                    RecyclerView recyclerView2 = activity.L;
                    if (recyclerView2 == null) {
                        kotlin.jvm.internal.o.o("recyclerView");
                        throw null;
                    }
                    recyclerView2.setItemAnimator(zVar);
                    RecyclerView recyclerView3 = activity.L;
                    if (recyclerView3 == null) {
                        kotlin.jvm.internal.o.o("recyclerView");
                        throw null;
                    }
                    recyclerView3.postDelayed(new g1(activity, itemAnimator), zVar.f7810d);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "defaultItemAnimator.removeDuration =" + zVar.f7810d, null);
                    c52.q qVar = c52.q.f19659a;
                    AppCompatActivity context = activity.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    c52.q.e(qVar, context, feed.getFeedObject().getId(), feed.getFeedObject().getObjectNonceId(), false, 8, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "[UNINTEREST] pos error " + iIndexOf, null);
                }
                activity.getClass();
                n3Var.c(activity, "button_uninterested", feed.getItemId(), this.f118322h);
                return;
            case 101:
                if (md2.j4.f304079a.C(feed)) {
                    jp1 liveInfo = feed.getFeedObject().getLiveInfo();
                    if (liveInfo != null) {
                        long j16 = liveInfo.getLong(0);
                        c52.b bVar = c52.b.f19625a;
                        AppCompatActivity context2 = activity.getContext();
                        kotlin.jvm.internal.o.f(context2, "getContext(...)");
                        AppCompatActivity context3 = activity.getContext();
                        kotlin.jvm.internal.o.f(context3, "getContext(...)");
                        bVar.g(context2, ((jz) d05.z.f207384a.a(context3).a(jz.class)).J3(), j16, feed.getFeedObject().getUserName(), (112 & 16) != 0 ? null : null, (112 & 32) != 0 ? 62 : 0, (112 & 64) != 0 ? null : null);
                    }
                } else {
                    c52.b bVar2 = c52.b.f19625a;
                    AppCompatActivity context4 = activity.getContext();
                    kotlin.jvm.internal.o.f(context4, "getContext(...)");
                    c52.b.c(bVar2, context4, this.f118318d, 0L, 0, 12, null);
                }
                activity.getClass();
                n3Var.c(activity, "button_complaint", feed.getItemId(), this.f118322h);
                return;
            case 102:
                r7.D(r7Var, this.f118320f, feed.getFeedObject(), null, 3, new h1(feed), 4, null);
                activity.getClass();
                n3Var.c(activity, "button_forward_friend", feed.getItemId(), this.f118322h);
                return;
            case 103:
                r7.G(r7Var, this.f118320f, this.f118318d, null, 0, 0, 28, null);
                if (feed.getFeedObject().isLiveFeed()) {
                    cc5.a aVar2 = cc5.a.f22923a;
                    jp1 liveInfo2 = feed.getFeedObject().getLiveInfo();
                    String strValueOf = String.valueOf(liveInfo2 != null ? Long.valueOf(liveInfo2.getLong(0)) : null);
                    String strValueOf2 = String.valueOf(feed.getFeedObject().getFeedObject().getId());
                    String username = feed.getFeedObject().getFeedObject().getUsername();
                    String str = xe.f99248x0;
                    aVar2.a(strValueOf, strValueOf2, username, xe.f99248x0, "2", "0", (128 & 64) != 0 ? null : null, (128 & 128) != 0 ? "" : null);
                }
                activity.getClass();
                n3Var.c(activity, "button_forward_friendcircle", feed.getItemId(), this.f118322h);
                return;
            case 104:
                sf2.v0.b(sf2.v0.f355628a, this.f118318d, this.f118320f, null, null, 12, null);
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                fk2.f3 f3Var = (fk2.f3) mVarC;
                AppCompatActivity context5 = activity.getContext();
                kotlin.jvm.internal.o.f(context5, "getContext(...)");
                fk2.f3.og(f3Var, context5, true, feed.getItemId(), false, 8, null);
                return;
            case 106:
                AppCompatActivity context6 = activity.getContext();
                kotlin.jvm.internal.o.f(context6, "getContext(...)");
                lVar.b(context6, feed, false, new k1(activity));
                return;
            case 107:
                AppCompatActivity context7 = activity.getContext();
                kotlin.jvm.internal.o.f(context7, "getContext(...)");
                lVar.b(context7, feed, true, new j1(activity));
                return;
            case 109:
                AppCompatActivity context8 = activity.getContext();
                kotlin.jvm.internal.o.f(context8, "getContext(...)");
                com.tencent.mm.plugin.finder.assist.v4.S(v4Var, context8, this.f118318d, this.f118321g, this.f118322h, 0, 16, null);
                return;
            case 113:
                AppCompatActivity context9 = activity.getContext();
                kotlin.jvm.internal.o.f(context9, "getContext(...)");
                r7.I(r7Var, context9, this.f118318d, null, 0, 12, null);
                activity.getClass();
                n3Var.c(activity, "textstatus_in_menu", feed.getItemId(), this.f118322h);
                if (feed.getFeedObject().isLiveFeed()) {
                    cc5.a aVar3 = cc5.a.f22923a;
                    jp1 liveInfo3 = feed.getFeedObject().getLiveInfo();
                    String strValueOf3 = String.valueOf(liveInfo3 != null ? Long.valueOf(liveInfo3.getLong(0)) : null);
                    String strValueOf4 = String.valueOf(feed.getFeedObject().getFeedObject().getId());
                    String username2 = feed.getFeedObject().getFeedObject().getUsername();
                    String str2 = xe.f99248x0;
                    aVar3.a(strValueOf3, strValueOf4, username2, xe.f99248x0, "3", "0", (128 & 64) != 0 ? null : null, (128 & 128) != 0 ? "" : null);
                    return;
                }
                return;
            case 114:
                FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) s0Var.n(R.id.ghd);
                kotlin.jvm.internal.o.d(finderFullSeekBarLayout);
                n9.j(finderFullSeekBarLayout, null, false, 3, null);
                a6 a6Var = a6.f96519a;
                AppCompatActivity context10 = activity.getContext();
                kotlin.jvm.internal.o.f(context10, "getContext(...)");
                a6Var.d(context10, this.f118318d, 2L, (24 & 8) != 0, (24 & 16) != 0 ? "" : null, (24 & 32) != 0 ? "" : null, (24 & 64) != 0 ? 0 : 0, (24 & 128) != 0 ? null : this.f118321g, new i1(finderFullSeekBarLayout));
                activity.getClass();
                n3Var.c(activity, "button_set_bell", feed.getItemId(), this.f118322h);
                return;
            case 116:
                ArrayList arrayList = new ArrayList();
                View viewN = s0Var.n(R.id.ee3);
                if (viewN != null) {
                    arrayList.add(viewN);
                }
                FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
                o9 videoView2 = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
                FinderThumbPlayerProxy finderThumbPlayerProxy = videoView2 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView2 : null;
                if (finderThumbPlayerProxy != null) {
                    c75.s0 s0Var2 = this.f118321g;
                    activity.getClass();
                    androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(FinderSpeedControlUIC.class);
                    kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                    FinderSpeedControlUIC.P3((FinderSpeedControlUIC) c1VarA, s0Var2, arrayList, finderThumbPlayerProxy, 0, false, null, 56, null);
                }
                activity.getClass();
                n3Var.c(activity, "button_speedplay", feed.getItemId(), this.f118322h);
                return;
            case 119:
                AppCompatActivity context11 = activity.getContext();
                kotlin.jvm.internal.o.f(context11, "getContext(...)");
                v4Var.V(context11, feed);
                return;
            case 120:
                kotlin.jvm.internal.o.g(activity, "activity");
                kotlin.jvm.internal.o.g(feed, "feed");
                r90.p4 p4Var = (r90.p4) bv4.n0.c(r90.p4.class);
                byte[] byteArray = feed.getFeedObject().getFeedObject().toByteArray();
                ((q90.t4) p4Var).getClass();
                SnsMethodCalculate.markStartTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                if (byteArray == null) {
                    SnsMethodCalculate.markEndTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                    return;
                } else {
                    z04.a.f440986a.a(activity, 2, byteArray, 0, 9);
                    SnsMethodCalculate.markEndTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                    return;
                }
            case 121:
                AppCompatActivity context12 = activity.getContext();
                kotlin.jvm.internal.o.f(context12, "getContext(...)");
                v4Var.P(context12, feed);
                return;
            case 200:
                AppCompatActivity context13 = activity.getContext();
                kotlin.jvm.internal.o.f(context13, "getContext(...)");
                v4Var.W(feed, context13, dl2.c0.f214813a.f(feed.getFeedObject().getFromAppId()));
                return;
            case 201:
                activity.getClass();
                v4Var.f0(activity, feed);
                return;
            case 202:
                y42.t2 t2Var = y42.t2.f429717a;
                AppCompatActivity context14 = activity.getContext();
                kotlin.jvm.internal.o.f(context14, "getContext(...)");
                activity.getClass();
                t2Var.Q(context14, feed, i17, false);
                return;
            case 207:
                activity.getClass();
                v4Var.d0(activity, feed, i17);
                return;
            case 209:
                AppCompatActivity context15 = activity.getContext();
                kotlin.jvm.internal.o.f(context15, "getContext(...)");
                kotlin.jvm.internal.o.g(feed, "feed");
                zd2 object_extend = feed.getFeedObject().getFeedObject().getObject_extend();
                if (object_extend == null || (mu0Var = (mu0) object_extend.getCustom(11)) == null || (finderJumpInfo = (FinderJumpInfo) mu0Var.getCustom(0)) == null) {
                    return;
                }
                y42.t2.g(y42.t2.f429717a, context15, new y42.l0(finderJumpInfo), 0, null, 12, null);
                return;
            case 210:
                AppCompatActivity context16 = activity.getContext();
                kotlin.jvm.internal.o.f(context16, "getContext(...)");
                v4Var.h0(context16, feed, s0Var);
                return;
            case 213:
                com.tencent.mm.plugin.finder.assist.k2 k2Var = com.tencent.mm.plugin.finder.assist.k2.f96832a;
                k2Var.a(feed.getFeedObject());
                AppCompatActivity context17 = activity.getContext();
                kotlin.jvm.internal.o.f(context17, "getContext(...)");
                k2Var.b(context17);
                return;
            case 215:
                AppCompatActivity context18 = activity.getContext();
                kotlin.jvm.internal.o.f(context18, "getContext(...)");
                v4Var.c0(context18, feed);
                return;
            case 216:
                AppCompatActivity context19 = activity.getContext();
                kotlin.jvm.internal.o.f(context19, "getContext(...)");
                kotlin.jvm.internal.o.g(feed, "feed");
                zd2 object_extend2 = feed.getFeedObject().getFeedObject().getObject_extend();
                if (object_extend2 == null || (string = object_extend2.getString(46)) == null) {
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("rawUrl", string);
                oq4.l.j(context19, "webview", ".ui.tools.WebViewUI", intent, null);
                return;
            case 218:
                AppCompatActivity context20 = activity.getContext();
                kotlin.jvm.internal.o.f(context20, "getContext(...)");
                v4Var.e0(context20, feed);
                return;
            case 219:
                AppCompatActivity context21 = activity.getContext();
                kotlin.jvm.internal.o.f(context21, "getContext(...)");
                com.tencent.mm.plugin.finder.assist.v4.b0(v4Var, context21, this.f118318d, null, 4, null);
                return;
            case 301:
            case 302:
                activity.getClass();
                androidx.lifecycle.c1 c1VarA2 = d05.z.f207384a.a(activity).a(FinderBulletUIC.class);
                kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
                FinderBulletUIC.D3((FinderBulletUIC) c1VarA2, this.f118321g, false, true, false, 8, null);
                return;
            case 305:
                v4Var.K(this.f118321g, true, this.f118318d, this.f118322h, activity.f118119z);
                return;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET /* 306 */:
                v4Var.K(this.f118321g, false, this.f118318d, this.f118322h, activity.f118119z);
                return;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE /* 307 */:
                AppCompatActivity context22 = activity.getContext();
                kotlin.jvm.internal.o.f(context22, "getContext(...)");
                androidx.lifecycle.c1 c1VarA3 = d05.z.f207384a.a(context22).a(com.tencent.mm.plugin.finder.viewmodel.component.n2.class);
                kotlin.jvm.internal.o.f(c1VarA3, "get(...)");
                ((com.tencent.mm.plugin.finder.viewmodel.component.n2) c1VarA3).D3(s0Var, false);
                activity.getClass();
                n3Var.c(activity, "button_minimize", feed.getItemId(), this.f118322h);
                return;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR /* 308 */:
                AppCompatActivity context23 = activity.getContext();
                kotlin.jvm.internal.o.f(context23, "getContext(...)");
                v4Var.H(context23, feed);
                return;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL /* 309 */:
                FinderVideoLayout finderVideoLayout2 = (FinderVideoLayout) s0Var.n(R.id.e_k);
                float currentPlayMs = (finderVideoLayout2 == null || (videoView = finderVideoLayout2.getVideoView()) == null) ? 0.0f : videoView.getCurrentPlayMs() / videoView.getVideoDurationMs();
                we2.u0 u0Var = we2.u0.f391426a;
                AppCompatActivity context24 = activity.getContext();
                kotlin.jvm.internal.o.f(context24, "getContext(...)");
                u0Var.a("Finder.FinderFeedSearchUI", "", context24, this.f118318d, true, true, currentPlayMs);
                return;
            case 312:
                AppCompatActivity context25 = activity.getContext();
                kotlin.jvm.internal.o.f(context25, "getContext(...)");
                v4Var.L(context25, s0Var, feed, activity.P);
                return;
            case 313:
                AppCompatActivity context26 = activity.getContext();
                kotlin.jvm.internal.o.f(context26, "getContext(...)");
                v4Var.J(context26, feed, s0Var, menuItem);
                return;
            case 403:
                qa qaVar = (qa) bv4.n0.c(qa.class);
                AppCompatActivity context27 = activity.getContext();
                kotlin.jvm.internal.o.f(context27, "getContext(...)");
                jt1 jt1Var = new jt1();
                jt1Var.set(4, Long.valueOf(kc.a()));
                jt1Var.set(3, 1);
                ((f12.a1) qaVar).sb(context27, jt1Var);
                AppCompatActivity context28 = activity.getContext();
                kotlin.jvm.internal.o.f(context28, "getContext(...)");
                al2 al2VarJ3 = ((jz) d05.z.f207384a.a(context28).a(jz.class)).J3();
                bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                pp2.qa.j5((pp2.qa) mVarC2, yc2.q1.N2, ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "1")), al2VarJ3.getString(1), Integer.valueOf(al2VarJ3.getInteger(5)).toString(), null, null, false, 112, null);
                return;
            default:
                qo4.w1 w1Var = activity.Y;
                if (w1Var != null) {
                    ((com.tencent.mm.pluginsdk.forward.m) w1Var).Fa((tw4.h4) menuItem, new f1(feed, activity, menuItem, i17));
                    return;
                } else {
                    kotlin.jvm.internal.o.o("quickMenuHelper");
                    throw null;
                }
        }
    }
}
