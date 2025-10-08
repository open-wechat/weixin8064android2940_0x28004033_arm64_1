package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.view.FinderColumnFrameLayout;
import com.tencent.mm.plugin.finder.view.FinderNPSFrameLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.u70;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;
import wq4.af2;
import wq4.al2;
import wq4.q04;

/* loaded from: classes2.dex */
public final class ji extends c75.r {
    public boolean A;
    public View B;
    public xm2.o9 C;
    public final oh5.g D;
    public t52.c E;
    public com.tencent.mm.plugin.finder.view.r9 F;
    public final oh5.g G;
    public int H;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f98098e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.feed.j8 f98099f;

    /* renamed from: g, reason: collision with root package name */
    public final int f98100g;

    /* renamed from: h, reason: collision with root package name */
    public final String f98101h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f98102i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f98103m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f98104n;

    /* renamed from: o, reason: collision with root package name */
    public int f98105o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f98106p;

    /* renamed from: q, reason: collision with root package name */
    public c75.s0 f98107q;

    /* renamed from: r, reason: collision with root package name */
    public FinderNPSFrameLayout f98108r;

    /* renamed from: s, reason: collision with root package name */
    public int f98109s;

    /* renamed from: t, reason: collision with root package name */
    public FinderColumnFrameLayout f98110t;

    /* renamed from: u, reason: collision with root package name */
    public int f98111u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f98112v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f98113w;

    /* renamed from: x, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f98114x;

    /* renamed from: y, reason: collision with root package name */
    public Map f98115y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f98116z;

    public ji(di5.l lVar, com.tencent.mm.plugin.finder.feed.j8 contract, int i16) {
        AppCompatActivity context;
        h42.c cVarL3;
        kotlin.jvm.internal.o.g(contract, "contract");
        this.f98098e = lVar;
        this.f98099f = contract;
        this.f98100g = i16;
        this.f98101h = "FinderFeedPlaceHolderConvert";
        this.f98102i = oh5.h.a(bi.f97447d);
        this.f98103m = oh5.h.a(ai.f97376d);
        this.f98104n = oh5.h.a(gi.f97877d);
        this.f98105o = 3;
        this.f98114x = new com.tencent.mm.sdk.platformtools.e4(new hi(this), true);
        MMActivity f115726d = contract.getF115726d();
        if (f115726d != null && (context = f115726d.getContext()) != null) {
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            if (jzVar != null && (cVarL3 = jzVar.L3(i16)) != null) {
                cVarL3.a(new bh(this));
            }
        }
        this.D = oh5.h.a(ii.f98017d);
        this.G = oh5.h.a(new vh(this));
    }

    public static final Map n(ji jiVar) {
        BaseFinderFeed baseFinderFeed;
        BaseFinderFeed baseFinderFeed2;
        xm2.o9 o9Var = jiVar.C;
        String strC0 = null;
        Object tag = o9Var != null ? o9Var.getTag() : null;
        dh dhVar = tag instanceof dh ? (dh) tag : null;
        oh5.l[] lVarArr = new oh5.l[2];
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t((dhVar == null || (baseFinderFeed2 = dhVar.f97631b) == null) ? 0L : baseFinderFeed2.getItemId()));
        if (dhVar != null && (baseFinderFeed = dhVar.f97631b) != null) {
            strC0 = baseFinderFeed.c0();
        }
        lVarArr[1] = new oh5.l("session_buffer", strC0);
        return ph5.c1.j(lVarArr);
    }

    public final void A(String str, BaseFinderFeed baseFinderFeed, ch chVar) {
        String string;
        String string2;
        String string3;
        boolean z16;
        boolean z17;
        String str2 = this.f98101h;
        try {
            com.tencent.mm.sdk.platformtools.m2.j(str2, str + " removeSocialItem item=" + baseFinderFeed + ",removeReason=" + chVar, null);
            if (baseFinderFeed == null) {
                return;
            }
            ch chVar2 = ch.f97524h;
            com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98099f;
            if (chVar == chVar2) {
                ah0.z.a(np2.b.f313277b, "removeSocialHotPlaceHolder", false, null, null, false, false, null, 124, null);
            } else if (chVar == ch.f97521e) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, str + " change to target tab", null);
            } else {
                MMActivity context = j8Var.getF115726d();
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
                al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                oh5.l[] lVarArr = new oh5.l[5];
                String str3 = "";
                if (al2VarJ3 == null || (string = al2VarJ3.getString(1)) == null) {
                    string = "";
                }
                lVarArr[0] = new oh5.l("finder_context_id", string);
                if (al2VarJ3 == null || (string2 = al2VarJ3.getString(2)) == null) {
                    string2 = "";
                }
                lVarArr[1] = new oh5.l("finder_tab_context_id", string2);
                lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
                lVarArr[3] = new oh5.l("ltr_card_unexpose_reason", Integer.valueOf(chVar.f97526d));
                af2 place_holder_info = baseFinderFeed.getFeedObject().getFinderObject().getPlace_holder_info();
                if (place_holder_info != null && (string3 = place_holder_info.getString(5)) != null) {
                    str3 = string3;
                }
                lVarArr[4] = new oh5.l("report_info", str3);
                ((kq1.a) vVar).gc("lead_to_rec_card", "lead_to_rec_card_unexpose", ph5.c1.j(lVarArr), 1, false);
            }
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z17 = false;
            }
            if (z17 && chVar == ch.f97522f) {
                tw4.u7.g(com.tencent.mm.sdk.platformtools.a3.f181960a, "Debug:\u5f15\u5bfc\u5361\u7247\u53d6\u4e0d\u5230\u6709\u6548feed\u64ad\u653e\uff0c\u6240\u4ee5\u5220\u9664\u4e86");
            }
            j8Var.w0(baseFinderFeed);
        } catch (Exception e16) {
            j42.c.a(e16, String.valueOf(str2));
        }
    }

    public final void B() {
        this.f98112v = true;
        TextView textView = this.f98106p;
        if (textView != null) {
            textView.setVisibility(8);
        }
        this.f98111u = 0;
        this.f98114x.d();
    }

    public final void C(ImageView imageView, BaseFinderFeed baseFinderFeed, int i16) {
        q04 q04Var = (q04) ph5.n0.X(baseFinderFeed.getFeedObject().getMediaList());
        if (q04Var != null) {
            boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(q04Var.getString(41));
            oe2.p1 p1Var = oe2.p1.f319052a;
            String str = this.f98101h;
            if (!zK0) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "bindSocialHotPlaceHolder: use full cover url, position=" + i16 + ", feedId=" + ah0.v.t(baseFinderFeed.getItemId()), null);
                p1Var.e().c(new oe2.o4(q04Var, f40.f119621e, null, 4, null), imageView, p1Var.h(oe2.o1.C));
                return;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(q04Var.getString(16))) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "bindSocialHotPlaceHolder: use thumb url, position=" + i16 + ", feedId=" + ah0.v.t(baseFinderFeed.getItemId()), null);
                p1Var.e().c(new oe2.l1(q04Var, f40.f119622f, null, null, 12, null), imageView, p1Var.h(oe2.o1.C));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "bindSocialHotPlaceHolder: use cover url, position=" + i16 + ", feedId=" + ah0.v.t(baseFinderFeed.getItemId()), null);
            p1Var.e().c(new oe2.a4(q04Var, f40.f119621e, null, 4, null), imageView, p1Var.h(oe2.o1.C));
        }
    }

    @Override // c75.r
    public int e() {
        return R.layout.b_f;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x043f  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r39, c75.c r40, int r41, int r42, boolean r43, java.util.List r44) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.ji.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.fvd);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        com.tencent.mm.ui.sj.a((TextView) viewN);
        ViewStub viewStub = (ViewStub) holder.n(R.id.f43275qx2);
        View viewInflate = viewStub != null ? viewStub.inflate() : null;
        this.B = viewInflate;
        if (viewInflate != null) {
            RoundCornerConstraintLayout roundCornerConstraintLayout = (RoundCornerConstraintLayout) viewInflate.findViewById(R.id.qnz);
            if (roundCornerConstraintLayout != null) {
                roundCornerConstraintLayout.setRadius(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36550dv));
            }
            RoundCornerConstraintLayout roundCornerConstraintLayout2 = (RoundCornerConstraintLayout) viewInflate.findViewById(R.id.quv);
            if (roundCornerConstraintLayout2 != null) {
                roundCornerConstraintLayout2.setRadius(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36462bl));
            }
        }
    }

    @Override // c75.r
    public void j(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
        B();
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        androidx.recyclerview.widget.c2 adapter;
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j(this.f98101h, "onViewRecycled finderVideoView=" + this.C, null);
        FinderColumnFrameLayout finderColumnFrameLayout = this.f98110t;
        if (finderColumnFrameLayout != null && (adapter = finderColumnFrameLayout.getRecyclerView().getAdapter()) != null) {
            adapter.onViewRecycled(holder);
        }
        z();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0274  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(c75.s0 r25, sf2.l1 r26, int r27) {
        /*
            Method dump skipped, instructions count: 1559
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.ji.o(c75.s0, sf2.l1, int):void");
    }

    public final void p(c75.s0 s0Var, sf2.l1 l1Var) {
        String string;
        String string2;
        af2 place_holder_info = l1Var.getFeedObject().getFinderObject().getPlace_holder_info();
        int integer = place_holder_info != null ? place_holder_info.getInteger(2) : 1;
        this.A = true;
        String str = this.f98101h;
        com.tencent.mm.sdk.platformtools.m2.j(str, "bindEnableRecommend showType:" + integer, null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        View viewN = s0Var.n(R.id.fuz);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert", "bindEnableRecommend", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedPlaceHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert", "bindEnableRecommend", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedPlaceHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN2 = s0Var.n(R.id.f41463g30);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert", "bindEnableRecommend", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedPlaceHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert", "bindEnableRecommend", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedPlaceHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Context context = s0Var.f20431e;
        is4.a.a(context, 48.0f);
        kq1.a aVar = (kq1.a) vVar;
        aVar.pe(viewN2, "open_personalized_rec_guide");
        aVar.ae(viewN2, 32, 25496);
        aVar.da(viewN2, new fh(s0Var));
        s0Var.n(R.id.nsw).setOnClickListener(null);
        TextView textView = (TextView) s0Var.n(R.id.roo);
        if (textView != null) {
            af2 place_holder_info2 = l1Var.getFeedObject().getFinderObject().getPlace_holder_info();
            String string3 = place_holder_info2 != null ? place_holder_info2.getString(6) : null;
            if (string3 == null || string3.length() == 0) {
                string2 = context.getString(R.string.mrm);
            } else {
                af2 place_holder_info3 = l1Var.getFeedObject().getFinderObject().getPlace_holder_info();
                string2 = place_holder_info3 != null ? place_holder_info3.getString(6) : null;
            }
            textView.setText(string2);
        }
        if (integer == 7) {
            TextView textView2 = (TextView) s0Var.n(R.id.f41455rp4);
            af2 place_holder_info4 = l1Var.getFeedObject().getFinderObject().getPlace_holder_info();
            String string4 = "";
            if (place_holder_info4 == null || (string = place_holder_info4.getString(0)) == null) {
                string = "";
            }
            if (string.length() > 0) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "showWording:".concat(string), null);
            } else {
                boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
                int i16 = this.f98100g;
                if (zIsTeenMode) {
                    if (i16 == 1) {
                        string4 = context.getString(R.string.npz);
                    } else if (i16 == 3) {
                        string4 = context.getString(R.string.npy);
                    } else if (i16 == 4) {
                        string4 = context.getString(R.string.f47842mr3);
                    }
                    kotlin.jvm.internal.o.d(string4);
                } else {
                    if (i16 == 1) {
                        string4 = context.getString(R.string.npx);
                    } else if (i16 == 3) {
                        string4 = context.getString(R.string.npw);
                    } else if (i16 == 4) {
                        string4 = context.getString(R.string.esn);
                    }
                    kotlin.jvm.internal.o.d(string4);
                }
                string = string4;
            }
            textView2.setText(string);
            View viewN3 = s0Var.n(R.id.rom);
            if (viewN3 != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert", "bindEnableRecommend", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedPlaceHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert", "bindEnableRecommend", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedPlaceHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            ((TextView) s0Var.n(R.id.f41455rp4)).setText(context.getString(((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() ? R.string.f47841mr2 : R.string.esm));
            if (l1Var.f355446d) {
                View viewN4 = s0Var.n(R.id.rom);
                if (viewN4 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert", "bindEnableRecommend", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedPlaceHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert", "bindEnableRecommend", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedPlaceHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                View viewN5 = s0Var.n(R.id.rom);
                if (viewN5 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewN5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert", "bindEnableRecommend", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedPlaceHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert", "bindEnableRecommend", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedPlaceHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) s0Var.n(R.id.ron).getLayoutParams();
        if (marginLayoutParams != null) {
            int dimensionPixelOffset = (int) (context.getResources().getDimensionPixelOffset(R.dimen.f36518cz) * is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a));
            marginLayoutParams.height = dimensionPixelOffset;
            marginLayoutParams.width = dimensionPixelOffset;
        }
        TextView textView3 = (TextView) s0Var.n(R.id.fvd);
        if (l1Var.f355446d) {
            textView3.setBackgroundResource(R.drawable.cvg);
            textView3.setTextColor(context.getColor(R.color.f36086u9));
            textView3.setText(context.getResources().getString(R.string.npv));
        } else {
            textView3.setBackgroundResource(R.drawable.adg);
            textView3.setTextColor(context.getColor(R.color.f36083u6));
            textView3.setText(context.getResources().getString(R.string.esl));
            textView3.setOnClickListener(new gh(this, integer, s0Var, l1Var));
        }
        aVar.pe(textView3, "open_personalize_rec");
        aVar.ae(textView3, 40, 25496);
        aVar.da(textView3, new hh(s0Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(java.lang.String r32, c75.s0 r33, sf2.l1 r34, int r35, wq4.af2 r36, com.tencent.mm.plugin.finder.model.BaseFinderFeed r37, int r38) {
        /*
            Method dump skipped, instructions count: 1588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.ji.q(java.lang.String, c75.s0, sf2.l1, int, wq4.af2, com.tencent.mm.plugin.finder.model.BaseFinderFeed, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(java.lang.String r18, java.util.LinkedList r19, int r20) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.ji.r(java.lang.String, java.util.LinkedList, int):void");
    }

    public final void s(String str) {
        View view;
        ConstraintLayout constraintLayout;
        if (this.C != null) {
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            ((FinderVideoRecycler) d05.u.f207372a.e(dz0.w6.class).a(FinderVideoRecycler.class)).B3(new th(c0Var, this));
            boolean z16 = c0Var.f292771d;
            String str2 = this.f98101h;
            if (z16) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append(" FinderVideoRecycler contain videoView ");
                xm2.o9 o9Var = this.C;
                sb6.append(o9Var != null ? o9Var.hashCode() : 0);
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
                return;
            }
            xm2.o9 o9Var2 = this.C;
            Object tag = o9Var2 != null ? o9Var2.getTag() : null;
            dh dhVar = tag instanceof dh ? (dh) tag : null;
            if (dhVar != null && (view = this.B) != null && (constraintLayout = (ConstraintLayout) view.findViewById(R.id.quv)) != null) {
                y(str, constraintLayout, dhVar.f97630a, dhVar.f97631b, dhVar.f97632c, dhVar.f97633d, dhVar.f97634e);
            }
            com.tencent.mm.sdk.platformtools.m2.s(str2, str + " videoView " + this.C + " invalid!", null);
        }
    }

    public final ArrayList t() {
        DataBuffer<T> dataListJustForAdapter;
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98099f;
        if (j8Var instanceof com.tencent.mm.plugin.finder.feed.l0) {
            return ((com.tencent.mm.plugin.finder.feed.l0) j8Var).e();
        }
        FinderTimelineFeedLoader finderTimelineFeedLoaderU = u(j8Var.getF115726d(), this.f98100g);
        if (finderTimelineFeedLoaderU == null || (dataListJustForAdapter = finderTimelineFeedLoaderU.getDataListJustForAdapter()) == 0) {
            return null;
        }
        if (dataListJustForAdapter.size() > 0) {
            return dataListJustForAdapter;
        }
        return null;
    }

    public final FinderTimelineFeedLoader u(Context context, int i16) {
        FinderHomeTabFragment finderHomeTabFragmentE3;
        u70 u70Var;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderHomeUIC finderHomeUIC = (FinderHomeUIC) zVar.a((AppCompatActivity) context).e(FinderHomeUIC.class);
        if (finderHomeUIC == null || (finderHomeTabFragmentE3 = finderHomeUIC.E3(i16)) == null || (u70Var = (u70) d05.z.f207384a.b(finderHomeTabFragmentE3).e(u70.class)) == null) {
            return null;
        }
        if (!u70Var.J3()) {
            u70Var = null;
        }
        if (u70Var != null) {
            return u70Var.D3();
        }
        return null;
    }

    public final int v(String str, int i16) {
        String str2 = this.f98101h;
        int i17 = 0;
        try {
            try {
                MMActivity activity = this.f98099f.getF115726d();
                kotlin.jvm.internal.o.g(activity, "activity");
                FinderHomeTabFragment finderHomeTabFragmentE3 = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).E3(i16);
                if (finderHomeTabFragmentE3 != null) {
                    androidx.lifecycle.c1 c1VarA = d05.z.f207384a.b(finderHomeTabFragmentE3).a(u70.class);
                    if (!((u70) c1VarA).J3()) {
                        c1VarA = null;
                    }
                    u70 u70Var = (u70) c1VarA;
                    if (u70Var != null) {
                        int iC3 = u70Var.C3();
                        if (iC3 >= 0) {
                            i17 = iC3;
                        }
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j(str2, str + " tabType " + i16 + " getFirstPlayIndex=" + i17, null);
                return i17;
            } catch (Exception e16) {
                j42.c.a(e16, str2 + "_getFirstPlayIndex");
                com.tencent.mm.sdk.platformtools.m2.j(str2, str + " tabType " + i16 + " getFirstPlayIndex=0", null);
                return 0;
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, str + " tabType " + i16 + " getFirstPlayIndex=0", null);
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v9, types: [com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.finder.model.BaseFinderFeed w(java.lang.String r8, android.content.Context r9, int r10) {
        /*
            r7 = this;
            com.tencent.mm.plugin.finder.convert.uh r0 = new com.tencent.mm.plugin.finder.convert.uh
            r0.<init>(r10, r7, r8)
            com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader r9 = r7.u(r9, r10)
            r1 = 0
            r2 = 0
            r3 = 1
            if (r9 == 0) goto L24
            com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer r9 = r9.getDataListJustForAdapter()
            if (r9 == 0) goto L24
            int r4 = r9.size()
            if (r4 <= 0) goto L1c
            r4 = r3
            goto L1d
        L1c:
            r4 = r2
        L1d:
            if (r4 == 0) goto L20
            goto L21
        L20:
            r9 = r1
        L21:
            if (r9 == 0) goto L24
            goto L48
        L24:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r8)
            java.lang.String r4 = " getTabLoaderDataList tabType="
            r9.append(r4)
            r9.append(r10)
            java.lang.String r4 = ",but loader is null!"
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            java.lang.String r4 = r7.f98101h
            com.tencent.mm.sdk.platformtools.m2.e(r4, r9, r1)
            java.lang.Object r9 = r0.invoke()
            java.util.List r9 = (java.util.List) r9
        L48:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r9 = r9.iterator()
        L51:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L63
            java.lang.Object r4 = r9.next()
            boolean r5 = r4 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            if (r5 == 0) goto L51
            r0.add(r4)
            goto L51
        L63:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r0 = r0.iterator()
        L6c:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L93
            java.lang.Object r4 = r0.next()
            r5 = r4
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r5 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r5
            com.tencent.mm.plugin.finder.storage.FinderItem r6 = r5.getFeedObject()
            boolean r6 = r6.isUrlValid()
            if (r6 == 0) goto L8c
            int r5 = r5.h()
            r6 = 4
            if (r5 != r6) goto L8c
            r5 = r3
            goto L8d
        L8c:
            r5 = r2
        L8d:
            if (r5 == 0) goto L6c
            r9.add(r4)
            goto L6c
        L93:
            java.util.List r0 = j42.u.b(r9, r10)
            boolean r4 = r0.isEmpty()
            r4 = r4 ^ r3
            if (r4 == 0) goto La6
            java.lang.Object r8 = ph5.n0.V(r0)
            r1 = r8
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r1 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r1
            goto Lc4
        La6:
            boolean r0 = r9.isEmpty()
            r0 = r0 ^ r3
            if (r0 == 0) goto Lc4
            int r8 = r7.v(r8, r10)
            int r10 = r9.size()
            int r10 = r10 - r3
            if (r8 <= r10) goto Lb9
            r8 = r10
        Lb9:
            if (r8 >= 0) goto Lbc
            goto Lbd
        Lbc:
            r2 = r8
        Lbd:
            java.lang.Object r8 = r9.get(r2)
            r1 = r8
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r1 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r1
        Lc4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.ji.w(java.lang.String, android.content.Context, int):com.tencent.mm.plugin.finder.model.BaseFinderFeed");
    }

    public final int x() {
        return ((Number) ((oh5.n) this.f98102i).getValue()).intValue();
    }

    public final void y(String str, ViewGroup viewGroup, sf2.l1 l1Var, BaseFinderFeed baseFinderFeed, int i16, int i17, int i18) {
        Object next;
        FeedData feedDataA = FeedData.Companion.a(baseFinderFeed);
        LinkedList<q04> mediaList = feedDataA.getMediaList();
        boolean zIsEmpty = mediaList.isEmpty();
        String str2 = this.f98101h;
        if (zIsEmpty) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, str + " initVideoView but mediaList is empty!", null);
            return;
        }
        ej2.h hVar = ej2.h.f221756a;
        long id6 = feedDataA.getId();
        q04 q04Var = mediaList.get(0);
        kotlin.jvm.internal.o.f(q04Var, "get(...)");
        oe2.p4 p4VarC = hVar.c(id6, q04Var, false);
        boolean z16 = feedDataA.getId() == 0 && com.tencent.mm.vfs.w6.k(p4VarC.getUrl());
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderThumbPlayerProxy finderThumbPlayerProxy = new FinderThumbPlayerProxy(context);
        ((FinderVideoRecycler) d05.u.f207372a.e(dz0.w6.class).a(FinderVideoRecycler.class)).C3(finderThumbPlayerProxy);
        this.C = finderThumbPlayerProxy;
        g4.w1 w1Var = new g4.w1(viewGroup);
        while (true) {
            if (!w1Var.hasNext()) {
                next = null;
                break;
            } else {
                next = w1Var.next();
                if (((View) next) instanceof xm2.o9) {
                    break;
                }
            }
        }
        View view = (View) next;
        if (view != null) {
            viewGroup.removeView(view);
        }
        Object obj = this.C;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type android.view.View");
        viewGroup.addView((View) obj, 0, new ViewGroup.LayoutParams(-1, -2));
        xm2.o9 o9Var = this.C;
        if (o9Var != null) {
            o9Var.setTag(new dh(l1Var, baseFinderFeed, i16, i17, i18));
        }
        xm2.o9 o9Var2 = this.C;
        if (o9Var2 != null) {
            o9Var2.v(p4VarC, z16, feedDataA);
        }
        xm2.o9 o9Var3 = this.C;
        if (o9Var3 != null) {
            o9Var3.setIsShouldPlayResume(false);
        }
        pp2.d6 d6Var = (pp2.d6) bv4.n0.c(pp2.d6.class);
        FinderObject feedObject = baseFinderFeed.getFeedObject().getFeedObject();
        MMActivity context2 = this.f98099f.getF115726d();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context2).a(jz.class);
        ((com.tencent.mm.plugin.finder.service.m2) d6Var).da(feedObject, jzVar != null ? jzVar.J3().getInteger(5) : 0, 0);
        r(str + "_initVideoView", mediaList, i18);
        com.tencent.mm.sdk.platformtools.m2.j(str2, str + " initVideoView holder=" + l1Var + ",itemFeed=" + baseFinderFeed + ",position=" + i16 + ",targetTab=" + i17, null);
    }

    public final void z() {
        xm2.o9 o9Var = this.C;
        if (o9Var != null) {
            o9Var.c();
        }
        xm2.o9 o9Var2 = this.C;
        if (o9Var2 != null) {
            o9Var2.b();
        }
        this.C = null;
    }
}
