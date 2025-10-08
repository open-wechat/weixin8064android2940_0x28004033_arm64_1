package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.autogen.events.FinderFeedDislikeEvent;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.ContactUninterestEventListener;
import com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.jp1;
import wq4.jt1;
import wq4.ud2;
import wq4.vt2;
import wq4.ws3;

/* loaded from: classes2.dex */
public class gp implements gj2.a, nn, j8, c65.b {
    public final qo4.w1 A;
    public final t42.j8 B;
    public ContactUninterestEventListener C;
    public h42.d D;
    public final xm2.j7 E;
    public final FinderProfileTimelineContract$ProfileTimelinePresenter$feedExposeInfoChangeListener$1 F;
    public final FinderProfileTimelineContract$ProfileTimelinePresenter$feedProgressListener$1 G;
    public final FinderProfileTimelineContract$ProfileTimelinePresenter$feedDislikeListener$1 H;
    public boolean I;

    /* renamed from: J */
    public final di5.l f100962J;

    /* renamed from: d */
    public final MMActivity f100963d;

    /* renamed from: e */
    public final String f100964e;

    /* renamed from: f */
    public final boolean f100965f;

    /* renamed from: g */
    public final long f100966g;

    /* renamed from: h */
    public final boolean f100967h;

    /* renamed from: i */
    public long f100968i;

    /* renamed from: m */
    public final String f100969m;

    /* renamed from: n */
    public final int f100970n;

    /* renamed from: o */
    public final String f100971o;

    /* renamed from: p */
    public final ws3 f100972p;

    /* renamed from: q */
    public final String f100973q;

    /* renamed from: r */
    public final String f100974r;

    /* renamed from: s */
    public final oh5.g f100975s;

    /* renamed from: t */
    public final CopyOnWriteArraySet f100976t;

    /* renamed from: u */
    public tp f100977u;

    /* renamed from: v */
    public final oh5.g f100978v;

    /* renamed from: w */
    public final com.tencent.mm.plugin.finder.feed.model.m0 f100979w;

    /* renamed from: x */
    public final pp2.i7 f100980x;

    /* renamed from: y */
    public final boolean f100981y;

    /* renamed from: z */
    public final int f100982z;

    /* JADX WARN: Type inference failed for: r2v14, types: [com.tencent.mm.plugin.finder.feed.FinderProfileTimelineContract$ProfileTimelinePresenter$feedExposeInfoChangeListener$1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.tencent.mm.plugin.finder.feed.FinderProfileTimelineContract$ProfileTimelinePresenter$feedProgressListener$1] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.tencent.mm.plugin.finder.feed.FinderProfileTimelineContract$ProfileTimelinePresenter$feedDislikeListener$1] */
    public gp(MMActivity context, String username, boolean z16, long j16, boolean z17, long j17, String nonceId, int i16, String str, ws3 ws3Var, String encryptedObjectId) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(encryptedObjectId, "encryptedObjectId");
        this.f100963d = context;
        this.f100964e = username;
        this.f100965f = z16;
        this.f100966g = j16;
        this.f100967h = z17;
        this.f100968i = j17;
        this.f100969m = nonceId;
        this.f100970n = i16;
        this.f100971o = str;
        this.f100972p = ws3Var;
        this.f100973q = encryptedObjectId;
        this.f100974r = "Finder.ProfileTimelinePresenter";
        this.f100975s = oh5.h.a(yo.f105303d);
        this.f100976t = new CopyOnWriteArraySet();
        this.f100978v = oh5.h.a(new qn(this));
        this.f100979w = ((com.tencent.mm.plugin.finder.viewmodel.component.a8) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.a8.class)).f125721d;
        this.f100980x = ((p62.b4) ((pp2.h7) d05.z.f207384a.a(context).c(pp2.h7.class))).f324651d;
        boolean z18 = username.equals(np2.c.e(context)) && z16;
        this.f100981y = z18;
        this.f100982z = z18 ? 1 : 2;
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        this.A = new com.tencent.mm.pluginsdk.forward.m();
        this.B = new t42.j8();
        this.E = new xm2.j7(0, 1, null);
        this.F = new FinderExposeChangedEventListener() { // from class: com.tencent.mm.plugin.finder.feed.FinderProfileTimelineContract$ProfileTimelinePresenter$feedExposeInfoChangeListener$1

            /* renamed from: d, reason: collision with root package name */
            public final String f100304d;

            {
                this.f100304d = this.f100305e.f100974r;
            }

            @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
            public FinderItem d(long j18) {
                gp gpVar = this.f100305e;
                tp tpVar = gpVar.f100977u;
                if (tpVar == null) {
                    return null;
                }
                androidx.recyclerview.widget.c2 adapter = tpVar.getRecyclerView().getAdapter();
                kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                androidx.recyclerview.widget.h3 h3VarV = c75.n0.V((c75.n0) adapter, j18, false, 2, null);
                if (h3VarV == null) {
                    return null;
                }
                sf2.j5 j5Var = (sf2.j5) gpVar.n().safeGet(h3VarV.getAdapterPosition());
                if (j5Var instanceof BaseFinderFeed) {
                    return ((BaseFinderFeed) j5Var).getFeedObject();
                }
                return null;
            }

            @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
            /* renamed from: e, reason: from getter */
            public String getF100304d() {
                return this.f100304d;
            }

            @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
            public void f(long j18, ud2 ud2Var) {
                tp tpVar = this.f100305e.f100977u;
                if (tpVar != null) {
                    RecyclerView recyclerView = tpVar.getRecyclerView();
                    androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                    kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                    androidx.recyclerview.widget.h3 h3VarV = c75.n0.V((c75.n0) adapter, j18, false, 2, null);
                    if (h3VarV != null) {
                        int adapterPosition = h3VarV.getAdapterPosition();
                        androidx.recyclerview.widget.c2 adapter2 = recyclerView.getAdapter();
                        if (adapter2 != null) {
                            adapter2.notifyItemChanged(adapterPosition, new oh5.l(1, ud2Var));
                        }
                    }
                }
            }
        };
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.G = new IListener<FeedPostProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderProfileTimelineContract$ProfileTimelinePresenter$feedProgressListener$1
            {
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                gp gpVar = this.f100306d;
                String str2 = gpVar.f100974r;
                StringBuilder sb6 = new StringBuilder("feedProgressListener localId:");
                dl.ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
                gpVar.n().updateProgressByLocalId(haVar.f213014a);
                return true;
            }
        };
        this.H = new IListener<FinderFeedDislikeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderProfileTimelineContract$ProfileTimelinePresenter$feedDislikeListener$1
            {
                this.__eventId = -633386071;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                tp tpVar;
                FinderFeedDislikeEvent event = (FinderFeedDislikeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                gp gpVar = this.f100303d;
                ArrayList arrayListE = gpVar.e();
                if (arrayListE == null) {
                    return false;
                }
                Iterator it = arrayListE.iterator();
                int i17 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i17 = -1;
                        break;
                    }
                    sf2.j5 j5Var = (sf2.j5) it.next();
                    if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getId() == event.f51622g.f212922a) {
                        break;
                    }
                    i17++;
                }
                if (i17 < 0) {
                    return false;
                }
                Object obj = arrayListE.get(i17);
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                com.tencent.mm.sdk.platformtools.m2.j(gpVar.f100974r, "[handleNoInterest] removeAt " + i17 + ", " + ((BaseFinderFeed) obj).getFeedObject() + ",dataSize=" + arrayListE.size(), null);
                if (i17 < arrayListE.size() - 1 && (tpVar = gpVar.f100977u) != null) {
                    RecyclerView recyclerView = tpVar.getRecyclerView();
                    tp tpVar2 = gpVar.f100977u;
                    if (tpVar2 != null) {
                        tpVar2.e(recyclerView);
                    }
                }
                return true;
            }
        };
        this.f100962J = new fp(this);
    }

    public static final void f(gp gpVar, BaseFinderFeed baseFinderFeed, tw4.g4 g4Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        String string;
        FinderObject feedObject;
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        MMActivity mMActivity = gpVar.f100963d;
        v4Var.j(mMActivity, g4Var, baseFinderFeed);
        v4Var.r(mMActivity, g4Var, baseFinderFeed);
        v4Var.o(mMActivity, g4Var, baseFinderFeed);
        FinderItem feedObject2 = baseFinderFeed.getFeedObject();
        if (!((feedObject2 == null || (feedObject = feedObject2.getFeedObject()) == null) ? false : j42.i0.q(feedObject)) && baseFinderFeed.h() == 4) {
            tp tpVar = gpVar.f100977u;
            if (tpVar != null) {
                string = FinderSpeedControlUIC.B.b(tpVar.getRecyclerView());
            } else {
                string = mMActivity.getString(R.string.gue);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            g4Var.g(116, string, R.raw.icons_outlined_play_control_2);
        }
        v4Var.x(gpVar.f100963d, baseFinderFeed, g4Var, i1Var, 200);
    }

    public static final void i(gp gpVar, MenuItem menuItem, BaseFinderFeed feed, c75.s0 s0Var, int i16) throws JSONException, Resources.NotFoundException {
        vt2 video_tmpl_info;
        xm2.o9 videoView;
        gpVar.getClass();
        String str = "getMoreMenuItemSelectedListener feed " + feed + " menuItem:" + menuItem.getItemId();
        String str2 = gpVar.f100974r;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        int itemId = menuItem.getItemId();
        fk2.n3 n3Var = fk2.n3.f230498a;
        if (itemId == 99) {
            int iC = gpVar.c(feed);
            if (iC > 0) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("feed_uninterest_clk", s0Var.itemView, null, 24617);
            }
            if (iC >= 0) {
                ArrayList arrayListE = gpVar.e();
                if (arrayListE != null) {
                    arrayListE.size();
                }
                c52.q.e(c52.q.f19659a, gpVar.f100963d, feed.getFeedObject().getId(), feed.getFeedObject().getObjectNonceId(), false, 8, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "[handleNoInterest] pos error " + iC, null);
            }
            n3Var.c(gpVar.f100963d, "button_uninterested", feed.getItemId(), i16);
        }
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        if (itemId == 109) {
            com.tencent.mm.plugin.finder.assist.v4.S(v4Var, gpVar.f100963d, feed, s0Var, i16, 0, 16, null);
            return;
        }
        MMActivity activity = gpVar.f100963d;
        if (itemId == 118) {
            FinderObjectDesc objectDesc = feed.getFeedObject().getFeedObject().getObjectDesc();
            vt2 video_tmpl_info2 = objectDesc != null ? objectDesc.getVideo_tmpl_info() : null;
            if (video_tmpl_info2 == null) {
                tw4.u7.g(activity, activity.getString(R.string.d0c));
            } else {
                Intent intent = new Intent();
                int i17 = video_tmpl_info2.f412820e;
                int i18 = i17 != 1 ? i17 != 3 ? -1 : 16 : 13;
                fk2.k2 k2Var = fk2.k2.f230402a;
                k2Var.V(k2Var.i(activity, 53, false));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("shoot_same_feedid", ((fk2.f3) bv4.n0.c(fk2.f3.class)).sa(feed.getFeedObject().getFeedObject().getId()));
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                k2Var.U(wk5.i0.r(string, ",", ";", false));
                pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
                intent.putExtra("key_maas_entrance", 5);
                intent.putExtra("key_ref_feed_id", feed.getFeedObject().getFeedObject().getId());
                intent.putExtra("KEY_FINDER_NEED_POST_TO_COMMENT", true);
                intent.putExtra("KEY_FINDER_TARGET_TEMPLATE_ID", video_tmpl_info2.f412819d);
                intent.putExtra("KEY_FINDER_TARGET_TEMPLATE_TYPE", video_tmpl_info2.f412820e);
                ((dz0.w6) f5Var).ob(activity, video_tmpl_info2, intent, i18);
                fk2.k2.K(k2Var, gpVar.f100963d, 93, video_tmpl_info2, 0L, 0, 24, null);
            }
            kotlin.jvm.internal.o.g(activity, "activity");
            al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
            fk2.p5 p5Var = fk2.p5.f230556a;
            JSONObject jSONObject2 = new JSONObject();
            FinderObjectDesc objectDesc2 = feed.getFeedObject().getFeedObject().getObjectDesc();
            Object obj = (objectDesc2 == null || (video_tmpl_info = objectDesc2.getVideo_tmpl_info()) == null) ? null : video_tmpl_info.f412819d;
            if (obj == null) {
                obj = 0;
            }
            jSONObject2.put("templateId", obj);
            p5Var.d(al2VarJ3, "shoot_same_video", true, jSONObject2);
            return;
        }
        if (itemId == 120) {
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
        }
        if (itemId == 200) {
            v4Var.W(feed, activity, dl2.c0.f214813a.f(feed.getFeedObject().getFromAppId()));
            return;
        }
        com.tencent.mm.plugin.finder.assist.r7 r7Var = com.tencent.mm.plugin.finder.assist.r7.f97042a;
        if (itemId == 208) {
            r7Var.J(activity, feed.getFeedObject());
            return;
        }
        if (itemId == 213) {
            com.tencent.mm.plugin.finder.assist.k2 k2Var2 = com.tencent.mm.plugin.finder.assist.k2.f96832a;
            k2Var2.a(feed.getFeedObject());
            k2Var2.b(activity);
            return;
        }
        if (itemId == 219) {
            com.tencent.mm.plugin.finder.assist.v4.b0(v4Var, activity, feed, null, 4, null);
            return;
        }
        if (itemId == 403) {
            dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
            jt1 jt1Var = new jt1();
            jt1Var.set(4, Long.valueOf(nt0.kc.a()));
            jt1Var.set(3, 1);
            ((f12.a1) qaVar).sb(activity, jt1Var);
            al2 al2VarJ32 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC, yc2.q1.N2, ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "1")), al2VarJ32.getString(1), Integer.valueOf(al2VarJ32.getInteger(5)).toString(), null, null, false, 112, null);
            return;
        }
        dl2.l lVar = dl2.l.f214847a;
        if (itemId == 106) {
            lVar.b(activity, feed, false, new lo(gpVar));
            return;
        }
        if (itemId == 107) {
            lVar.b(activity, feed, true, new ko(gpVar));
            return;
        }
        cc5.a aVar = cc5.a.f22923a;
        if (itemId == 113) {
            com.tencent.mm.plugin.finder.assist.r7.I(r7Var, activity, feed, null, 0, 12, null);
            n3Var.c(gpVar.f100963d, "textstatus_in_menu", feed.getItemId(), i16);
            if (feed.getFeedObject().isLiveFeed()) {
                jp1 liveInfo = feed.getFeedObject().getLiveInfo();
                aVar.a(String.valueOf(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null), String.valueOf(feed.getFeedObject().getFeedObject().getId()), feed.getFeedObject().getFeedObject().getUsername(), com.tencent.mm.plugin.finder.convert.xe.f99248x0, "3", "0", (128 & 64) != 0 ? null : null, (128 & 128) != 0 ? "" : null);
            }
            dz0.qa qaVar2 = (dz0.qa) bv4.n0.c(dz0.qa.class);
            yc2.q1 q1Var = yc2.q1.f434302n;
            kotlin.jvm.internal.o.g(activity, "activity");
            ((f12.a1) qaVar2).hb(q1Var, feed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
            return;
        }
        if (itemId == 114) {
            FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) s0Var.n(R.id.ghd);
            kotlin.jvm.internal.o.d(finderFullSeekBarLayout);
            xm2.n9.j(finderFullSeekBarLayout, null, false, 3, null);
            com.tencent.mm.plugin.finder.assist.a6.f96519a.d(gpVar.f100963d, feed, 2L, (24 & 8) != 0, (24 & 16) != 0 ? "" : null, (24 & 32) != 0 ? "" : null, (24 & 64) != 0 ? 0 : 0, (24 & 128) != 0 ? null : s0Var, new mo(finderFullSeekBarLayout, gpVar));
            n3Var.c(gpVar.f100963d, "button_set_bell", feed.getItemId(), i16);
            return;
        }
        if (itemId == 312) {
            v4Var.L(activity, s0Var, feed, gpVar.E);
            return;
        }
        if (itemId == 313) {
            v4Var.J(activity, feed, s0Var, menuItem);
            return;
        }
        switch (itemId) {
            case 101:
                boolean zC = md2.j4.f304079a.C(feed);
                c52.b bVar = c52.b.f19625a;
                if (zC) {
                    jp1 liveInfo2 = feed.getFeedObject().getLiveInfo();
                    if (liveInfo2 != null) {
                        long j16 = liveInfo2.getLong(0);
                        kotlin.jvm.internal.o.g(activity, "activity");
                        bVar.g(activity, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), j16, feed.getFeedObject().getUserName(), (112 & 16) != 0 ? null : null, (112 & 32) != 0 ? 62 : 0, (112 & 64) != 0 ? null : null);
                    }
                } else {
                    c52.b.c(bVar, gpVar.f100963d, feed, 0L, 0, 12, null);
                }
                n3Var.c(gpVar.f100963d, "button_complaint", feed.getItemId(), i16);
                break;
            case 102:
                dz0.qa qaVar3 = (dz0.qa) bv4.n0.c(dz0.qa.class);
                yc2.q1 q1Var2 = yc2.q1.f434294i;
                kotlin.jvm.internal.o.g(activity, "activity");
                ((f12.a1) qaVar3).hb(q1Var2, feed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
                com.tencent.mm.plugin.finder.assist.r7.D(r7Var, gpVar.f100963d, feed.getFeedObject(), null, 3, new jo(feed), 4, null);
                n3Var.c(gpVar.f100963d, "button_forward_friend", feed.getItemId(), i16);
                break;
            case 103:
                com.tencent.mm.plugin.finder.assist.r7.G(r7Var, activity, feed, null, 0, 0, 28, null);
                if (feed.getFeedObject().isLiveFeed()) {
                    jp1 liveInfo3 = feed.getFeedObject().getLiveInfo();
                    aVar.a(String.valueOf(liveInfo3 != null ? Long.valueOf(liveInfo3.getLong(0)) : null), String.valueOf(feed.getFeedObject().getFeedObject().getId()), feed.getFeedObject().getFeedObject().getUsername(), com.tencent.mm.plugin.finder.convert.xe.f99248x0, "2", "0", (128 & 64) != 0 ? null : null, (128 & 128) != 0 ? "" : null);
                }
                n3Var.c(gpVar.f100963d, "button_forward_friendcircle", feed.getItemId(), i16);
                dz0.qa qaVar4 = (dz0.qa) bv4.n0.c(dz0.qa.class);
                yc2.q1 q1Var3 = yc2.q1.f434300m;
                kotlin.jvm.internal.o.g(activity, "activity");
                ((f12.a1) qaVar4).hb(q1Var3, feed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
                break;
            case 104:
                sf2.v0.b(sf2.v0.f355628a, feed, activity, null, null, 12, null);
                bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                fk2.f3.og((fk2.f3) mVarC2, gpVar.f100963d, true, feed.getItemId(), false, 8, null);
                break;
            default:
                switch (itemId) {
                    case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE /* 307 */:
                        kotlin.jvm.internal.o.g(activity, "activity");
                        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.n2.class);
                        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                        ((com.tencent.mm.plugin.finder.viewmodel.component.n2) c1VarA).D3(s0Var, false);
                        break;
                    case ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR /* 308 */:
                        v4Var.H(activity, feed);
                        break;
                    case ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL /* 309 */:
                        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
                        we2.u0.f391426a.a(gpVar.f100974r, "", gpVar.f100963d, feed, true, true, (finderVideoLayout == null || (videoView = finderVideoLayout.getVideoView()) == null) ? 0.0f : videoView.getCurrentPlayMs() / videoView.getVideoDurationMs());
                        break;
                }
        }
    }

    public static final void k(gp gpVar, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        boolean zIsFinishing = gpVar.f100963d.isFinishing();
        String str = gpVar.f100974r;
        if (zIsFinishing || !i1Var.i()) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "context is finishing or not showing :" + i1Var.i(), null);
        } else {
            try {
                i1Var.j();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m(str, "", e16);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: F1 */
    public xm2.j7 getP() {
        return this.E;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.s4 F2(com.tencent.mm.ui.widget.dialog.i1 bottomSheet, BaseFinderFeed feed, int i16, c75.s0 holder) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new zn(this, feed, bottomSheet, holder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 N3(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new xn(feed, this, sheet);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void S0(BaseFinderFeed feed, boolean z16, int i16, al2 al2Var) throws JSONException {
        int i17;
        kotlin.jvm.internal.o.g(feed, "feed");
        if (al2Var == null) {
            MMActivity activity = this.f100963d;
            kotlin.jvm.internal.o.g(activity, "activity");
            al2Var = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
        }
        sf2.x1.f355650a.a(this.f100963d, al2Var, feed, z16 ? 1 : 2, (16 & 16) != 0 ? false : false, (16 & 32) != 0 ? 0 : i16);
        b32.g gVar = b32.h.f11556a;
        b32.s1 contact = feed.getContact();
        String strO0 = contact != null ? contact.O0() : "";
        if (z16) {
            ht4.e0 e0Var = b32.s1.E2;
            i17 = b32.s1.G2;
        } else {
            ht4.e0 e0Var2 = b32.s1.E2;
            i17 = 0;
        }
        gVar.i(strO0, i17);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 Y(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return yn.f105302d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: Z1 */
    public androidx.recyclerview.widget.v2 getD() {
        return (androidx.recyclerview.widget.v2) ((oh5.n) this.f100975s).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public boolean b0() {
        return this.f100981y;
    }

    @Override // com.tencent.mm.plugin.finder.feed.nn
    public int c(BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        return n().getDataListJustForAdapter().indexOf(feed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public com.tencent.mm.plugin.finder.view.s4 c2() {
        MMActivity activity = this.f100963d;
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((com.tencent.mm.plugin.finder.viewmodel.component.y7) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.y7.class)).C3();
    }

    @Override // com.tencent.mm.plugin.finder.feed.nn
    public ArrayList e() {
        return n().getDataListJustForAdapter();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void f5(BaseFinderFeed feed, boolean z16, boolean z17, int i16, boolean z18) {
        kotlin.jvm.internal.o.g(feed, "feed");
        MMActivity activity = this.f100963d;
        kotlin.jvm.internal.o.g(activity, "activity");
        sf2.c2.f355287a.b(((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), i16, feed.getFeedObject(), z16, z17, 2, feed.getShowLikeTips(), z18, j42.r.f(feed.getContact()));
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void g3(FinderItem feed, boolean z16, c75.s0 s0Var, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        sf2.v0.d(sf2.v0.f355628a, this.f100963d, feed, z16, 2, i16, null, 32, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: getActivity */
    public MMActivity getF115726d() {
        return this.f100963d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.t4 j4(BaseFinderFeed feed, int i16, c75.s0 holder, di5.a aVar) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new eo(aVar, this, holder, feed, i16);
    }

    @Override // c65.b
    public void keep(c65.a p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f100976t.add(p06);
    }

    public final FinderProfileFeedLoader n() {
        return (FinderProfileFeedLoader) this.f100978v.getValue();
    }

    public FinderProfileFeedLoader o() {
        MMActivity activity = this.f100963d;
        boolean z16 = true;
        if (!j45.t.b(activity)) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.K7).getValue()).p()).intValue() != 1) {
                z16 = false;
            }
        }
        com.tencent.mm.plugin.finder.feed.model.internal.m0 m0Var = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102164r;
        String str = this.f100964e;
        kotlin.jvm.internal.o.g(activity, "activity");
        FinderProfileFeedLoader finderProfileFeedLoader = new FinderProfileFeedLoader(m0Var, str, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), false, z16, 0, null, this.f100967h, this.f100968i, this.f100969m, this.f100970n, this.f100971o, this.f100972p, 72, null);
        finderProfileFeedLoader.setCurTopicId(this.f100966g);
        Intent intent = activity.getIntent();
        kotlin.jvm.internal.o.f(intent, "getIntent(...)");
        finderProfileFeedLoader.initFromCache(intent);
        finderProfileFeedLoader.setScrollCallback(new io(this));
        return finderProfileFeedLoader;
    }

    @Override // gj2.a
    public void onDetach() {
        h42.c cVarO0;
        h42.c cVarO02;
        h42.c cVarO03;
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f100979w;
        m0Var.onDetach();
        com.tencent.mm.plugin.finder.viewmodel.component.fz fzVar = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1;
        MMActivity mMActivity = this.f100963d;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF = fzVar.f(mMActivity);
        if (jzVarF != null && (cVarO03 = pp2.k9.O0(jzVarF, 0, 1, null)) != null) {
            cVarO03.d(m0Var);
        }
        pp2.i7 i7Var = this.f100980x;
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).onDetach();
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF2 = fzVar.f(mMActivity);
        if (jzVarF2 != null && (cVarO02 = pp2.k9.O0(jzVarF2, 0, 1, null)) != null) {
            com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) i7Var;
            e4Var.getClass();
            cVarO02.d(e4Var);
        }
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF3 = fzVar.f(mMActivity);
        if (jzVarF3 != null && (cVarO0 = pp2.k9.O0(jzVarF3, 0, 1, null)) != null) {
            h42.d dVar = this.D;
            if (dVar == null) {
                kotlin.jvm.internal.o.o("observerForExposeReport");
                throw null;
            }
            cVarO0.d(dVar);
        }
        cl2.o.f24718a.c();
        CopyOnWriteArraySet copyOnWriteArraySet = this.f100976t;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c65.a) it.next()).dead();
        }
        copyOnWriteArraySet.clear();
        this.f100977u = null;
        dead();
        dead();
        dead();
        ContactUninterestEventListener contactUninterestEventListener = this.C;
        if (contactUninterestEventListener != null) {
            contactUninterestEventListener.dead();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.t4 q0(BaseFinderFeed feed, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return go.f100961d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.r4 q6(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new fo(this, feed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 t1(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new wn(feed, this, sheet);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void w0(BaseFinderFeed feed) {
        androidx.recyclerview.widget.c2 adapter;
        kotlin.jvm.internal.o.g(feed, "feed");
        Collection listOfType = n().getListOfType(BaseFinderFeed.class);
        LinkedList<oh5.l> linkedList = new LinkedList();
        synchronized (listOfType) {
            int i16 = 0;
            for (Object obj : listOfType) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj;
                if ((baseFinderFeed instanceof BaseFinderFeed) && baseFinderFeed.getFeedObject().getId() == feed.getFeedObject().getId()) {
                    linkedList.add(0, new oh5.l(Integer.valueOf(i16), baseFinderFeed));
                }
                i16 = i17;
            }
        }
        for (oh5.l lVar : linkedList) {
            n().getDataListJustForAdapter().remove(lVar.f319908e);
            tp tpVar = this.f100977u;
            if (tpVar != null && (adapter = tpVar.getRecyclerView().getAdapter()) != null) {
                adapter.notifyItemRangeRemoved(((Number) lVar.f319907d).intValue(), 1);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 y4(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new vn(this, feed, i16, sheet);
    }
}
