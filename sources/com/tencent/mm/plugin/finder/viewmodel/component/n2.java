package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import wq4.al2;
import wq4.dg4;
import wq4.ed2;
import wq4.eg4;
import wq4.f94;
import wq4.xf4;

/* loaded from: classes2.dex */
public final class n2 extends UIComponent {

    /* renamed from: d */
    public com.tencent.mm.plugin.finder.megavideo.multitask.h f127148d;

    /* renamed from: e */
    public final f94 f127149e;

    /* renamed from: f */
    public final oh5.g f127150f;

    /* renamed from: g */
    public final oh5.g f127151g;

    /* renamed from: h */
    public final ConcurrentHashMap f127152h;

    /* renamed from: i */
    public boolean f127153i;

    /* renamed from: m */
    public boolean f127154m;

    /* renamed from: n */
    public final oh5.g f127155n;

    /* renamed from: o */
    public final i2 f127156o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127149e = new f94();
        this.f127150f = oh5.h.a(z1.f128443d);
        this.f127151g = oh5.h.a(d2.f126056d);
        this.f127152h = new ConcurrentHashMap();
        this.f127155n = oh5.h.a(f2.f126283d);
        this.f127156o = new i2(this);
    }

    public static final void B3(n2 n2Var, sf2.r1 r1Var, int i16) throws Resources.NotFoundException {
        String description;
        boolean z16;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        String string;
        String string2;
        n2Var.getClass();
        int videoDuration = 0;
        if (com.tencent.mm.sdk.platformtools.x8.K0(r1Var.getFeedObject().getDescription())) {
            Resources resources = n2Var.getContext().getResources();
            Object[] objArr = new Object[1];
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Activity context = n2Var.getContext();
            b32.s1 contact = r1Var.getContact();
            String strG0 = contact != null ? contact.G0() : null;
            ((w90.e) xVar).getClass();
            objArr[0] = com.tencent.mm.pluginsdk.ui.span.a0.i(context, strG0);
            description = resources.getString(R.string.cw6, objArr);
        } else {
            description = r1Var.getFeedObject().getDescription();
        }
        kotlin.jvm.internal.o.d(description);
        n2Var.f127149e.set(5, 0);
        n2Var.f127149e.set(3, Integer.valueOf(i16));
        LinkedList list = n2Var.f127149e.getList(1);
        if (list != null) {
            list.clear();
        }
        LinkedList list2 = n2Var.f127149e.getList(6);
        if (list2 != null) {
            list2.clear();
        }
        LinkedList list3 = n2Var.f127149e.getList(6);
        if (list3 != null) {
            list3.add(r1Var.getFeedObject().getFeedObject());
        }
        n2Var.f127149e.set(7, Long.valueOf(r1Var.getFeedObject().getTimestamps() + (r1Var.getFeedObject().getFeedObject().getUrlValidDuration() * 1000)));
        MultiTaskInfo multiTaskInfo = (MultiTaskInfo) n2Var.f127152h.get(Long.valueOf(r1Var.getItemId()));
        if (multiTaskInfo != null) {
            com.tencent.mm.plugin.finder.megavideo.multitask.h hVar = n2Var.f127148d;
            if (hVar == null) {
                kotlin.jvm.internal.o.o("multiTaskHelper");
                throw null;
            }
            hVar.f13397a = multiTaskInfo;
            z16 = true;
        } else {
            com.tencent.mm.plugin.finder.megavideo.multitask.h hVar2 = n2Var.f127148d;
            if (hVar2 == null) {
                kotlin.jvm.internal.o.o("multiTaskHelper");
                throw null;
            }
            hVar2.f13397a = new MultiTaskInfo();
            com.tencent.mm.plugin.finder.megavideo.multitask.h hVar3 = n2Var.f127148d;
            if (hVar3 == null) {
                kotlin.jvm.internal.o.o("multiTaskHelper");
                throw null;
            }
            MultiTaskInfo multiTaskInfo2 = hVar3.f13397a;
            if (multiTaskInfo2 != null) {
                multiTaskInfo2.field_updateTime = nt0.kc.c();
            }
            com.tencent.mm.plugin.finder.megavideo.multitask.h hVar4 = n2Var.f127148d;
            if (hVar4 == null) {
                kotlin.jvm.internal.o.o("multiTaskHelper");
                throw null;
            }
            MultiTaskInfo multiTaskInfo3 = hVar4.f13397a;
            if (multiTaskInfo3 != null) {
                multiTaskInfo3.field_id = ah0.v.t(r1Var.getItemId());
            }
            com.tencent.mm.plugin.finder.megavideo.multitask.h hVar5 = n2Var.f127148d;
            if (hVar5 == null) {
                kotlin.jvm.internal.o.o("multiTaskHelper");
                throw null;
            }
            MultiTaskInfo multiTaskInfo4 = hVar5.f13397a;
            if (multiTaskInfo4 != null) {
                multiTaskInfo4.field_type = 22;
            }
            ConcurrentHashMap concurrentHashMap = n2Var.f127152h;
            Long lValueOf = Long.valueOf(r1Var.getItemId());
            com.tencent.mm.plugin.finder.megavideo.multitask.h hVar6 = n2Var.f127148d;
            if (hVar6 == null) {
                kotlin.jvm.internal.o.o("multiTaskHelper");
                throw null;
            }
            MultiTaskInfo multiTaskInfo5 = hVar6.f13397a;
            kotlin.jvm.internal.o.d(multiTaskInfo5);
            z16 = false;
        }
        com.tencent.mm.plugin.finder.megavideo.multitask.h hVar7 = n2Var.f127148d;
        if (hVar7 == null) {
            kotlin.jvm.internal.o.o("multiTaskHelper");
            throw null;
        }
        MultiTaskInfo multiTaskInfo6 = hVar7.f13397a;
        if (multiTaskInfo6 != null) {
            multiTaskInfo6.field_id = ah0.v.t(r1Var.getItemId());
            multiTaskInfo6.E0().set(1, description);
            eg4 eg4VarE0 = multiTaskInfo6.E0();
            b32.s1 contact2 = r1Var.getContact();
            eg4VarE0.set(5, contact2 != null ? contact2.getAvatarUrl() : "");
            f94 f94Var = n2Var.f127149e;
            multiTaskInfo6.field_data = f94Var != null ? f94Var.toByteArray() : null;
            b32.s1 contact3 = r1Var.getContact();
            if (contact3 != null) {
                multiTaskInfo6.E0().set(0, contact3.G0());
                multiTaskInfo6.E0().set(10, contact3.O0());
                FinderAuthInfo finderAuthInfo = contact3.field_authInfo;
                if (finderAuthInfo != null) {
                    if (!(finderAuthInfo.getAuthIconType() > 0)) {
                        finderAuthInfo = null;
                    }
                    if (finderAuthInfo != null) {
                        multiTaskInfo6.E0().set(6, Integer.valueOf(finderAuthInfo.getAuthIconType()));
                        multiTaskInfo6.E0().set(2, finderAuthInfo.getAuthIconUrl());
                    }
                }
            }
            if (j42.i0.B(r1Var.getFeedObject().getFeedObject())) {
                eg4 eg4VarE02 = multiTaskInfo6.E0();
                wq4.f1 f1VarB = j42.b0.b(r1Var.getFeedObject().getFeedObject());
                if (f1VarB == null || (string = f1VarB.getString(0)) == null) {
                    string = multiTaskInfo6.E0().getString(0);
                }
                eg4VarE02.set(0, string);
                eg4 eg4VarE03 = multiTaskInfo6.E0();
                wq4.f1 f1VarB2 = j42.b0.b(r1Var.getFeedObject().getFeedObject());
                if (f1VarB2 == null || (string2 = f1VarB2.getString(1)) == null) {
                    string2 = multiTaskInfo6.E0().getString(5);
                }
                eg4VarE03.set(5, string2);
                multiTaskInfo6.E0().set(6, 0);
                multiTaskInfo6.E0().set(2, "");
            }
            eg4 eg4VarE04 = multiTaskInfo6.E0();
            FinderObjectDesc objectDesc = r1Var.getFeedObject().getFeedObject().getObjectDesc();
            if (objectDesc != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) ph5.n0.X(media)) != null) {
                videoDuration = finderMedia.getVideoDuration();
            }
            eg4VarE04.set(3, Integer.valueOf(videoDuration));
        }
        if (n2Var.f127153i) {
            return;
        }
        com.tencent.mm.plugin.finder.megavideo.multitask.h hVar8 = n2Var.f127148d;
        if (hVar8 == null) {
            kotlin.jvm.internal.o.o("multiTaskHelper");
            throw null;
        }
        ((rd5.t0) rd5.t0.f344539d).p(new com.tencent.mm.plugin.finder.megavideo.multitask.d(hVar8));
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderAddHistoryUIC", "addToTaskbar: add to history, playTime = " + i16 + ", feedId = " + ah0.v.t(r1Var.getItemId()), null);
    }

    public final boolean C3() {
        RecyclerView recyclerViewE3 = E3();
        if (recyclerViewE3 != null) {
            RecyclerView.LayoutManager layoutManager = recyclerViewE3.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                return false;
            }
            androidx.recyclerview.widget.h3 h3VarO0 = recyclerViewE3.o0(linearLayoutManager.w());
            c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
            if (s0Var != null) {
                Object obj = s0Var.f20435i;
                if (obj instanceof sf2.r1) {
                    sf2.r1 r1Var = (sf2.r1) obj;
                    if ((r1Var.getFeedObject().isLongVideo() && !r1Var.f355560e) || this.f127153i) {
                        if (this.f127153i && r1Var.getItemId() != getIntent().getLongExtra("KEY_CACHE_OBJECT_ID", 0L)) {
                            com.tencent.mm.sdk.platformtools.m2.j("FinderAddHistoryUIC", "addOrUpdateHistory: return for multi task, curr feed id=".concat(ah0.v.t(r1Var.getItemId())), null);
                            return false;
                        }
                        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
                        ah0.v.K("addHistory", true, new y1(this, obj, finderVideoLayout != null ? finderVideoLayout.getCurrentPosSec() : 0));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void D3(c75.s0 holder, boolean z16) {
        String description;
        Bitmap bitmapD;
        String string;
        int i16;
        String string2;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderAddHistoryUIC", "addToMultiTask: item is not BaseFinderFeed", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderAddHistoryUIC", "addToMultiTask: item=" + baseFinderFeed + ", isFromSwipe=" + z16, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(baseFinderFeed.getFeedObject().getDescription())) {
            Resources resources = getContext().getResources();
            Object[] objArr = new Object[1];
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Activity context = getContext();
            b32.s1 contact = baseFinderFeed.getContact();
            String strG0 = contact != null ? contact.G0() : null;
            ((w90.e) xVar).getClass();
            objArr[0] = com.tencent.mm.pluginsdk.ui.span.a0.i(context, strG0);
            description = resources.getString(R.string.cw6, objArr);
        } else {
            description = baseFinderFeed.getFeedObject().getDescription();
        }
        kotlin.jvm.internal.o.d(description);
        f94 f94Var = new f94();
        f94Var.set(3, 0);
        LinkedList list = f94Var.getList(1);
        if (list != null) {
            list.clear();
        }
        LinkedList list2 = f94Var.getList(6);
        if (list2 != null) {
            list2.clear();
        }
        LinkedList list3 = f94Var.getList(6);
        if (list3 != null) {
            list3.add(baseFinderFeed.getFeedObject().getFeedObject());
        }
        ed2 client_local_buffer = baseFinderFeed.getFeedObject().getFeedObject().getClient_local_buffer();
        f94Var.set(7, Long.valueOf(client_local_buffer != null ? client_local_buffer.getLong(0) : nt0.kc.c()));
        baseFinderFeed.getFeedObject().getFeedObject().getUrlValidDuration();
        long jC = nt0.kc.c();
        com.tencent.mm.plugin.finder.megavideo.multitask.h hVar = this.f127148d;
        if (hVar == null) {
            kotlin.jvm.internal.o.o("multiTaskHelper");
            throw null;
        }
        MultiTaskInfo multiTaskInfo = hVar.f13397a;
        if (multiTaskInfo != null) {
            multiTaskInfo.field_id = ah0.v.t(baseFinderFeed.getItemId());
            multiTaskInfo.field_showData = new eg4();
            multiTaskInfo.E0().set(1, description);
            b32.s1 contact2 = baseFinderFeed.getContact();
            if (contact2 != null) {
                multiTaskInfo.E0().set(5, contact2.getAvatarUrl());
                multiTaskInfo.E0().set(0, contact2.G0());
                multiTaskInfo.E0().set(10, contact2.O0());
                FinderAuthInfo finderAuthInfo = contact2.field_authInfo;
                if (finderAuthInfo != null) {
                    if (!(finderAuthInfo.getAuthIconType() > 0)) {
                        finderAuthInfo = null;
                    }
                    if (finderAuthInfo != null) {
                        multiTaskInfo.E0().set(6, Integer.valueOf(finderAuthInfo.getAuthIconType()));
                        multiTaskInfo.E0().set(2, finderAuthInfo.getAuthIconUrl());
                    }
                }
            }
            multiTaskInfo.field_data = f94Var.toByteArray();
            eg4 eg4VarE0 = multiTaskInfo.E0();
            FinderObjectDesc objectDesc = baseFinderFeed.getFeedObject().getFeedObject().getObjectDesc();
            eg4VarE0.set(3, Integer.valueOf((objectDesc == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null) ? 0 : finderMedia.getVideoDuration()));
            multiTaskInfo.field_createTime = jC;
            if (j42.i0.B(baseFinderFeed.getFeedObject().getFeedObject())) {
                eg4 eg4VarE02 = multiTaskInfo.E0();
                wq4.f1 f1VarB = j42.b0.b(baseFinderFeed.getFeedObject().getFeedObject());
                if (f1VarB == null || (string = f1VarB.getString(0)) == null) {
                    string = multiTaskInfo.E0().getString(0);
                }
                eg4VarE02.set(0, string);
                eg4 eg4VarE03 = multiTaskInfo.E0();
                wq4.f1 f1VarB2 = j42.b0.b(baseFinderFeed.getFeedObject().getFeedObject());
                if (f1VarB2 == null || (string2 = f1VarB2.getString(1)) == null) {
                    i16 = 5;
                    string2 = multiTaskInfo.E0().getString(5);
                } else {
                    i16 = 5;
                }
                eg4VarE03.set(i16, string2);
                multiTaskInfo.E0().set(6, 0);
                multiTaskInfo.E0().set(2, "");
            }
        }
        if (F3()) {
            com.tencent.mm.plugin.multitask.l0 l0Var = (com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class);
            MultiTaskInfo multiTaskInfo2 = new MultiTaskInfo();
            multiTaskInfo2.field_id = ah0.v.t(baseFinderFeed.getItemId());
            multiTaskInfo2.field_type = 22;
            if (((com.tencent.mm.plugin.multitask.p1) l0Var).sa(multiTaskInfo2)) {
                com.tencent.mm.plugin.finder.megavideo.multitask.h hVar2 = this.f127148d;
                if (hVar2 == null) {
                    kotlin.jvm.internal.o.o("multiTaskHelper");
                    throw null;
                }
                hVar2.B(false);
                com.tencent.mm.sdk.platformtools.m2.j("FinderAddHistoryUIC", "addToMultiTask: item=" + baseFinderFeed + ", isFromSwipe=" + z16 + " return for removeTaskInfoAndCoverImg", null);
                return;
            }
        }
        com.tencent.mm.plugin.finder.megavideo.multitask.h hVar3 = this.f127148d;
        if (hVar3 == null) {
            kotlin.jvm.internal.o.o("multiTaskHelper");
            throw null;
        }
        dg4 dg4Var = hVar3.f13399c;
        xf4 xf4Var = dg4Var != null ? (xf4) dg4Var.getCustom(6) : null;
        if (xf4Var != null) {
            xf4Var.set(0, Long.valueOf(z16 ? 7L : 8L));
        }
        d05.u uVar = d05.u.f207372a;
        if (((yq) uVar.c(getActivity()).e(yq.class)) != null) {
            FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
            com.tencent.mm.plugin.finder.megavideo.multitask.h hVar4 = this.f127148d;
            if (hVar4 == null) {
                kotlin.jvm.internal.o.o("multiTaskHelper");
                throw null;
            }
            com.tencent.mm.plugin.finder.megavideo.multitask.h.c0(hVar4, finderVideoLayout.getBitmap(), ah0.v.s(finderVideoLayout), false, 4, null);
            o1 o1Var = (o1) uVar.b(getContext()).e(o1.class);
            if (o1Var != null) {
                o1Var.f127242e = false;
            }
            if (!z16) {
                com.tencent.mm.plugin.finder.megavideo.multitask.h hVar5 = this.f127148d;
                if (hVar5 == null) {
                    kotlin.jvm.internal.o.o("multiTaskHelper");
                    throw null;
                }
                hVar5.B(true);
            }
        } else {
            if (z16) {
                bitmapD = null;
            } else {
                bitmapD = r35.g.d(holder.itemView, (int) (r2.getWidth() / 1.0f), (int) (holder.itemView.getHeight() / 1.0f), false, Bitmap.Config.ARGB_8888);
            }
            com.tencent.mm.plugin.finder.megavideo.multitask.h hVar6 = this.f127148d;
            if (hVar6 == null) {
                kotlin.jvm.internal.o.o("multiTaskHelper");
                throw null;
            }
            com.tencent.mm.plugin.finder.megavideo.multitask.h.c0(hVar6, bitmapD, null, z16, 2, null);
            if (z16) {
                o1 o1Var2 = (o1) uVar.b(getContext()).e(o1.class);
                if (o1Var2 != null) {
                    o1Var2.f127242e = false;
                }
            } else {
                com.tencent.mm.plugin.finder.megavideo.multitask.h hVar7 = this.f127148d;
                if (hVar7 == null) {
                    kotlin.jvm.internal.o.o("multiTaskHelper");
                    throw null;
                }
                if (F3()) {
                    hVar7.V(true, 8, b93.c.f13401e);
                } else {
                    s83.c cVar = hVar7.f13431d;
                    if (cVar != null) {
                        u83.q.f371531a.a(cVar, ((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).fa(), null, true, -1.0f, new com.tencent.mm.plugin.finder.megavideo.multitask.g(hVar7), false, false);
                    }
                }
                if (!F3()) {
                    ah0.v.T(500L, new a2(this));
                }
            }
        }
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("view_id", "button_float_frame");
        lVarArr[1] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
        lVarArr[2] = new oh5.l("behaviour_session_id", al2VarJ3 != null ? al2VarJ3.getString(0) : null);
        lVarArr[3] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr[4] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        lVarArr[5] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        ((kq1.a) vVar).lc("view_clk", ph5.c1.j(lVarArr), 25496);
    }

    public final RecyclerView E3() {
        View viewFindViewById;
        if (getActivity() instanceof FinderHomeUI) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            View view = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).getActiveFragment().getView();
            viewFindViewById = view != null ? view.findViewById(R.id.m6e) : null;
        } else {
            viewFindViewById = findViewById(R.id.m6e);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = viewFindViewById instanceof RefreshLoadMoreLayout ? (RefreshLoadMoreLayout) viewFindViewById : null;
        if (refreshLoadMoreLayout != null) {
            return refreshLoadMoreLayout.getRecyclerView();
        }
        return null;
    }

    public final boolean F3() {
        return ((Boolean) ((oh5.n) this.f127155n).getValue()).booleanValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        if (this.f127153i) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            if (!((pg) d05.z.f207384a.a(activity).a(pg.class)).f127392d) {
                boolean zC3 = C3();
                com.tencent.mm.sdk.platformtools.m2.j("FinderAddHistoryUIC", "onBackPressed: update ret=" + zC3, null);
                if (zC3) {
                    com.tencent.mm.plugin.finder.megavideo.multitask.h hVar = this.f127148d;
                    if (hVar == null) {
                        kotlin.jvm.internal.o.o("multiTaskHelper");
                        throw null;
                    }
                    if (hVar.U(2, false)) {
                        this.f127154m = true;
                        return true;
                    }
                } else {
                    bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    com.tencent.mm.plugin.multitask.l0.ec((com.tencent.mm.plugin.multitask.l0) mVarC, 2, null, 0, null, 14, null);
                }
            }
        }
        return super.onBackPressed();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00c9  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreateAfter(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.n2.onCreateAfter(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        com.tencent.mm.plugin.finder.megavideo.multitask.h hVar = this.f127148d;
        if (hVar != null) {
            hVar.A();
        } else {
            kotlin.jvm.internal.o.o("multiTaskHelper");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        com.tencent.mm.plugin.finder.megavideo.multitask.h hVar = this.f127148d;
        if (hVar != null) {
            hVar.z();
        } else {
            kotlin.jvm.internal.o.o("multiTaskHelper");
            throw null;
        }
    }
}
