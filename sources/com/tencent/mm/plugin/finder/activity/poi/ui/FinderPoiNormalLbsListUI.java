package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import fk2.k2;
import g32.c1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.a72;
import wq4.o71;
import wq4.r71;
import wq4.u71;
import wq4.v71;
import yt4.e1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiNormalLbsListUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "com/tencent/mm/plugin/finder/activity/poi/ui/e0", "com/tencent/mm/plugin/finder/activity/poi/ui/f0", "com/tencent/mm/plugin/finder/activity/poi/ui/g0", "com/tencent/mm/plugin/finder/activity/poi/ui/h0", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes10.dex */
public class FinderPoiNormalLbsListUI extends MMFinderUI {
    public static final /* synthetic */ int P = 0;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public u71 F;
    public final oh5.g G;
    public g0 H;
    public h0 I;

    /* renamed from: J */
    public final f0 f96121J;
    public boolean K;
    public final a1 L;
    public final o20.e M;
    public final ru0.c N;

    /* renamed from: q */
    public boolean f96122q;

    /* renamed from: r */
    public l22.e f96123r;

    /* renamed from: t */
    public RefreshLoadMoreLayout f96125t;

    /* renamed from: u */
    public WxRecyclerView f96126u;

    /* renamed from: v */
    public WeButton f96127v;

    /* renamed from: y */
    public o20.f f96130y;

    /* renamed from: z */
    public final ru0.e f96131z;

    /* renamed from: s */
    public int f96124s = -1;

    /* renamed from: w */
    public String f96128w = "";

    /* renamed from: x */
    public String f96129x = "";

    public FinderPoiNormalLbsListUI() {
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        this.f96131z = ru0.p.d();
        this.G = oh5.h.a(new k0(this));
        this.H = g0.f96155d;
        this.I = h0.f96161f;
        this.f96121J = new f0();
        this.L = new a1(this);
        this.M = new i0(this);
        this.N = new y0(this);
    }

    public static final String T6(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI) {
        finderPoiNormalLbsListUI.getClass();
        FinderFeedReportObject finderFeedReportObject = k2.f230403b;
        String sessionId = finderFeedReportObject != null ? finderFeedReportObject.getSessionId() : null;
        return sessionId == null ? "" : sessionId;
    }

    public static final void U6(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI, boolean z16) {
        View f200111x;
        View f200111x2;
        if (z16) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = finderPoiNormalLbsListUI.f96125t;
            if (refreshLoadMoreLayout == null || (f200111x2 = refreshLoadMoreLayout.getF200111x()) == null) {
                return;
            }
            TextView textView = (TextView) f200111x2.findViewById(R.id.ili);
            if (textView != null) {
                textView.setText(R.string.el1);
            }
            TextView textView2 = (TextView) f200111x2.findViewById(R.id.ili);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            View viewFindViewById = f200111x2.findViewById(R.id.ilg);
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiNormalLbsListUI", "setFooter", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiNormalLbsListUI", "setFooter", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = finderPoiNormalLbsListUI.f96125t;
        if (refreshLoadMoreLayout2 == null || (f200111x = refreshLoadMoreLayout2.getF200111x()) == null) {
            return;
        }
        TextView textView3 = (TextView) f200111x.findViewById(R.id.ili);
        if (textView3 != null) {
            textView3.setText(R.string.el3);
        }
        TextView textView4 = (TextView) f200111x.findViewById(R.id.ili);
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        View viewFindViewById2 = f200111x.findViewById(R.id.ilg);
        if (viewFindViewById2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiNormalLbsListUI", "setFooter", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiNormalLbsListUI", "setFooter", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [g32.b1] */
    /* JADX WARN: Type inference failed for: r5v4, types: [wq4.u71] */
    /* JADX WARN: Type inference failed for: r6v2, types: [wq4.u71] */
    public static void f7(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI, String str, boolean z16, boolean z17, boolean z18, h0 h0Var, int i16, int i17, Object obj) {
        u71 u71Var;
        com.tencent.mm.protobuf.g byteString;
        com.tencent.mm.protobuf.g byteString2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: request");
        }
        String keyword = (i17 & 1) != 0 ? "" : str;
        boolean z19 = (i17 & 2) != 0 ? false : z16;
        boolean z26 = (i17 & 4) != 0 ? false : z17;
        boolean z27 = (i17 & 8) != 0 ? false : z18;
        h0 streamType = (i17 & 16) != 0 ? h0.f96161f : h0Var;
        int i18 = (i17 & 32) != 0 ? 0 : i16;
        finderPoiNormalLbsListUI.getClass();
        kotlin.jvm.internal.o.g(keyword, "keyword");
        kotlin.jvm.internal.o.g(streamType, "streamType");
        finderPoiNormalLbsListUI.A = true;
        finderPoiNormalLbsListUI.g7(streamType);
        f0 f0Var = finderPoiNormalLbsListUI.f96121J;
        e0 e0Var = z19 ? f0Var.f96149d : f0Var.f96148c;
        if (streamType == h0.f96159d || streamType == h0.f96161f) {
            u71Var = finderPoiNormalLbsListUI.F;
            r71 r71Var = e0Var.f96143a;
            byteString = r71Var != null ? r71Var.getByteString(1) : null;
        } else {
            u71Var = null;
            byteString = null;
        }
        if (streamType == h0.f96160e || streamType == h0.f96161f) {
            ?? r66 = f0Var.f96152g;
            r71 r71Var2 = e0Var.f96144b;
            gVar = r66;
            byteString2 = r71Var2 != null ? r71Var2.getByteString(1) : null;
        } else {
            byteString2 = null;
        }
        c1.f235388t.b(finderPoiNormalLbsListUI, keyword, u71Var, byteString, gVar, byteString2, z27, i18, new z0(finderPoiNormalLbsListUI, e0Var, z19, z26, z27, streamType));
    }

    public final ArrayList V6(List list, String str) {
        List<v71> arrayList;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (X6()) {
            arrayList = list;
        } else {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((v71) obj).getInteger(5) == 0) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (v71 v71Var : arrayList) {
            int i16 = 3;
            if (((o71) v71Var.getCustom(6)) != null) {
                o71 o71Var = (o71) v71Var.getCustom(6);
                i16 = o71Var != null && o71Var.getInteger(1) == 3 ? 8 : 4;
            } else {
                String string = v71Var.getString(0);
                if (!(string == null || string.length() == 0)) {
                    i16 = 1;
                }
            }
            arrayList3.add(new l22.e(v71Var, i16, false, str, this.f96129x, null, false, 100, null));
        }
        arrayList2.addAll(arrayList3);
        return arrayList2;
    }

    /* renamed from: W6, reason: from getter */
    public h0 getI() {
        return this.I;
    }

    public final boolean X6() {
        return ((Boolean) ((oh5.n) this.G).getValue()).booleanValue();
    }

    public h0 Y6() {
        return h0.f96159d;
    }

    public String Z6() throws Resources.NotFoundException {
        if (X6()) {
            String string = getContext().getResources().getString(R.string.m14);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        String string2 = getContext().getResources().getString(R.string.cyk);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }

    public h0 a7() {
        return h0.f96161f;
    }

    public l22.e b7() {
        v71 v71Var = new v71();
        v71Var.set(1, getContext().getResources().getString(R.string.dbe));
        return new l22.e(v71Var, 0, false, null, null, null, false, 124, null);
    }

    public void c7() {
        a72 a72Var = new a72();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_location");
        a72 a72Var2 = null;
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
                this.f96123r = new l22.e(v71Var, i16, false, a72Var.getString(2), null, null, false, 116, null);
            }
        }
        a72 a72Var3 = new a72();
        byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("key_material_location");
        if (byteArrayExtra2 != null) {
            try {
                a72Var3.parseFrom(byteArrayExtra2);
                a72Var2 = a72Var3;
            } catch (Exception e17) {
                m2.m("safeParser", "", e17);
            }
        }
        f0 f0Var = this.f96121J;
        if (a72Var2 != null) {
            u71 u71Var = new u71();
            u71Var.set(0, Float.valueOf(a72Var2.getFloat(0)));
            u71Var.set(1, Float.valueOf(a72Var2.getFloat(1)));
            u71Var.set(3, a72Var2.getString(4));
            u71Var.set(5, Integer.valueOf(a72Var2.getInteger(10)));
            f0Var.f96152g = u71Var;
        }
        this.f96130y = ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).aa();
        v71 v71Var2 = new v71();
        v71Var2.set(1, this.f96129x);
        l22.e eVar = new l22.e(v71Var2, 2, X6(), null, null, null, false, 120, null);
        f0Var.getClass();
        f0Var.f96146a.add(eVar);
        f0Var.f96147b.add(eVar);
        l22.e eVarB7 = b7();
        if (eVarB7 != null) {
            f0Var.f96146a.add(eVarB7);
        }
        this.B = false;
        Intent intent = getIntent();
        g0 g0Var = g0.f96155d;
        this.H = ((g0[]) g0.f96157f.toArray(new g0[0]))[intent.getIntExtra("key_page_type_ordinal", 0)];
        this.K = getIntent().getBooleanExtra("key_is_from_media", false);
    }

    public void d7() {
        TextView textView = (TextView) findViewById(R.id.qvz);
        if (textView != null) {
            vc4.c.f380935a.f(textView);
            textView.setOnClickListener(new r0(this));
            j42.o0.e(textView, "poi_store_choose_cancel", 8, 0, false, false, null, new s0(this), 60, null);
        }
        TextView textView2 = (TextView) findViewById(R.id.qw1);
        if (textView2 != null) {
            vc4.c.f380935a.f(textView2);
            sj.a(textView2);
            textView2.setText(Z6());
        }
        WeButton weButton = (WeButton) findViewById(R.id.qw0);
        if (weButton != null) {
            this.f96127v = weButton;
            weButton.setEnabled(this.f96123r != null);
            weButton.setOnClickListener(new t0(this));
            j42.o0.e(weButton, "poi_store_choose_finish", 8, 0, false, false, null, new u0(this), 60, null);
        }
        v0 v0Var = new v0(this);
        f0 f0Var = this.f96121J;
        f0Var.getClass();
        f0Var.f96150e = (WxRecyclerAdapter) v0Var.invoke(f0Var.f96146a);
        f0Var.f96151f = (WxRecyclerAdapter) v0Var.invoke(f0Var.f96147b);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.qvs);
        this.f96126u = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.N(new l0());
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.Q(1);
            wxRecyclerView.setLayoutManager(linearLayoutManager);
            wxRecyclerView.setAdapter(f0Var.f96150e);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) getContext().findViewById(R.id.m6e);
        this.f96125t = refreshLoadMoreLayout;
        if (refreshLoadMoreLayout != null) {
            refreshLoadMoreLayout.setEnablePullDownHeader(false);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f96125t;
        if (refreshLoadMoreLayout2 != null) {
            View viewInflate = ad.b(getContext()).inflate(R.layout.bs5, (ViewGroup) null);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            refreshLoadMoreLayout2.setLoadMoreFooter(viewInflate);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f96125t;
        if (refreshLoadMoreLayout3 == null) {
            return;
        }
        refreshLoadMoreLayout3.setActionCallback(new w0(this));
    }

    public final void e7(l22.e eVar, String str, boolean z16) {
        u71 u71Var;
        Intent intent = new Intent();
        if (eVar.f295305e != 0) {
            v71 v71Var = eVar.f295304d;
            intent.putExtra("get_poi_classify_type", v71Var.getInteger(5));
            intent.putExtra("get_poi_address", v71Var.getString(3));
            intent.putExtra("get_poi_classify_id", v71Var.getString(0));
            intent.putExtra("get_poi_name", v71Var.getString(1));
            intent.putExtra("get_city", eVar.f295307g);
            intent.putExtra("get_poi_is_search", false);
            intent.putExtra("key_product_id", str);
            intent.putExtra("key_is_multi_store_promotion", z16);
            String string = v71Var.getString(0);
            if ((string == null || string.length() == 0) && (u71Var = this.F) != null) {
                intent.putExtra("get_lat", u71Var.getFloat(1));
                intent.putExtra("get_lng", u71Var.getFloat(0));
            }
        }
        setResult(-1, intent);
        finish();
    }

    public void g7(h0 h0Var) {
        kotlin.jvm.internal.o.g(h0Var, "<set-?>");
        this.I = h0Var;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dln;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        ArrayList parcelableArrayListExtra;
        GalleryItem$MediaItem galleryItem$MediaItem;
        String str;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 10001) {
            if (intent == null || (parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_select_mix_media_list")) == null || (galleryItem$MediaItem = (GalleryItem$MediaItem) ph5.n0.X(parcelableArrayListExtra)) == null || (str = galleryItem$MediaItem.f130043d) == null) {
                return;
            }
            boolean z16 = galleryItem$MediaItem.getType() == 2;
            Intent intent2 = new Intent();
            g0 g0Var = g0.f96155d;
            intent2.putExtra("key_page_type_ordinal", 1);
            intent2.putExtra("key_media_path", str);
            intent2.putExtra("key_is_video", z16);
            intent2.putExtra("key_media_item", galleryItem$MediaItem);
            j15.c cVar = new j15.c();
            cVar.f276078a.f276079a = this;
            cVar.d(intent2);
            cVar.a("com.tencent.mm.plugin.finder.activity.poi.ui.FInderPoiMediaLbsListUI");
            cVar.g(10002);
            return;
        }
        if (i16 == 10002 && i17 == -1) {
            Intent intent3 = new Intent();
            ah0.v.g(intent3, intent, "get_poi_classify_type", 0);
            ah0.v.k(intent3, intent, "get_poi_address");
            ah0.v.k(intent3, intent, "get_poi_classify_id");
            ah0.v.k(intent3, intent, "get_poi_name");
            ah0.v.k(intent3, intent, "get_city");
            ah0.v.k(intent3, intent, "key_product_id");
            ah0.v.d(intent3, intent, "get_poi_is_search", false);
            ah0.v.d(intent3, intent, "key_is_multi_store_promotion", false);
            ah0.v.f(intent3, intent, "get_lat", 0.0f, 4, null);
            ah0.v.f(intent3, intent, "get_lng", 0.0f, 4, null);
            String stringExtra = intent != null ? intent.getStringExtra("get_poi_name") : null;
            intent3.putExtra("key_is_from_media", !(stringExtra == null || stringExtra.length() == 0));
            setResult(-1, intent3);
            finish();
        }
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
        aVar.da(this, new q0(this));
        c7();
        d7();
        if (!(this instanceof FInderPoiMediaLbsListUI)) {
            if (((e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ma(yt4.h0.LOCAION, new j0(this)) || (eVar = this.f96131z) == null) {
                return;
            }
            ((ru0.p) eVar).j(this.N, true, false, false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        List list;
        super.onDestroy();
        o20.f fVar = this.f96130y;
        if (fVar != null) {
            ((ru0.g) fVar).c(this.M);
        }
        this.f96130y = null;
        this.B = true;
        this.f96123r = null;
        ru0.e eVar = this.f96131z;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.N);
        }
        WxRecyclerView wxRecyclerView = this.f96126u;
        if (wxRecyclerView != null && (list = wxRecyclerView.A1) != null) {
            ((ArrayList) list).clear();
        }
        this.f96126u = null;
        f0 f0Var = this.f96121J;
        f0Var.f96150e = null;
        f0Var.f96151f = null;
        f0Var.f96146a.clear();
        f0Var.f96147b.clear();
    }
}
