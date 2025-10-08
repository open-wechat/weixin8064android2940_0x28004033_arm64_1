package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import fk2.k2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.a72;
import wq4.o11;
import wq4.u71;
import wq4.v71;
import yt4.e1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiLbsListUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes10.dex */
public class FinderPoiLbsListUI extends MMFinderUI {
    public static final /* synthetic */ int V = 0;
    public WxRecyclerAdapter A;
    public WeButton B;
    public o20.f E;
    public final ru0.e F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f96110J;
    public boolean K;
    public u71 L;
    public u71 M;
    public String N;
    public String P;
    public final List Q;
    public final oh5.g R;
    public final d0 S;
    public final o20.e T;
    public final ru0.c U;

    /* renamed from: q, reason: collision with root package name */
    public o11 f96111q;

    /* renamed from: s, reason: collision with root package name */
    public o11 f96113s;

    /* renamed from: u, reason: collision with root package name */
    public boolean f96115u;

    /* renamed from: v, reason: collision with root package name */
    public l22.e f96116v;

    /* renamed from: w, reason: collision with root package name */
    public Integer f96117w;

    /* renamed from: x, reason: collision with root package name */
    public RefreshLoadMoreLayout f96118x;

    /* renamed from: y, reason: collision with root package name */
    public WxRecyclerView f96119y;

    /* renamed from: z, reason: collision with root package name */
    public WxRecyclerAdapter f96120z;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f96112r = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f96114t = new ArrayList();
    public String C = "";
    public String D = "";

    public FinderPoiLbsListUI() {
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        this.F = ru0.p.d();
        this.N = "";
        this.P = "";
        this.Q = new ArrayList();
        this.R = oh5.h.a(new n(this));
        this.S = new d0(this);
        this.T = new m(this);
        this.U = new a0(this);
    }

    public static final String T6(FinderPoiLbsListUI finderPoiLbsListUI) {
        finderPoiLbsListUI.getClass();
        FinderFeedReportObject finderFeedReportObject = k2.f230403b;
        String sessionId = finderFeedReportObject != null ? finderFeedReportObject.getSessionId() : null;
        return sessionId == null ? "" : sessionId;
    }

    public static /* synthetic */ void X6(FinderPoiLbsListUI finderPoiLbsListUI, String str, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: request");
        }
        if ((i16 & 1) != 0) {
            str = "";
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        finderPoiLbsListUI.W6(str, z16, z17);
    }

    public final boolean U6() {
        return ((Boolean) ((oh5.n) this.R).getValue()).booleanValue();
    }

    public final void V6(l22.e item, String str, boolean z16) {
        u71 u71Var;
        kotlin.jvm.internal.o.g(item, "item");
        Intent intent = new Intent();
        if (item.f295305e != 0) {
            v71 v71Var = item.f295304d;
            intent.putExtra("get_poi_classify_type", v71Var.getInteger(5));
            intent.putExtra("get_poi_address", v71Var.getString(3));
            intent.putExtra("get_poi_classify_id", v71Var.getString(0));
            intent.putExtra("get_poi_name", v71Var.getString(1));
            intent.putExtra("get_city", ph5.n0.M(this.Q, v71Var.getString(0)) ? this.P : this.N);
            intent.putExtra("get_poi_is_search", false);
            intent.putExtra("key_product_id", str);
            intent.putExtra("key_is_multi_store_promotion", z16);
            String string = v71Var.getString(0);
            if ((string == null || string.length() == 0) && (u71Var = this.L) != null) {
                intent.putExtra("get_lat", u71Var.getFloat(1));
                intent.putExtra("get_lng", u71Var.getFloat(0));
            }
        }
        setResult(-1, intent);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W6(java.lang.String r16, boolean r17, boolean r18) {
        /*
            r15 = this;
            r0 = r15
            r12 = r17
            r13 = r18
            r1 = 1
            r2 = 0
            if (r13 == 0) goto L17
            if (r12 == 0) goto Le
            wq4.o11 r3 = r0.f96113s
            goto L10
        Le:
            wq4.o11 r3 = r0.f96111q
        L10:
            if (r3 == 0) goto L17
            com.tencent.mm.protobuf.g r3 = r3.getByteString(r1)
            goto L18
        L17:
            r3 = r2
        L18:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "request keyword="
            r4.<init>(r5)
            r5 = r16
            r4.append(r5)
            java.lang.String r6 = " isSearch="
            r4.append(r6)
            r4.append(r12)
            java.lang.String r6 = " loadMore="
            r4.append(r6)
            r4.append(r13)
            java.lang.String r6 = " lastBuffer:"
            r4.append(r6)
            r4.append(r3)
            java.lang.String r6 = " curLocation="
            r4.append(r6)
            wq4.u71 r6 = r0.L
            if (r6 == 0) goto L4a
            org.json.JSONObject r6 = r6.toJSON()
            goto L4b
        L4a:
            r6 = r2
        L4b:
            r4.append(r6)
            java.lang.String r6 = " materialLocation="
            r4.append(r6)
            wq4.u71 r6 = r0.M
            if (r6 == 0) goto L5c
            org.json.JSONObject r6 = r6.toJSON()
            goto L5d
        L5c:
            r6 = r2
        L5d:
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            java.lang.String r6 = "Finder.FinderPoiLbsListUI"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r4, r2)
            r0.G = r1
            d05.z r1 = d05.z.f207384a
            d05.v r1 = r1.a(r15)
            java.lang.Class<pp2.k9> r2 = pp2.k9.class
            d05.c r1 = r1.c(r2)
            pp2.k9 r1 = (pp2.k9) r1
            com.tencent.mm.plugin.finder.viewmodel.component.jz r1 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r1
            wq4.al2 r10 = r1.J3()
            wq4.u71 r4 = r0.L
            if (r4 == 0) goto Laf
            g32.r0 r14 = new g32.r0
            r2 = 1
            r6 = 0
            androidx.appcompat.app.AppCompatActivity r1 = r15.getContext()
            java.lang.String r7 = "getContext(...)"
            kotlin.jvm.internal.o.f(r1, r7)
            java.lang.String r8 = np2.c.e(r1)
            wq4.u71 r9 = r0.M
            r1 = r14
            r5 = r16
            r7 = r17
            r11 = r18
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            ma5.g r1 = r14.j()
            r1.m(r15)
            com.tencent.mm.plugin.finder.activity.poi.ui.c0 r2 = new com.tencent.mm.plugin.finder.activity.poi.ui.c0
            r2.<init>(r15, r12, r13)
            ah0.v.S(r1, r2)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiLbsListUI.W6(java.lang.String, boolean, boolean):void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dln;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        hideVKB();
        super.onBackPressed();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ru0.e eVar;
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        _hideActionBar();
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderPoiLbsListUI);
        aVar.sd(this, qq1.a.Finder);
        aVar.xd(this, 12, 1, false);
        aVar.Rd(this, getClass().getSimpleName());
        aVar.da(this, new b0(this));
        a72 a72Var = new a72();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_location");
        if (byteArrayExtra == null) {
            a72Var = null;
        } else {
            try {
                a72Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (a72Var != null) {
            String string = a72Var.getString(3);
            if (!(string == null || string.length() == 0)) {
                String string2 = a72Var.getString(2);
                int i16 = string2 == null || string2.length() == 0 ? 3 : 1;
                v71 v71Var = new v71();
                v71Var.set(0, a72Var.getString(5));
                v71Var.set(1, a72Var.getString(3));
                v71Var.set(3, a72Var.getString(4));
                this.f96116v = new l22.e(v71Var, i16, false, null, null, null, false, 124, null);
            }
        }
        a72 a72Var2 = new a72();
        byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("key_material_location");
        if (byteArrayExtra2 == null) {
            a72Var2 = null;
        } else {
            try {
                a72Var2.parseFrom(byteArrayExtra2);
            } catch (Exception e17) {
                m2.m("safeParser", "", e17);
            }
        }
        if (a72Var2 != null) {
            u71 u71Var = new u71();
            u71Var.set(0, Float.valueOf(a72Var2.getFloat(0)));
            u71Var.set(1, Float.valueOf(a72Var2.getFloat(1)));
            u71Var.set(3, a72Var2.getString(4));
            u71Var.set(5, Integer.valueOf(a72Var2.getInteger(10)));
            this.M = u71Var;
        }
        this.E = ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).aa();
        v71 v71Var2 = new v71();
        v71Var2.set(1, this.D);
        l22.e eVar2 = new l22.e(v71Var2, 2, U6(), null, null, null, false, 120, null);
        ArrayList arrayList = this.f96112r;
        arrayList.add(eVar2);
        this.f96114t.add(eVar2);
        v71 v71Var3 = new v71();
        v71Var3.set(1, getContext().getResources().getString(R.string.dbe));
        arrayList.add(new l22.e(v71Var3, 0, false, null, null, null, false, 124, null));
        if (!((e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ma(yt4.h0.LOCAION, new t(this)) && (eVar = this.F) != null) {
            ((ru0.p) eVar).j(this.U, true, false, false);
        }
        this.H = false;
        TextView textView = (TextView) findViewById(R.id.qvz);
        if (textView != null) {
            vc4.c.f380935a.f(textView);
            textView.setOnClickListener(new u(this));
            j42.o0.e(textView, "poi_store_choose_cancel", 8, 0, false, true, null, new v(this), 44, null);
        }
        TextView textView2 = (TextView) findViewById(R.id.f42667qw1);
        if (textView2 != null) {
            vc4.c.f380935a.f(textView2);
            sj.a(textView2);
            if (U6()) {
                textView2.setText(getContext().getResources().getString(R.string.f47862m14));
            } else {
                textView2.setText(getContext().getResources().getString(R.string.cyk));
            }
        }
        WeButton weButton = (WeButton) findViewById(R.id.f42666qw0);
        if (weButton != null) {
            this.B = weButton;
            weButton.setEnabled(this.f96116v != null);
            weButton.setOnClickListener(new w(this));
            j42.o0.e(weButton, "poi_store_choose_finish", 8, 0, false, true, null, new x(this), 44, null);
        }
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.qvs);
        this.f96119y = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.N(new o());
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.Q(1);
            wxRecyclerView.setLayoutManager(linearLayoutManager);
            s sVar = new s(arrayList, this, new FinderPoiLbsListUI$buildItemCoverts$1(this));
            sVar.f20417p = new p(this);
            sVar.f20416o = new r(arrayList, this);
            this.f96120z = sVar;
            wxRecyclerView.setAdapter(sVar);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) getContext().findViewById(R.id.m6e);
        this.f96118x = refreshLoadMoreLayout;
        if (refreshLoadMoreLayout != null) {
            refreshLoadMoreLayout.setEnablePullDownHeader(false);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f96118x;
        if (refreshLoadMoreLayout2 != null) {
            View viewInflate = ad.b(getContext()).inflate(R.layout.bs5, (ViewGroup) null);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            refreshLoadMoreLayout2.setLoadMoreFooter(viewInflate);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f96118x;
        if (refreshLoadMoreLayout3 == null) {
            return;
        }
        refreshLoadMoreLayout3.setActionCallback(new y(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        List list;
        super.onDestroy();
        o20.f fVar = this.E;
        if (fVar != null) {
            ((ru0.g) fVar).c(this.T);
        }
        this.E = null;
        this.H = true;
        this.f96116v = null;
        ru0.e eVar = this.F;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.U);
        }
        this.f96120z = null;
        this.A = null;
        WxRecyclerView wxRecyclerView = this.f96119y;
        if (wxRecyclerView != null && (list = wxRecyclerView.A1) != null) {
            ((ArrayList) list).clear();
        }
        this.f96119y = null;
        this.f96112r.clear();
        this.f96114t.clear();
    }
}
