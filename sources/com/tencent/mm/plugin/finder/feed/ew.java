package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LiveNotInterestedClickEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.jp1;
import wq4.jt1;
import wq4.mu0;
import wq4.vt2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class ew implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f100819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100820e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f100821f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f100822g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f100823h;

    public ew(yx yxVar, BaseFinderFeed baseFinderFeed, di5.a aVar, c75.s0 s0Var, int i16) {
        this.f100819d = yxVar;
        this.f100820e = baseFinderFeed;
        this.f100821f = aVar;
        this.f100822g = s0Var;
        this.f100823h = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, Resources.NotFoundException {
        String string;
        oh5.f0 f0Var;
        xm2.o9 videoView;
        vt2 video_tmpl_info;
        mu0 mu0Var;
        FinderJumpInfo finderJumpInfo;
        yx yxVar = this.f100819d;
        String str = yxVar.T;
        StringBuilder sb6 = new StringBuilder("[getMoreMenuItemSelectedListener] feed ");
        BaseFinderFeed feed = this.f100820e;
        sb6.append(feed);
        sb6.append(' ');
        sb6.append(i16);
        sb6.append(" menuItem:");
        sb6.append(menuItem.getItemId());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        di5.a aVar = this.f100821f;
        if (aVar != null) {
            aVar.invoke();
        }
        int itemId = menuItem.getItemId();
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        if (itemId == 215) {
            v4Var.c0(yxVar.f105314g, feed);
        }
        if (itemId == 216) {
            MMActivity context = yxVar.f105314g;
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(feed, "feed");
            zd2 object_extend = feed.getFeedObject().getFeedObject().getObject_extend();
            if (object_extend == null || (string = object_extend.getString(46)) == null) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("rawUrl", string);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        if (itemId == 218) {
            v4Var.e0(yxVar.f105314g, feed);
            return;
        }
        if (itemId == 219) {
            com.tencent.mm.plugin.finder.assist.v4.b0(v4Var, yxVar.f105314g, this.f100820e, null, 4, null);
            return;
        }
        if (itemId == 301 || itemId == 302) {
            MMActivity activity = yxVar.f105314g;
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(FinderBulletUIC.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            FinderBulletUIC.D3((FinderBulletUIC) c1VarA, this.f100822g, false, true, false, 8, null);
            return;
        }
        c75.s0 s0Var = this.f100822g;
        fk2.n3 n3Var = fk2.n3.f230498a;
        if (itemId == 99) {
            List<E> listOfType = yxVar.C.getListOfType(BaseFinderFeed.class);
            int iIndexOf = listOfType.indexOf(feed);
            if (iIndexOf < 0) {
                com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, "[not interested] pos error=" + iIndexOf + ", feed=" + feed + ", dataList=" + listOfType, null);
                return;
            }
            boolean z16 = feed instanceof sf2.f1;
            c52.q.f19659a.d(yxVar.f105314g, feed.getFeedObject().getId(), feed.getFeedObject().getObjectNonceId(), feed.getFeedObject().isLiveFeed());
            if (z16) {
                LiveNotInterestedClickEvent liveNotInterestedClickEvent = new LiveNotInterestedClickEvent();
                liveNotInterestedClickEvent.f51821g.f214648a = feed.getItemId();
                liveNotInterestedClickEvent.e();
            }
            yxVar.getClass();
            if (feed.getFeedObject().isLiveFeed()) {
                MMActivity context2 = yxVar.f105314g;
                kotlin.jvm.internal.o.g(context2, "context");
                com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context2).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                bv4.m mVarC = bv4.n0.c(pp2.qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa qaVar = (pp2.qa) mVarC;
                yc2.q1 q1Var = yc2.q1.S1;
                oh5.l[] lVarArr = new oh5.l[3];
                jp1 liveInfo = feed.getFeedObject().getLiveInfo();
                lVarArr[0] = new oh5.l("liveId", String.valueOf(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null));
                lVarArr[1] = new oh5.l("feedId", String.valueOf(feed.getFeedObject().getFeedObject().getId()));
                lVarArr[2] = new oh5.l("panel_sence", "1");
                pp2.qa.j5(qaVar, q1Var, ph5.c1.k(lVarArr), al2VarJ3 != null ? al2VarJ3.getString(1) : null, String.valueOf(al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null), feed.c0(), null, false, 96, null);
            }
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("feed_uninterest_clk", s0Var.itemView, null, 24617);
            n3Var.c(yxVar.f105314g, "button_uninterested", feed.getItemId(), this.f100823h);
            return;
        }
        if (itemId == 116) {
            if (yxVar.f105318m != null) {
                ArrayList arrayList = new ArrayList();
                View viewN = s0Var.n(R.id.f41053ee3);
                if (viewN != null) {
                    arrayList.add(viewN);
                }
                FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
                xm2.o9 videoView2 = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
                FinderThumbPlayerProxy finderThumbPlayerProxy = videoView2 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView2 : null;
                if (finderThumbPlayerProxy != null) {
                    MMActivity activity2 = yxVar.f105314g;
                    kotlin.jvm.internal.o.g(activity2, "activity");
                    androidx.lifecycle.c1 c1VarA2 = d05.z.f207384a.a(activity2).a(FinderSpeedControlUIC.class);
                    kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
                    FinderSpeedControlUIC.P3((FinderSpeedControlUIC) c1VarA2, s0Var, arrayList, finderThumbPlayerProxy, 0, false, null, 56, null);
                }
            }
            n3Var.c(yxVar.f105314g, "button_speedplay", feed.getItemId(), this.f100823h);
            return;
        }
        if (itemId == 213) {
            com.tencent.mm.plugin.finder.assist.k2 k2Var = com.tencent.mm.plugin.finder.assist.k2.f96832a;
            k2Var.a(feed.getFeedObject());
            k2Var.b(yxVar.f105314g);
            return;
        }
        if (itemId == 403) {
            dz0.qa qaVar2 = (dz0.qa) bv4.n0.c(dz0.qa.class);
            MMActivity mMActivity = yxVar.f105314g;
            jt1 jt1Var = new jt1();
            jt1Var.set(4, Long.valueOf(nt0.kc.a()));
            jt1Var.set(3, 1);
            ((f12.a1) qaVar2).sb(mMActivity, jt1Var);
            MMActivity activity3 = yxVar.f105314g;
            kotlin.jvm.internal.o.g(activity3, "activity");
            al2 al2VarJ32 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity3).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
            bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC2, yc2.q1.N2, ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "1")), al2VarJ32.getString(1), Integer.valueOf(al2VarJ32.getInteger(5)).toString(), null, null, false, 112, null);
            return;
        }
        if (itemId == 312) {
            v4Var.L(yxVar.f105314g, s0Var, feed, yxVar.F);
            return;
        }
        if (itemId == 313) {
            v4Var.J(yxVar.f105314g, feed, s0Var, menuItem);
            return;
        }
        switch (itemId) {
            case 305:
                v4Var.K(this.f100822g, true, this.f100820e, this.f100823h, yxVar.C.getDataListJustForAdapter());
                break;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET /* 306 */:
                v4Var.K(this.f100822g, false, this.f100820e, this.f100823h, yxVar.C.getDataListJustForAdapter());
                break;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE /* 307 */:
                FinderHomeTabFragment finderHomeTabFragment = yxVar.f105315h;
                if (finderHomeTabFragment != null) {
                    com.tencent.mm.plugin.finder.viewmodel.component.hh hhVar = (com.tencent.mm.plugin.finder.viewmodel.component.hh) d05.z.f207384a.b(finderHomeTabFragment).e(com.tencent.mm.plugin.finder.viewmodel.component.hh.class);
                    if (hhVar != null) {
                        hhVar.f126566i = true;
                    }
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    MMActivity activity4 = yxVar.f105314g;
                    kotlin.jvm.internal.o.g(activity4, "activity");
                    com.tencent.mm.plugin.finder.viewmodel.component.hh hhVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.hh) d05.z.f207384a.a(activity4).e(com.tencent.mm.plugin.finder.viewmodel.component.hh.class);
                    if (hhVar2 != null) {
                        hhVar2.f126566i = true;
                    }
                }
                MMActivity activity5 = yxVar.f105314g;
                kotlin.jvm.internal.o.g(activity5, "activity");
                ((com.tencent.mm.plugin.finder.viewmodel.component.n2) d05.z.f207384a.a(activity5).a(com.tencent.mm.plugin.finder.viewmodel.component.n2.class)).D3(s0Var, false);
                n3Var.c(yxVar.f105314g, "button_minimize", feed.getItemId(), this.f100823h);
                break;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR /* 308 */:
                v4Var.H(yxVar.f105314g, feed);
                break;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL /* 309 */:
                FinderVideoLayout finderVideoLayout2 = (FinderVideoLayout) s0Var.n(R.id.e_k);
                we2.u0.f391426a.a(yxVar.T, "", yxVar.f105314g, this.f100820e, true, true, (finderVideoLayout2 == null || (videoView = finderVideoLayout2.getVideoView()) == null) ? 0.0f : videoView.getCurrentPlayMs() / videoView.getVideoDurationMs());
                break;
            default:
                com.tencent.mm.plugin.finder.assist.r7 r7Var = com.tencent.mm.plugin.finder.assist.r7.f97042a;
                switch (itemId) {
                    case 101:
                        if (md2.j4.f304079a.C(feed)) {
                            MMActivity context3 = yxVar.f105314g;
                            kotlin.jvm.internal.o.g(context3, "context");
                            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context3).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                            al2 al2VarJ33 = jzVar2 != null ? jzVar2.J3() : null;
                            bv4.m mVarC3 = bv4.n0.c(pp2.qa.class);
                            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                            pp2.qa qaVar3 = (pp2.qa) mVarC3;
                            yc2.q1 q1Var2 = yc2.q1.T1;
                            oh5.l[] lVarArr2 = new oh5.l[3];
                            jp1 liveInfo2 = feed.getFeedObject().getLiveInfo();
                            lVarArr2[0] = new oh5.l("liveId", String.valueOf(liveInfo2 != null ? Long.valueOf(liveInfo2.getLong(0)) : null));
                            lVarArr2[1] = new oh5.l("feedId", ah0.v.t(feed.getFeedObject().getFeedObject().getId()));
                            lVarArr2[2] = new oh5.l("panel_sence", "1");
                            pp2.qa.j5(qaVar3, q1Var2, ph5.c1.k(lVarArr2), al2VarJ33 != null ? al2VarJ33.getString(1) : null, String.valueOf(al2VarJ33 != null ? Integer.valueOf(al2VarJ33.getInteger(5)) : null), feed.c0(), null, false, 96, null);
                            jp1 liveInfo3 = feed.getFeedObject().getLiveInfo();
                            if (liveInfo3 != null) {
                                long j16 = liveInfo3.getLong(0);
                                c52.b bVar = c52.b.f19625a;
                                MMActivity activity6 = yxVar.f105314g;
                                kotlin.jvm.internal.o.g(activity6, "activity");
                                bVar.g(activity6, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity6).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), j16, feed.getFeedObject().getUserName(), (112 & 16) != 0 ? null : null, (112 & 32) != 0 ? 62 : 0, (112 & 64) != 0 ? null : feed);
                            }
                        } else {
                            c52.b.c(c52.b.f19625a, yxVar.f105314g, this.f100820e, 0L, 0, 12, null);
                        }
                        n3Var.c(yxVar.f105314g, "button_complaint", feed.getItemId(), this.f100823h);
                        break;
                    case 102:
                        Bundle bundle = new Bundle();
                        feed.getClass();
                        int i17 = this.f100823h;
                        dz0.qa qaVar4 = (dz0.qa) bv4.n0.c(dz0.qa.class);
                        yc2.q1 q1Var3 = yc2.q1.f434294i;
                        MMActivity activity7 = yxVar.f105314g;
                        kotlin.jvm.internal.o.g(activity7, "activity");
                        ((f12.a1) qaVar4).hb(q1Var3, feed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity7).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
                        r7Var.C(yxVar.f105314g, feed.getFeedObject(), bundle, 3, new cw(feed, yxVar));
                        n3Var.c(yxVar.f105314g, "button_forward_friend", feed.getItemId(), i17);
                        break;
                    case 103:
                        com.tencent.mm.plugin.finder.assist.r7.G(r7Var, yxVar.f105314g, this.f100820e, null, 0, 0, 28, null);
                        if (feed.getFeedObject().isLiveFeed()) {
                            cc5.a aVar2 = cc5.a.f22923a;
                            jp1 liveInfo4 = feed.getFeedObject().getLiveInfo();
                            String strValueOf = String.valueOf(liveInfo4 != null ? Long.valueOf(liveInfo4.getLong(0)) : null);
                            String strValueOf2 = String.valueOf(feed.getFeedObject().getFeedObject().getId());
                            String username = feed.getFeedObject().getFeedObject().getUsername();
                            String str2 = com.tencent.mm.plugin.finder.convert.xe.f99248x0;
                            aVar2.a(strValueOf, strValueOf2, username, com.tencent.mm.plugin.finder.convert.xe.f99248x0, "2", "0", (128 & 64) != 0 ? null : null, (128 & 128) != 0 ? "" : feed.c0());
                        }
                        n3Var.c(yxVar.f105314g, "button_forward_friendcircle", feed.getItemId(), this.f100823h);
                        dz0.qa qaVar5 = (dz0.qa) bv4.n0.c(dz0.qa.class);
                        yc2.q1 q1Var4 = yc2.q1.f434300m;
                        MMActivity activity8 = yxVar.f105314g;
                        kotlin.jvm.internal.o.g(activity8, "activity");
                        ((f12.a1) qaVar5).hb(q1Var4, feed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity8).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
                        break;
                    case 104:
                        sf2.v0.b(sf2.v0.f355628a, this.f100820e, yxVar.f105314g, null, null, 12, null);
                        bv4.m mVarC4 = bv4.n0.c(fk2.f3.class);
                        kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                        fk2.f3.og((fk2.f3) mVarC4, yxVar.f105314g, true, feed.getItemId(), false, 8, null);
                        break;
                    default:
                        dl2.l lVar = dl2.l.f214847a;
                        switch (itemId) {
                            case 106:
                                lVar.b(yxVar.f105314g, feed, false, new xv(yxVar));
                                break;
                            case 107:
                                lVar.b(yxVar.f105314g, feed, true, new dw(yxVar));
                                break;
                            case 108:
                                if (feed.e()) {
                                    com.tencent.mm.plugin.finder.assist.v4.Q(v4Var, yxVar.f105314g, this.f100820e, 0, null, 12, null);
                                    break;
                                }
                                break;
                            case 109:
                                v4Var.R(yxVar.f105314g, this.f100820e, this.f100822g, this.f100823h, yxVar.f105321p);
                                break;
                            default:
                                switch (itemId) {
                                    case 112:
                                        Intent intent2 = new Intent();
                                        intent2.putExtra("KEY_FROM_SCENE", 1);
                                        intent2.putExtra("KEY_USERNAME", np2.c.e(yxVar.f105314g));
                                        intent2.putExtra("KEY_FINDER_SELF_FLAG", true);
                                        intent2.putExtra("KEY_IS_FULLSCREEN", true);
                                        intent2.putExtra("KEY_ENABLE_SWITCH_PREVIEW_MODE", false);
                                        j42.z.b(intent2, 0, ph5.b0.c(feed), null, null);
                                        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Hg(yxVar.f105314g, intent2);
                                        break;
                                    case 113:
                                        com.tencent.mm.plugin.finder.assist.r7.I(r7Var, yxVar.f105314g, this.f100820e, null, 0, 12, null);
                                        n3Var.c(yxVar.f105314g, "textstatus_in_menu", feed.getItemId(), this.f100823h);
                                        if (feed.getFeedObject().isLiveFeed()) {
                                            cc5.a aVar3 = cc5.a.f22923a;
                                            jp1 liveInfo5 = feed.getFeedObject().getLiveInfo();
                                            String strValueOf3 = String.valueOf(liveInfo5 != null ? Long.valueOf(liveInfo5.getLong(0)) : null);
                                            String strValueOf4 = String.valueOf(feed.getFeedObject().getFeedObject().getId());
                                            String username2 = feed.getFeedObject().getFeedObject().getUsername();
                                            String str3 = com.tencent.mm.plugin.finder.convert.xe.f99248x0;
                                            aVar3.a(strValueOf3, strValueOf4, username2, com.tencent.mm.plugin.finder.convert.xe.f99248x0, "3", "0", (128 & 64) != 0 ? null : null, (128 & 128) != 0 ? "" : null);
                                        }
                                        dz0.qa qaVar6 = (dz0.qa) bv4.n0.c(dz0.qa.class);
                                        yc2.q1 q1Var5 = yc2.q1.f434302n;
                                        MMActivity activity9 = yxVar.f105314g;
                                        kotlin.jvm.internal.o.g(activity9, "activity");
                                        ((f12.a1) qaVar6).hb(q1Var5, feed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity9).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
                                        break;
                                    case 114:
                                        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) s0Var.n(R.id.ghd);
                                        kotlin.jvm.internal.o.d(finderFullSeekBarLayout);
                                        xm2.n9.j(finderFullSeekBarLayout, null, false, 3, null);
                                        com.tencent.mm.plugin.finder.assist.a6.f96519a.d(yxVar.f105314g, this.f100820e, 2L, (24 & 8) != 0, (24 & 16) != 0 ? "" : null, (24 & 32) != 0 ? "" : null, (24 & 64) != 0 ? 0 : 0, (24 & 128) != 0 ? null : this.f100822g, new yv(finderFullSeekBarLayout, yxVar));
                                        n3Var.c(yxVar.f105314g, "button_set_bell", feed.getItemId(), this.f100823h);
                                        break;
                                    default:
                                        switch (itemId) {
                                            case 118:
                                                FinderObjectDesc objectDesc = feed.getFeedObject().getFeedObject().getObjectDesc();
                                                vt2 video_tmpl_info2 = objectDesc != null ? objectDesc.getVideo_tmpl_info() : null;
                                                if (video_tmpl_info2 == null) {
                                                    MMActivity mMActivity2 = yxVar.f105314g;
                                                    tw4.u7.g(mMActivity2, mMActivity2.getString(R.string.d0c));
                                                } else {
                                                    Intent intent3 = new Intent();
                                                    int i18 = video_tmpl_info2.f412820e;
                                                    int i19 = i18 != 1 ? i18 != 3 ? -1 : 16 : 13;
                                                    fk2.k2 k2Var2 = fk2.k2.f230402a;
                                                    k2Var2.V(k2Var2.i(yxVar.f105314g, 53, false));
                                                    JSONObject jSONObject = new JSONObject();
                                                    jSONObject.put("shoot_same_feedid", ((fk2.f3) bv4.n0.c(fk2.f3.class)).sa(feed.getFeedObject().getFeedObject().getId()));
                                                    String string2 = jSONObject.toString();
                                                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                                                    k2Var2.U(wk5.i0.r(string2, ",", ";", false));
                                                    pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
                                                    MMActivity mMActivity3 = yxVar.f105314g;
                                                    intent3.putExtra("key_maas_entrance", 5);
                                                    intent3.putExtra("key_ref_feed_id", feed.getFeedObject().getFeedObject().getId());
                                                    intent3.putExtra("KEY_FINDER_NEED_POST_TO_COMMENT", true);
                                                    intent3.putExtra("KEY_FINDER_TARGET_TEMPLATE_ID", video_tmpl_info2.f412819d);
                                                    intent3.putExtra("KEY_FINDER_TARGET_TEMPLATE_TYPE", video_tmpl_info2.f412820e);
                                                    ((dz0.w6) f5Var).ob(mMActivity3, video_tmpl_info2, intent3, i19);
                                                    fk2.k2.K(k2Var2, yxVar.f105314g, 93, video_tmpl_info2, 0L, 0, 24, null);
                                                }
                                                MMActivity activity10 = yxVar.f105314g;
                                                kotlin.jvm.internal.o.g(activity10, "activity");
                                                al2 al2VarJ34 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity10).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
                                                fk2.p5 p5Var = fk2.p5.f230556a;
                                                JSONObject jSONObject2 = new JSONObject();
                                                FinderObjectDesc objectDesc2 = feed.getFeedObject().getFeedObject().getObjectDesc();
                                                Object obj = (objectDesc2 == null || (video_tmpl_info = objectDesc2.getVideo_tmpl_info()) == null) ? null : video_tmpl_info.f412819d;
                                                if (obj == null) {
                                                    obj = 0;
                                                }
                                                jSONObject2.put("templateId", obj);
                                                p5Var.d(al2VarJ34, "shoot_same_video", true, jSONObject2);
                                                break;
                                            case 119:
                                                v4Var.V(yxVar.f105314g, feed);
                                                break;
                                            case 120:
                                                MMActivity activity11 = yxVar.f105314g;
                                                kotlin.jvm.internal.o.g(activity11, "activity");
                                                kotlin.jvm.internal.o.g(feed, "feed");
                                                r90.p4 p4Var = (r90.p4) bv4.n0.c(r90.p4.class);
                                                byte[] byteArray = feed.getFeedObject().getFeedObject().toByteArray();
                                                ((q90.t4) p4Var).getClass();
                                                SnsMethodCalculate.markStartTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                                                if (byteArray != null) {
                                                    z04.a.f440986a.a(activity11, 2, byteArray, 0, 9);
                                                    SnsMethodCalculate.markEndTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                                                    break;
                                                } else {
                                                    SnsMethodCalculate.markEndTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                                                    break;
                                                }
                                            case 121:
                                                v4Var.P(yxVar.f105314g, feed);
                                                break;
                                            default:
                                                int i26 = this.f100823h;
                                                switch (itemId) {
                                                    case 200:
                                                        v4Var.W(feed, yxVar.f105314g, dl2.c0.f214813a.f(feed.getFeedObject().getFromAppId()));
                                                        break;
                                                    case 201:
                                                        v4Var.f0(yxVar.f105314g, feed);
                                                        break;
                                                    case 202:
                                                        y42.t2 t2Var = y42.t2.f429717a;
                                                        MMActivity mMActivity4 = yxVar.f105314g;
                                                        yxVar.getClass();
                                                        t2Var.Q(mMActivity4, feed, i26, false);
                                                        break;
                                                    default:
                                                        switch (itemId) {
                                                            case 207:
                                                                v4Var.d0(yxVar.f105314g, feed, i26);
                                                                break;
                                                            case 208:
                                                                r7Var.J(yxVar.f105314g, feed.getFeedObject());
                                                                break;
                                                            case 209:
                                                                MMActivity context4 = yxVar.f105314g;
                                                                kotlin.jvm.internal.o.g(context4, "context");
                                                                kotlin.jvm.internal.o.g(feed, "feed");
                                                                zd2 object_extend2 = feed.getFeedObject().getFeedObject().getObject_extend();
                                                                if (object_extend2 != null && (mu0Var = (mu0) object_extend2.getCustom(11)) != null && (finderJumpInfo = (FinderJumpInfo) mu0Var.getCustom(0)) != null) {
                                                                    y42.t2.g(y42.t2.f429717a, context4, new y42.l0(finderJumpInfo), 0, null, 12, null);
                                                                    break;
                                                                }
                                                                break;
                                                            case 210:
                                                                v4Var.h0(yxVar.f105314g, feed, s0Var);
                                                                break;
                                                            default:
                                                                ((com.tencent.mm.pluginsdk.forward.m) yxVar.f105326r).Fa((tw4.h4) menuItem, new bw(feed, yxVar, menuItem, i26));
                                                                break;
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }
}
