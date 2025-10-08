package com.tencent.mm.plugin.finder.member.preview;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import b32.g1;
import b32.s1;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import oe2.o1;
import oe2.p1;
import pb0.s3;
import ph5.c1;
import pp2.f5;
import pp2.la;

/* loaded from: classes2.dex */
public final class j extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public View f114314d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f114315e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f114316f;

    /* renamed from: g, reason: collision with root package name */
    public xc0 f114317g;

    /* renamed from: h, reason: collision with root package name */
    public String f114318h;

    /* renamed from: i, reason: collision with root package name */
    public int f114319i;

    /* renamed from: m, reason: collision with root package name */
    public int f114320m;

    /* renamed from: n, reason: collision with root package name */
    public int f114321n;

    /* renamed from: o, reason: collision with root package name */
    public String f114322o;

    /* renamed from: p, reason: collision with root package name */
    public s1 f114323p;

    /* renamed from: q, reason: collision with root package name */
    public int f114324q;

    /* renamed from: r, reason: collision with root package name */
    public int f114325r;

    /* renamed from: s, reason: collision with root package name */
    public int f114326s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f114315e = new ArrayList();
        this.f114317g = new xc0(0, null, 3, null);
        this.f114318h = "";
        this.f114322o = "";
    }

    public final View B3() {
        View view = this.f114314d;
        if (view == null) {
            View viewInflate = ad.b(getContext()).inflate(R.layout.b2y, (ViewGroup) null, false);
            RecyclerView recyclerView = (RecyclerView) getActivity().findViewById(R.id.lqa);
            TextView textView = (TextView) viewInflate.findViewById(R.id.jfy);
            View viewFindViewById = viewInflate.findViewById(R.id.l4v);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.jfd);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.jff);
            ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.a86);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.jfi);
            TextView textView4 = (TextView) viewInflate.findViewById(R.id.jfq);
            AppBarLayout appBarLayout = (AppBarLayout) viewInflate.findViewById(R.id.l3n);
            FinderRefreshLayout finderRefreshLayout = (FinderRefreshLayout) viewInflate.findViewById(R.id.l4j);
            RecyclerView recyclerView2 = (RecyclerView) viewInflate.findViewById(R.id.l4i);
            View viewFindViewById2 = viewInflate.findViewById(R.id.kqj);
            TextView textView5 = (TextView) viewInflate.findViewById(R.id.kr6);
            oj.o0(((TextView) viewInflate.findViewById(R.id.kqh)).getPaint(), 0.8f);
            oj.o0(((TextView) viewInflate.findViewById(R.id.kqw)).getPaint(), 0.8f);
            oj.o0(((TextView) viewInflate.findViewById(R.id.fsf)).getPaint(), 0.8f);
            int iH = nk.h(getContext());
            textView.setText(this.f114322o);
            viewFindViewById.setPadding(0, iH, 0, 0);
            p1 p1Var = p1.f319052a;
            fj0.d dVarA = p1Var.a();
            s1 s1Var = this.f114323p;
            String avatarUrl = s1Var != null ? s1Var.getAvatarUrl() : null;
            boolean z16 = x8.f182599a;
            if (avatarUrl == null) {
                avatarUrl = "";
            }
            oe2.w wVar = new oe2.w(avatarUrl, f40.X);
            kotlin.jvm.internal.o.d(imageView);
            dVarA.c(wVar, imageView, p1Var.h(o1.f319029h));
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Activity context = getContext();
            s1 s1Var2 = this.f114323p;
            String strG0 = s1Var2 != null ? s1Var2.G0() : null;
            ((w90.e) xVar).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strG0));
            ((f5) bv4.n0.c(f5.class)).getClass();
            g1 g1Var = g1.f11555a;
            kotlin.jvm.internal.o.d(imageView2);
            s1 s1Var3 = this.f114323p;
            la.a(g1Var, imageView2, s1Var3 != null ? s1Var3.field_authInfo : null, 0, 4, null);
            oj.o0(textView3.getPaint(), 0.8f);
            if (this.f114324q == 0) {
                textView4.setText(getContext().getString(R.string.en6, Integer.valueOf(this.f114325r)));
            } else {
                textView4.setText(getContext().getString(R.string.f47801en5, Integer.valueOf(this.f114325r)));
            }
            appBarLayout.a(new c(iH, this, textView));
            kotlin.jvm.internal.o.d(recyclerView2);
            kotlin.jvm.internal.o.d(recyclerView);
            kotlin.jvm.internal.o.d(finderRefreshLayout);
            recyclerView2.setItemAnimator(null);
            recyclerView2.setLayoutManager(this.f114317g.d(getContext()));
            recyclerView2.N(this.f114317g.c());
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.member.preview.FinderMemberPreviewFeedItemUIC$initRecycleView$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return this.this$0.f114317g.b(null).getItemConvert(type);
                }
            }, this.f114315e, false);
            wxRecyclerAdapter.f20416o = new e(this);
            recyclerView2.setAdapter(wxRecyclerAdapter);
            finderRefreshLayout.setOnSimpleAction(new f(this, recyclerView2, finderRefreshLayout));
            finderRefreshLayout.post(new g(finderRefreshLayout));
            qb0.g0 g0Var = (qb0.g0) bv4.n0.c(qb0.g0.class);
            Activity context2 = getContext();
            ((s3) g0Var).getClass();
            textView5.setTypeface(r1.H(context2, 3));
            int i16 = this.f114320m;
            textView5.setText(i16 > 0 ? String.valueOf(i16) : String.valueOf(this.f114319i));
            Activity context3 = getContext();
            kotlin.jvm.internal.o.g(context3, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context3 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ff2.b bVar = (ff2.b) zVar.a((AppCompatActivity) context3).e(ff2.b.class);
            int i17 = bVar != null ? bVar.f228662d : 0;
            viewFindViewById2.setOnClickListener(new d(this, viewFindViewById2, i17));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewFindViewById2, "become_member");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewFindViewById2, 40, 25496);
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[6];
            lVarArr[0] = new oh5.l("member_inlet_source", Integer.valueOf(i17));
            fz fzVar = jz.f126821y1;
            jz jzVarF = fzVar.f(getContext());
            lVarArr[1] = new oh5.l("comment_scene", jzVarF != null ? Integer.valueOf(jzVarF.f126830m) : null);
            lVarArr[2] = new oh5.l("finder_username", this.f114318h);
            jz jzVarF2 = fzVar.f(getContext());
            lVarArr[3] = new oh5.l("finder_tab_context_id", jzVarF2 != null ? jzVarF2.f126836q : null);
            jz jzVarF3 = fzVar.f(getContext());
            lVarArr[4] = new oh5.l("finder_context_id", jzVarF3 != null ? jzVarF3.f126832o : null);
            jz jzVarF4 = fzVar.f(getContext());
            lVarArr[5] = new oh5.l("behaviour_session_id", jzVarF4 != null ? jzVarF4.f126833p : null);
            ((kq1.a) vVar).Xd(viewFindViewById2, c1.j(lVarArr));
            view = viewInflate;
        }
        this.f114314d = view;
        return view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f114315e = new ArrayList();
        this.f114317g = new xc0(0, null, 3, null);
        this.f114318h = "";
        this.f114322o = "";
    }
}
