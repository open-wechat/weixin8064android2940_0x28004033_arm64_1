package com.tencent.mm.plugin.card.ui.v3;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.card.ui.CardDetailUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import rg0.a2;
import wq4.fr;
import wq4.gr;
import wq4.hr;
import wq4.kd;
import wq4.kr;
import wq4.n93;
import wq4.oh5;

@a2
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/card/ui/v3/CardHomePageV3UI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "com/tencent/mm/plugin/card/ui/v3/a", "com/tencent/mm/plugin/card/ui/v3/j", "com/tencent/mm/plugin/card/ui/v3/l", "plugin-card_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class CardHomePageV3UI extends MMActivity {

    /* renamed from: z */
    public static final /* synthetic */ int f89854z = 0;

    /* renamed from: f */
    public WxRecyclerView f89856f;

    /* renamed from: g */
    public RefreshLoadMoreLayout f89857g;

    /* renamed from: h */
    public ViewGroup f89858h;

    /* renamed from: i */
    public ViewGroup f89859i;

    /* renamed from: m */
    public TextView f89860m;

    /* renamed from: n */
    public View f89861n;

    /* renamed from: o */
    public WxRecyclerAdapter f89862o;

    /* renamed from: q */
    public int f89864q;

    /* renamed from: r */
    public boolean f89865r;

    /* renamed from: s */
    public boolean f89866s;

    /* renamed from: t */
    public boolean f89867t;

    /* renamed from: u */
    public boolean f89868u;

    /* renamed from: v */
    public kr f89869v;

    /* renamed from: w */
    public fr f89870w;

    /* renamed from: x */
    public int f89871x;

    /* renamed from: y */
    public int f89872y;

    /* renamed from: e */
    public final String f89855e = "MicroMsg.CardHomePageV3UI";

    /* renamed from: p */
    public final ArrayList f89863p = new ArrayList();

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/card/ui/v3/CardHomePageV3UI$initView$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-card_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.card.ui.v3.CardHomePageV3UI$initView$1 */
    public final class AnonymousClass1 implements c75.s {
        public AnonymousClass1() {
        }

        @Override // c75.s
        public c75.r getItemConvert(int type) {
            return new j(CardHomePageV3UI.this);
        }
    }

    public static final void K6(CardHomePageV3UI cardHomePageV3UI, String str) throws ClassNotFoundException {
        m2.j(cardHomePageV3UI.f89855e, "go to card detail: %s", str);
        Intent intent = new Intent(cardHomePageV3UI.getContext(), (Class<?>) CardDetailUI.class);
        intent.putExtra("key_card_id", str);
        intent.addFlags(131072);
        intent.putExtra("key_from_scene", 3);
        cardHomePageV3UI.startActivityForResult(intent, 4);
    }

    public final void L6(boolean z16) {
        String str = this.f89855e;
        m2.j(str, "do load home page", null);
        int i16 = 0;
        if (this.f89865r && !z16) {
            m2.s(str, "already load complete", null);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f89857g;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.N(0);
                return;
            } else {
                kotlin.jvm.internal.o.o("mRefreshLayout");
                throw null;
            }
        }
        if (this.f89866s) {
            m2.s(str, "is loading", null);
            return;
        }
        this.f89866s = true;
        int i17 = this.f89864q;
        if (z16) {
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f89857g;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("mRefreshLayout");
                throw null;
            }
            refreshLoadMoreLayout2.setHasBottomMore(true);
        } else {
            i16 = i17;
        }
        ma5.g gVarJ = new km1.c(i16, 10).j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        ah0.v.S(gVarJ, new m(this, z16));
    }

    public final void M6(hr hrVar) {
        if (hrVar != null) {
            Iterator it = hrVar.f400977d.iterator();
            while (it.hasNext()) {
                gr grVar = (gr) it.next();
                a aVar = new a();
                kotlin.jvm.internal.o.d(grVar);
                aVar.f89903d = grVar;
                this.f89863p.add(aVar);
            }
            WxRecyclerAdapter wxRecyclerAdapter = this.f89862o;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("mPageAdapter");
                throw null;
            }
            wxRecyclerAdapter.notifyDataSetChanged();
        }
        P6();
    }

    public final void N6(fr frVar) {
        if (frVar != null) {
            this.f89870w = frVar;
            if (x8.K0(frVar.f399314d)) {
                return;
            }
            removeAllOptionMenu();
            addIconOptionMenu(0, 0, R.raw.icons_outlined_more, new t(this, frVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O6(wq4.kr r31) throws android.content.res.Resources.NotFoundException, java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 493
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.card.ui.v3.CardHomePageV3UI.O6(wq4.kr):void");
    }

    public final void P6() {
        if (this.f89863p.isEmpty()) {
            View view = this.f89861n;
            if (view == null) {
                kotlin.jvm.internal.o.o("mHomePageEmptyView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/v3/CardHomePageV3UI", "updateRecentlyUsedCardTitleLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/v3/CardHomePageV3UI", "updateRecentlyUsedCardTitleLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.f89860m;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("mHomePageRecentlyUsedCardTitleTv");
                throw null;
            }
        }
        View view2 = this.f89861n;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("mHomePageEmptyView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/v3/CardHomePageV3UI", "updateRecentlyUsedCardTitleLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/v3/CardHomePageV3UI", "updateRecentlyUsedCardTitleLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView2 = this.f89860m;
        if (textView2 != null) {
            textView2.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("mHomePageRecentlyUsedCardTitleTv");
            throw null;
        }
    }

    public final void Q6(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        TextView textView = this.f89860m;
        if (textView != null) {
            textView.setText(str);
        } else {
            kotlin.jvm.internal.o.o("mHomePageRecentlyUsedCardTitleTv");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.q6;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.bw1);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f89856f = (WxRecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bw0);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f89857g = (RefreshLoadMoreLayout) viewFindViewById2;
        WxRecyclerView wxRecyclerView = this.f89856f;
        if (wxRecyclerView == null) {
            kotlin.jvm.internal.o.o("mPageRv");
            throw null;
        }
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.card.ui.v3.CardHomePageV3UI.initView.1
            public AnonymousClass1() {
            }

            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new j(CardHomePageV3UI.this);
            }
        }, this.f89863p, false);
        this.f89862o = wxRecyclerAdapter;
        wxRecyclerAdapter.setHasStableIds(true);
        WxRecyclerView wxRecyclerView2 = this.f89856f;
        if (wxRecyclerView2 == null) {
            kotlin.jvm.internal.o.o("mPageRv");
            throw null;
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f89862o;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("mPageAdapter");
            throw null;
        }
        wxRecyclerView2.setAdapter(wxRecyclerAdapter2);
        androidx.recyclerview.widget.i0 i0Var = new androidx.recyclerview.widget.i0(getContext(), 1);
        i0Var.h(getResources().getDrawable(R.drawable.l6));
        WxRecyclerView wxRecyclerView3 = this.f89856f;
        if (wxRecyclerView3 == null) {
            kotlin.jvm.internal.o.o("mPageRv");
            throw null;
        }
        wxRecyclerView3.N(i0Var);
        LayoutInflater layoutInflater = getLayoutInflater();
        WxRecyclerView wxRecyclerView4 = this.f89856f;
        if (wxRecyclerView4 == null) {
            kotlin.jvm.internal.o.o("mPageRv");
            throw null;
        }
        View viewInflate = layoutInflater.inflate(R.layout.q4, (ViewGroup) wxRecyclerView4, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f89858h = viewGroup;
        View viewFindViewById3 = viewGroup.findViewById(R.id.bv7);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f89859i = (ViewGroup) viewFindViewById3;
        ViewGroup viewGroup2 = this.f89858h;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("mHeaderView");
            throw null;
        }
        View viewFindViewById4 = viewGroup2.findViewById(R.id.bv_);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f89860m = (TextView) viewFindViewById4;
        ViewGroup viewGroup3 = this.f89858h;
        if (viewGroup3 == null) {
            kotlin.jvm.internal.o.o("mHeaderView");
            throw null;
        }
        View viewFindViewById5 = viewGroup3.findViewById(R.id.bv9);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f89861n = viewFindViewById5;
        WxRecyclerAdapter wxRecyclerAdapter3 = this.f89862o;
        if (wxRecyclerAdapter3 == null) {
            kotlin.jvm.internal.o.o("mPageAdapter");
            throw null;
        }
        ViewGroup viewGroup4 = this.f89858h;
        if (viewGroup4 == null) {
            kotlin.jvm.internal.o.o("mHeaderView");
            throw null;
        }
        wxRecyclerAdapter3.P(viewGroup4, 2, false);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f89857g;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("mRefreshLayout");
            throw null;
        }
        refreshLoadMoreLayout.setEnableRefresh(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f89857g;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("mRefreshLayout");
            throw null;
        }
        refreshLoadMoreLayout2.setLimitTopRequest(is4.a.b(getContext(), 1200) - ((int) a3.f181960a.getResources().getDimension(R.dimen.bu)));
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f89857g;
        if (refreshLoadMoreLayout3 == null) {
            kotlin.jvm.internal.o.o("mRefreshLayout");
            throw null;
        }
        refreshLoadMoreLayout3.setRefreshTargetY(((int) a3.f181960a.getResources().getDimension(R.dimen.dj)) - is4.a.b(getContext(), 1200));
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.f89857g;
        if (refreshLoadMoreLayout4 == null) {
            kotlin.jvm.internal.o.o("mRefreshLayout");
            throw null;
        }
        refreshLoadMoreLayout4.setDamping(1.85f);
        RefreshLoadMoreLayout refreshLoadMoreLayout5 = this.f89857g;
        if (refreshLoadMoreLayout5 != null) {
            refreshLoadMoreLayout5.setActionCallback(new p(this));
        } else {
            kotlin.jvm.internal.o.o("mRefreshLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4 || i16 == 5) {
            L6(true);
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException, NoSuchAlgorithmException {
        n93 n93Var;
        super.onCreate(bundle);
        initView();
        setMMTitle(R.string.at5);
        setActionbarColor(getResources().getColor(R.color.a));
        hideActionbarLine();
        setBackBtn(new q(this));
        String str = (String) rg0.j1.u().d().m(y2.USERINFO_CARD_HOME_PAGE_V3_STRING_SYNC, "");
        if (str == null || str.length() == 0) {
            n93Var = null;
        } else {
            n93Var = new n93();
            byte[] bytes = str.getBytes(wk5.c.f393262c);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            try {
                n93Var.parseFrom(bytes);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (n93Var != null) {
            this.f89864q = n93Var.f405518g;
            Q6(n93Var.f405522n);
            O6(n93Var.f405517f);
            M6(n93Var.f405520i);
            N6(n93Var.f405521m);
        }
        L6(true);
        ((h4) bv4.n0.c(h4.class)).ng(r5.H);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!this.f89867t) {
            m2.j(this.f89855e, "no data to save snapshot", null);
            return;
        }
        n93 n93Var = new n93();
        kd kdVar = new kd();
        n93Var.BaseResponse = kdVar;
        kdVar.f403045e = new oh5();
        n93Var.f405517f = this.f89869v;
        TextView textView = this.f89860m;
        if (textView == null) {
            kotlin.jvm.internal.o.o("mHomePageRecentlyUsedCardTitleTv");
            throw null;
        }
        n93Var.f405522n = textView.getText().toString();
        n93Var.f405520i = new hr();
        n93Var.f405518g = this.f89864q;
        n93Var.f405521m = this.f89870w;
        Iterator it = this.f89863p.iterator();
        while (it.hasNext()) {
            n93Var.f405520i.f400977d.add(((a) it.next()).a());
        }
        ah0.v.J(null, new jm1.e(n93Var));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f89868u) {
            L6(true);
            this.f89868u = false;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(l.class);
    }
}
