package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ak2;
import wq4.al2;
import wq4.jp1;
import wq4.ss0;
import wq4.vt2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class zk implements j8 {
    public final oh5.g A;
    public ef2.k B;
    public final boolean C;
    public final Runnable D;

    /* renamed from: d */
    public final MMActivity f105435d;

    /* renamed from: e */
    public bf2.a f105436e;

    /* renamed from: f */
    public final xm2.j7 f105437f;

    /* renamed from: g */
    public final int f105438g;

    /* renamed from: h */
    public final qo4.w1 f105439h;

    /* renamed from: i */
    public final oh5.g f105440i;

    /* renamed from: m */
    public final oh5.g f105441m;

    /* renamed from: n */
    public final oh5.g f105442n;

    /* renamed from: o */
    public final oh5.g f105443o;

    /* renamed from: p */
    public final oh5.g f105444p;

    /* renamed from: q */
    public final oh5.g f105445q;

    /* renamed from: r */
    public FinderFeedShareRelativeListLoader f105446r;

    /* renamed from: s */
    public final com.tencent.mm.plugin.finder.feed.model.fa f105447s;

    /* renamed from: t */
    public dj f105448t;

    /* renamed from: u */
    public int f105449u;

    /* renamed from: v */
    public long f105450v;

    /* renamed from: w */
    public String f105451w;

    /* renamed from: x */
    public String f105452x;

    /* renamed from: y */
    public sf2.r1 f105453y;

    /* renamed from: z */
    public long f105454z;

    public zk(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f105435d = context;
        boolean z16 = false;
        this.f105437f = new xm2.j7(0, 1, null);
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        this.f105438g = jzVar != null ? jzVar.f126830m : 0;
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        this.f105439h = new com.tencent.mm.pluginsdk.forward.m();
        this.f105440i = oh5.h.a(dk.f100720d);
        this.f105441m = oh5.h.a(new gj(this));
        this.f105442n = oh5.h.a(new ij(this));
        this.f105443o = oh5.h.a(new xk(this));
        this.f105444p = oh5.h.a(new hj(this));
        this.f105445q = oh5.h.a(zj.f105434d);
        this.f105447s = new com.tencent.mm.plugin.finder.feed.model.fa();
        this.f105449u = -1;
        this.f105451w = "";
        this.f105452x = "";
        this.A = oh5.h.a(new qj(this));
        Intent intent = context.getIntent();
        if (intent != null && intent.getIntExtra("key_comment_scene", 0) == 285) {
            z16 = true;
        }
        this.C = z16;
        this.D = new yk(this);
    }

    public static final void a(zk zkVar, boolean z16) {
        zkVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "showRetryTips ifShow:" + z16, null);
        View viewFindViewById = zkVar.f105435d.findViewById(R.id.m2d);
        if (viewFindViewById != null) {
            if (!z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setOnClickListener(new uk(zkVar, viewFindViewById));
        }
    }

    public static void b(zk zkVar, sf2.r1 r1Var, Object obj, int i16, int i17, Object obj2) throws JSONException, Resources.NotFoundException {
        ss0 ss0Var;
        h42.p pVarS3;
        Object obj3 = (i17 & 2) != 0 ? null : obj;
        int i18 = (i17 & 4) != 0 ? -1 : i16;
        zkVar.g().f100716i = false;
        ((com.tencent.mm.plugin.finder.convert.lm) ((oh5.n) zkVar.f105442n).getValue()).h(zkVar.f(), r1Var, 0, 0, false, obj3 != null ? ph5.c0.k(obj3) : null);
        if (obj3 == null) {
            MMActivity context = zkVar.f105435d;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
            if (jzVar != null && (pVarS3 = jzVar.S3()) != null) {
                h42.r rVar = new h42.r(2);
                rVar.f258962e = r1Var;
                pVarS3.f258957d = r1Var;
                rVar.f258964g = pVarS3.f258955b;
                rVar.f258963f = r1Var.getItemId();
                pVarS3.f258955b = r1Var.getItemId();
                pVarS3.a(rVar);
            }
            ((com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) zkVar.f105441m).getValue()).x0(r1Var.getFeedObject().getId(), r1Var.getFeedObject().getObjectNonceId(), zkVar.f105438g, r1Var.getFeedObject().getFeedObject().getSecondaryShowFlag() != 1, r1Var.getFeedObject().getUserName(), (32 & 32) != 0 ? -1 : 0, (32 & 64) != 0 ? com.tencent.mm.plugin.finder.feed.model.z.f102620d : com.tencent.mm.plugin.finder.feed.model.z.f102621e);
            MMActivity activity = zkVar.f105435d;
            kotlin.jvm.internal.o.g(activity, "activity");
            com.tencent.mm.plugin.finder.viewmodel.component.cm cmVar = (com.tencent.mm.plugin.finder.viewmodel.component.cm) zVar.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.cm.class);
            cmVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalCollectionUIC", "attach " + cmVar.F3(r1Var) + ' ' + j42.w.h(r1Var, false, 1, null), null);
            if (((Number) ((o32.g) ((oh5.n) a20.f119026fb).getValue()).p()).intValue() == 1) {
                cmVar.f125991d = r1Var;
                if (cmVar.F3(r1Var)) {
                    cmVar.f125992e = zkVar;
                    com.tencent.mm.plugin.finder.playlist.f2 f2Var = cmVar.f125993f;
                    long id6 = cmVar.E3().getFeedObject().getId();
                    zd2 object_extend = cmVar.E3().getFeedObject().getFeedObject().getObject_extend();
                    oh5.l lVarA = f2Var.a(id6, object_extend != null ? (ss0) object_extend.getCustom(0) : null, cmVar.f125998n);
                    com.tencent.mm.plugin.finder.playlist.b bVar = (com.tencent.mm.plugin.finder.playlist.b) lVarA.f319907d;
                    ((Boolean) lVarA.f319908e).booleanValue();
                    com.tencent.mm.protobuf.g gVar = bVar.f115355a;
                    boolean z16 = bVar.f115356b;
                    boolean z17 = bVar.f115357c;
                    cmVar.f125995h = gVar;
                    cmVar.J3(z16);
                    cmVar.I3(z17);
                    cmVar.f125999o = cmVar.f125999o;
                    cmVar.f126003s = false;
                    cmVar.f126004t = false;
                    cmVar.f126005u = false;
                    sf2.q6 q6Var = new sf2.q6(null, 0, 0L, 0L, 0, null, 63, null);
                    q6Var.f355544b = 16;
                    q6Var.f355545c = cmVar.E3().getFeedObject().getId();
                    zd2 object_extend2 = cmVar.E3().getFeedObject().getFeedObject().getObject_extend();
                    if (object_extend2 != null && (ss0Var = (ss0) object_extend2.getCustom(0)) != null) {
                        q6Var.f355546d = ss0Var.getLong(0);
                    }
                    kotlinx.coroutines.l.d(cmVar.f125994g, null, null, new com.tencent.mm.plugin.finder.viewmodel.component.wl(cmVar, q6Var, null), 3, null);
                } else {
                    dj djVarG = zkVar.g();
                    ti2.a aVar = djVarG.f100719l;
                    if (aVar != null) {
                        WxRecyclerAdapter wxRecyclerAdapter = djVarG.f100712e;
                        if (wxRecyclerAdapter == null) {
                            kotlin.jvm.internal.o.o("adapter");
                            throw null;
                        }
                        wxRecyclerAdapter.e0(aVar.getItemId(), false);
                        djVarG.f100719l = null;
                    }
                }
            }
            AppBarLayout appBarLayout = (AppBarLayout) zkVar.g().f100708a.findViewById(R.id.ipw);
            if (appBarLayout != null) {
                appBarLayout.d(true, false, true);
            }
            if (!((Boolean) ((oh5.n) zkVar.f105445q).getValue()).booleanValue() && !zkVar.C) {
                int i19 = zkVar.f105449u;
                zkVar.f105449u = i18;
                if (i19 >= 0) {
                    zkVar.g().f(i19);
                }
                zkVar.g().f(zkVar.f105449u);
                if (zkVar.f105435d.getResources().getConfiguration().orientation == 1) {
                    MMActivity activity2 = zkVar.f105435d;
                    kotlin.jvm.internal.o.g(activity2, "activity");
                    if (!((com.tencent.mm.plugin.finder.viewmodel.component.yq) zVar.a(activity2).a(com.tencent.mm.plugin.finder.viewmodel.component.yq.class)).B3() || zkVar.f105449u < 0) {
                        return;
                    }
                    ah0.v.T(100L, new ej(zkVar));
                    return;
                }
                return;
            }
            if (i18 < 0) {
                return;
            }
            zkVar.g();
            zkVar.e().f101566d = r1Var.getFeedObject().getId();
            zkVar.e().d(r1Var.getFeedObject().getObjectNonceId());
            RecyclerView.LayoutManager layoutManager = zkVar.g().f100711d.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            int iY = linearLayoutManager != null ? linearLayoutManager.y() : -1;
            DataBuffer<T> dataListJustForAdapter = zkVar.e().getDataListJustForAdapter();
            if (iY < 0 || dataListJustForAdapter.size() <= iY + 2) {
                zkVar.e().getDataListJustForAdapter().clear();
                zkVar.g().g(true);
            } else {
                dataListJustForAdapter.subList(0, dataListJustForAdapter.size() - 2).clear();
            }
            WxRecyclerAdapter wxRecyclerAdapter2 = zkVar.g().f100712e;
            if (wxRecyclerAdapter2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter2.e0(r1.f100713f.hashCode(), false);
            androidx.recyclerview.widget.c2 adapter = zkVar.g().f100711d.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            zkVar.e().requestRefresh();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: F1 */
    public xm2.j7 getF115736q() {
        return this.f105437f;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.s4 F2(com.tencent.mm.ui.widget.dialog.i1 bottomSheet, BaseFinderFeed feed, int i16, c75.s0 holder) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new vj(this, feed, bottomSheet, holder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 N3(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new tj(this, feed, sheet, holder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void S0(BaseFinderFeed feed, boolean z16, int i16, al2 al2Var) throws JSONException {
        int i17;
        kotlin.jvm.internal.o.g(feed, "feed");
        if (al2Var == null) {
            MMActivity activity = this.f105435d;
            kotlin.jvm.internal.o.g(activity, "activity");
            al2Var = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
        }
        al2 al2Var2 = al2Var;
        sf2.x1 x1Var = sf2.x1.f355650a;
        MMActivity mMActivity = this.f105435d;
        int i18 = g32.g0.f235462v;
        x1Var.a(mMActivity, al2Var2, feed, z16 ? 1 : 2, (16 & 16) != 0 ? false : false, (16 & 32) != 0 ? 0 : i16);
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
        return new uj(this, feed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: Z1 */
    public androidx.recyclerview.widget.v2 getD() {
        return (androidx.recyclerview.widget.v2) ((oh5.n) this.f105440i).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public boolean b0() {
        return false;
    }

    public void c(BaseFinderFeed feed, MenuItem menuItem, int i16, int i17, c75.s0 holder) throws JSONException, Resources.NotFoundException {
        String stringExtra;
        vt2 video_tmpl_info;
        xm2.o9 videoView;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "getMoreMenuItemSelectedListener feed " + feed + ' ' + i16 + " menuItem:" + menuItem.getItemId(), null);
        int itemId = menuItem.getItemId();
        fk2.n3 n3Var = fk2.n3.f230498a;
        MMActivity activity = this.f105435d;
        if (itemId == 99) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("feed_uninterest_clk", holder.itemView, null, 24617);
            n3Var.c(this.f105435d, "button_uninterested", feed.getItemId(), i17);
            ak2 ak2Var = (ak2) k12.b.f285577e.u1().d().getCustom(26);
            String string = ak2Var != null && ak2Var.getInteger(0) == 1 ? activity.getResources().getString(R.string.f1q) : activity.getResources().getString(R.string.f1p);
            kotlin.jvm.internal.o.d(string);
            tw4.u7.i(activity, string, R.raw.icons_filled_done);
        }
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        if (itemId == 109) {
            com.tencent.mm.plugin.finder.assist.v4.S(v4Var, this.f105435d, feed, holder, i17, 0, 16, null);
            return;
        }
        if (itemId == 200) {
            v4Var.W(feed, activity, dl2.c0.f214813a.f(feed.getFeedObject().getFromAppId()));
            return;
        }
        if (itemId == 202) {
            y42.t2.f429717a.Q(activity, feed, i17, false);
            return;
        }
        if (itemId == 210) {
            v4Var.h0(activity, feed, holder);
            return;
        }
        if (itemId == 213) {
            com.tencent.mm.plugin.finder.assist.k2 k2Var = com.tencent.mm.plugin.finder.assist.k2.f96832a;
            k2Var.a(feed.getFeedObject());
            k2Var.b(activity);
            return;
        }
        if (itemId == 219) {
            com.tencent.mm.plugin.finder.assist.v4.b0(v4Var, this.f105435d, feed, null, 4, null);
            return;
        }
        dl2.l lVar = dl2.l.f214847a;
        if (itemId == 106) {
            lVar.b(activity, feed, false, new oj(this));
            return;
        }
        if (itemId == 107) {
            lVar.b(activity, feed, true, new nj(this));
            return;
        }
        if (itemId == 301 || itemId == 302) {
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(FinderBulletUIC.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            FinderBulletUIC.D3((FinderBulletUIC) c1VarA, holder, false, true, false, 8, null);
            return;
        }
        if (itemId == 312) {
            v4Var.L(activity, holder, feed, this.f105437f);
            return;
        }
        if (itemId == 313) {
            v4Var.J(activity, feed, holder, menuItem);
            return;
        }
        cc5.a aVar = cc5.a.f22923a;
        com.tencent.mm.plugin.finder.assist.r7 r7Var = com.tencent.mm.plugin.finder.assist.r7.f97042a;
        switch (itemId) {
            case 101:
                boolean zC = md2.j4.f304079a.C(feed);
                c52.b bVar = c52.b.f19625a;
                if (zC) {
                    jp1 liveInfo = feed.getFeedObject().getLiveInfo();
                    if (liveInfo != null) {
                        long j16 = liveInfo.getLong(0);
                        kotlin.jvm.internal.o.g(activity, "activity");
                        bVar.g(activity, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), j16, feed.getFeedObject().getUserName(), (112 & 16) != 0 ? null : null, (112 & 32) != 0 ? 62 : 0, (112 & 64) != 0 ? null : null);
                    }
                } else {
                    c52.b.b(bVar, this.f105435d, feed.getFeedObject().field_id, 0L, 0, 12, null);
                }
                n3Var.c(this.f105435d, "button_complaint", feed.getItemId(), i17);
                break;
            case 102:
                r7Var.C(this.f105435d, feed.getFeedObject(), new Bundle(), 3, new mj(feed));
                n3Var.c(this.f105435d, "button_forward_friend", feed.getItemId(), i17);
                break;
            case 103:
                com.tencent.mm.plugin.finder.assist.r7.G(r7Var, this.f105435d, feed, null, 0, 0, 28, null);
                if (feed.getFeedObject().isLiveFeed()) {
                    jp1 liveInfo2 = feed.getFeedObject().getLiveInfo();
                    String strValueOf = String.valueOf(liveInfo2 != null ? Long.valueOf(liveInfo2.getLong(0)) : null);
                    String strValueOf2 = String.valueOf(feed.getFeedObject().getFeedObject().getId());
                    String username = feed.getFeedObject().getFeedObject().getUsername();
                    String str = com.tencent.mm.plugin.finder.convert.xe.f99248x0;
                    aVar.a(strValueOf, strValueOf2, username, com.tencent.mm.plugin.finder.convert.xe.f99248x0, "2", "0", (128 & 64) != 0 ? null : null, (128 & 128) != 0 ? "" : null);
                }
                n3Var.c(this.f105435d, "button_forward_friendcircle", feed.getItemId(), i17);
                break;
            case 104:
                sf2.v0.b(sf2.v0.f355628a, feed, this.f105435d, null, null, 12, null);
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                fk2.f3.og((fk2.f3) mVarC, this.f105435d, true, feed.getItemId(), false, 8, null);
                break;
            default:
                switch (itemId) {
                    case 112:
                        Intent intent = new Intent();
                        intent.putExtra("KEY_FROM_SCENE", 1);
                        intent.putExtra("KEY_USERNAME", np2.c.e(activity));
                        intent.putExtra("KEY_FINDER_SELF_FLAG", true);
                        intent.putExtra("KEY_IS_FULLSCREEN", true);
                        intent.putExtra("KEY_ENABLE_SWITCH_PREVIEW_MODE", false);
                        j42.z.b(intent, 0, ph5.b0.c(feed), null, null);
                        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Hg(activity, intent);
                        break;
                    case 113:
                        com.tencent.mm.plugin.finder.assist.r7.I(r7Var, this.f105435d, feed, null, 0, 12, null);
                        n3Var.c(this.f105435d, "textstatus_in_menu", feed.getItemId(), i17);
                        if (feed.getFeedObject().isLiveFeed()) {
                            jp1 liveInfo3 = feed.getFeedObject().getLiveInfo();
                            String strValueOf3 = String.valueOf(liveInfo3 != null ? Long.valueOf(liveInfo3.getLong(0)) : null);
                            String strValueOf4 = String.valueOf(feed.getFeedObject().getFeedObject().getId());
                            String username2 = feed.getFeedObject().getFeedObject().getUsername();
                            String str2 = com.tencent.mm.plugin.finder.convert.xe.f99248x0;
                            aVar.a(strValueOf3, strValueOf4, username2, com.tencent.mm.plugin.finder.convert.xe.f99248x0, "3", "0", (128 & 64) != 0 ? null : null, (128 & 128) != 0 ? "" : null);
                            break;
                        }
                        break;
                    case 114:
                        View viewN = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
                        if (viewN == null) {
                            viewN = holder.n(R.id.frt);
                        }
                        if (viewN != null) {
                            xm2.n9.j((xm2.n9) viewN, null, false, 3, null);
                        }
                        Intent intent2 = activity.getIntent();
                        if (intent2 == null || (stringExtra = intent2.getStringExtra("KEY_RINGTONE_REPORT_JSON")) == null) {
                            stringExtra = "";
                        }
                        kotlin.jvm.internal.o.g(activity, "activity");
                        com.tencent.mm.plugin.finder.assist.a6.f96519a.d(this.f105435d, feed, 2L, (24 & 8) != 0, (24 & 16) != 0 ? "" : null, (24 & 32) != 0 ? "" : stringExtra, (24 & 64) != 0 ? 0 : ((com.tencent.mm.plugin.finder.viewmodel.component.ue) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.ue.class)).f127387g, (24 & 128) != 0 ? null : holder, new jj(viewN));
                        n3Var.c(this.f105435d, "button_set_bell", feed.getItemId(), i17);
                        break;
                    default:
                        switch (itemId) {
                            case 116:
                                ArrayList arrayList = new ArrayList();
                                View viewN2 = holder.n(R.id.ee3);
                                if (viewN2 != null) {
                                    arrayList.add(viewN2);
                                }
                                FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
                                xm2.o9 videoView2 = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
                                FinderThumbPlayerProxy finderThumbPlayerProxy = videoView2 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView2 : null;
                                if (finderThumbPlayerProxy != null) {
                                    kotlin.jvm.internal.o.g(activity, "activity");
                                    androidx.lifecycle.c1 c1VarA2 = d05.z.f207384a.a(activity).a(FinderSpeedControlUIC.class);
                                    kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
                                    FinderSpeedControlUIC.P3((FinderSpeedControlUIC) c1VarA2, holder, arrayList, finderThumbPlayerProxy, 0, false, null, 56, null);
                                }
                                n3Var.c(this.f105435d, "button_speedplay", feed.getItemId(), i17);
                                break;
                            case 117:
                                com.tencent.mm.ui.vd.f(activity.getTaskId(), null);
                                break;
                            case 118:
                                FinderObjectDesc objectDesc = feed.getFeedObject().getFeedObject().getObjectDesc();
                                vt2 video_tmpl_info2 = objectDesc != null ? objectDesc.getVideo_tmpl_info() : null;
                                if (video_tmpl_info2 == null) {
                                    tw4.u7.g(activity, activity.getString(R.string.d0c));
                                } else {
                                    Intent intent3 = new Intent();
                                    int i18 = video_tmpl_info2.f412820e;
                                    int i19 = i18 != 1 ? i18 != 3 ? -1 : 16 : 13;
                                    fk2.k2 k2Var2 = fk2.k2.f230402a;
                                    k2Var2.V(k2Var2.i(activity, 53, false));
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("shoot_same_feedid", ((fk2.f3) bv4.n0.c(fk2.f3.class)).sa(feed.getFeedObject().getFeedObject().getId()));
                                    String string2 = jSONObject.toString();
                                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                                    k2Var2.U(wk5.i0.r(string2, ",", ";", false));
                                    pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
                                    intent3.putExtra("key_maas_entrance", 5);
                                    intent3.putExtra("key_ref_feed_id", feed.getFeedObject().getFeedObject().getId());
                                    intent3.putExtra("KEY_FINDER_NEED_POST_TO_COMMENT", true);
                                    intent3.putExtra("KEY_FINDER_TARGET_TEMPLATE_ID", video_tmpl_info2.f412819d);
                                    intent3.putExtra("KEY_FINDER_TARGET_TEMPLATE_TYPE", video_tmpl_info2.f412820e);
                                    ((dz0.w6) f5Var).ob(activity, video_tmpl_info2, intent3, i19);
                                    fk2.k2.K(k2Var2, this.f105435d, 93, video_tmpl_info2, 0L, 0, 24, null);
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
                                break;
                            case 119:
                                v4Var.V(activity, feed);
                                break;
                            case 120:
                                kotlin.jvm.internal.o.g(activity, "activity");
                                r90.p4 p4Var = (r90.p4) bv4.n0.c(r90.p4.class);
                                byte[] byteArray = feed.getFeedObject().getFeedObject().toByteArray();
                                ((q90.t4) p4Var).getClass();
                                SnsMethodCalculate.markStartTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                                if (byteArray != null) {
                                    z04.a.f440986a.a(activity, 2, byteArray, 0, 9);
                                    SnsMethodCalculate.markEndTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                                    break;
                                } else {
                                    SnsMethodCalculate.markEndTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                                    break;
                                }
                            case 121:
                                v4Var.P(activity, feed);
                                break;
                            default:
                                switch (itemId) {
                                    case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE /* 307 */:
                                        kotlin.jvm.internal.o.g(activity, "activity");
                                        androidx.lifecycle.c1 c1VarA3 = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.n2.class);
                                        kotlin.jvm.internal.o.f(c1VarA3, "get(...)");
                                        ((com.tencent.mm.plugin.finder.viewmodel.component.n2) c1VarA3).D3(holder, false);
                                        n3Var.c(this.f105435d, "button_minimize", feed.getItemId(), i17);
                                        break;
                                    case ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR /* 308 */:
                                        v4Var.H(activity, feed);
                                        break;
                                    case ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL /* 309 */:
                                        FinderVideoLayout finderVideoLayout2 = (FinderVideoLayout) holder.n(R.id.e_k);
                                        float currentPlayMs = (finderVideoLayout2 == null || (videoView = finderVideoLayout2.getVideoView()) == null) ? 0.0f : videoView.getCurrentPlayMs() / videoView.getVideoDurationMs();
                                        we2.u0 u0Var = we2.u0.f391426a;
                                        MMActivity mMActivity = this.f105435d;
                                        u0Var.a("FinderLongVideoShareContract", "", mMActivity, feed, true, mMActivity.getIntent().getIntExtra("key_comment_scene", 0) != 285, currentPlayMs);
                                        break;
                                    default:
                                        ((com.tencent.mm.pluginsdk.forward.m) this.f105439h).Fa((tw4.h4) menuItem, new lj(feed, this, menuItem, i17));
                                        break;
                                }
                        }
                }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public com.tencent.mm.plugin.finder.view.s4 c2() {
        MMActivity activity = this.f105435d;
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.view.s4 s4VarC3 = ((com.tencent.mm.plugin.finder.viewmodel.component.y7) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.y7.class)).C3();
        return s4VarC3 == null ? new com.tencent.mm.plugin.finder.view.s4() : s4VarC3;
    }

    public final View d() {
        return (View) ((oh5.n) this.f105444p).getValue();
    }

    public final FinderFeedShareRelativeListLoader e() {
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f105446r;
        if (finderFeedShareRelativeListLoader != null) {
            return finderFeedShareRelativeListLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    public final c75.s0 f() {
        return (c75.s0) ((oh5.n) this.f105443o).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void f5(BaseFinderFeed feed, boolean z16, boolean z17, int i16, boolean z18) {
        kotlin.jvm.internal.o.g(feed, "feed");
        MMActivity activity = this.f105435d;
        kotlin.jvm.internal.o.g(activity, "activity");
        sf2.c2.f355287a.b(((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), i16, feed.getFeedObject(), z16, z17, 2, feed.getShowLikeTips(), z18, j42.r.f(feed.getContact()));
    }

    public final dj g() {
        dj djVar = this.f105448t;
        if (djVar != null) {
            return djVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void g3(FinderItem feed, boolean z16, c75.s0 s0Var, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        sf2.v0.d(sf2.v0.f355628a, this.f105435d, feed, z16, 2, i16, null, 32, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: getActivity */
    public MMActivity getF115726d() {
        return this.f105435d;
    }

    public final void h(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "onScreenSizeChange: source = ".concat(source), null);
        Object obj = f().f20435i;
        sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
        if (r1Var != null) {
            b(this, r1Var, new oh5.l(30, 1), 0, 4, null);
        }
        if (kotlin.jvm.internal.o.b(source, "resetToPortrait")) {
            FinderVideoLayout finderVideoLayout = (FinderVideoLayout) f().n(R.id.e_k);
            Object videoView = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
            View view = videoView instanceof View ? (View) videoView : null;
            if (view != null) {
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                view.requestLayout();
            }
        }
    }

    public final void i() {
        rk rkVar = new rk(this);
        sk skVar = new sk(this);
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).da() && ((Number) a20.f118939a.y().p()).intValue() == 1) {
            ah0.v.V(new ak(skVar, this));
            return;
        }
        long j16 = this.f105450v;
        String str = this.f105452x;
        int i16 = this.f105438g;
        String str2 = this.f105451w;
        MMActivity context = this.f105435d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        g32.w3 w3Var = new g32.w3(j16, str, i16, 2, "", true, null, null, 0L, null, false, false, str2, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67096512, null);
        w3Var.R = context.getIntent().getStringExtra("key_firstFeedSessionBuffer");
        ma5.g gVarJ = w3Var.j();
        gVarJ.m(context);
        gVarJ.s(new ck(this, skVar, rkVar));
    }

    public final void j(boolean z16) {
        View viewFindViewById = this.f105435d.findViewById(R.id.mst);
        if (viewFindViewById == null) {
            return;
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.t4 j4(BaseFinderFeed feed, int i16, c75.s0 holder, di5.a aVar) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new wj(aVar, this, feed, i16, holder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.t4 q0(BaseFinderFeed feed, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new yj(this, feed, holder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.r4 q6(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new xj(this, feed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 t1(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new sj(this, feed, sheet);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void w0(BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 y4(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new rj(this, feed, sheet, i16);
    }
}
