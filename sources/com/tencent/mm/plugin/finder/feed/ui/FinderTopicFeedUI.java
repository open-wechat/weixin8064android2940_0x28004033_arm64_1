package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.c00;
import com.tencent.mm.plugin.finder.feed.i00;
import com.tencent.mm.plugin.finder.feed.lz;
import com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.bb2;
import wq4.d51;
import wq4.hm2;
import wq4.sr2;
import wq4.vb5;
import wq4.vr2;
import wq4.xx4;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderTopicFeedUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/plugin/finder/feed/lz;", "<init>", "()V", "com/tencent/mm/plugin/finder/feed/ui/zk", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderTopicFeedUI extends MMFinderUI implements lz {
    public static final ConcurrentHashMap F = new ConcurrentHashMap();
    public TextView A;
    public long B;
    public long C;
    public float E;

    /* renamed from: r, reason: collision with root package name */
    public c00 f103834r;

    /* renamed from: s, reason: collision with root package name */
    public i00 f103835s;

    /* renamed from: t, reason: collision with root package name */
    public FinderTopicFeedLoader f103836t;

    /* renamed from: u, reason: collision with root package name */
    public hm2 f103837u;

    /* renamed from: v, reason: collision with root package name */
    public d51 f103838v;

    /* renamed from: w, reason: collision with root package name */
    public int f103839w;

    /* renamed from: x, reason: collision with root package name */
    public RelativeLayout f103840x;

    /* renamed from: y, reason: collision with root package name */
    public WeImageView f103841y;

    /* renamed from: z, reason: collision with root package name */
    public WeImageView f103842z;

    /* renamed from: q, reason: collision with root package name */
    public final String f103833q = "Finder.FinderTopicFeedUI";
    public final dl D = new dl();

    public static final String T6(FinderTopicFeedUI finderTopicFeedUI) {
        c00 c00Var = finderTopicFeedUI.f103834r;
        if (c00Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        sr2 sr2Var = c00Var.f100577t;
        if (sr2Var == null) {
            return c00Var.f100572o;
        }
        if (((bb2) sr2Var.getCustom(1)) != null) {
            bb2 bb2Var = (bb2) sr2Var.getCustom(1);
            return String.valueOf(bb2Var != null ? bb2Var.getString(2) : null);
        }
        AppCompatActivity context = finderTopicFeedUI.getContext();
        Object[] objArr = new Object[1];
        FinderContact finderContact = (FinderContact) sr2Var.getCustom(0);
        objArr[0] = finderContact != null ? finderContact.getNickname() : null;
        String string = context.getString(R.string.cxs, objArr);
        kotlin.jvm.internal.o.d(string);
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean U6(com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI r5) {
        /*
            com.tencent.mm.plugin.finder.feed.c00 r0 = r5.f103834r
            r1 = 0
            java.lang.String r2 = "presenter"
            if (r0 == 0) goto L4f
            java.lang.String r0 = r0.f100572o
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L24
            com.tencent.mm.plugin.finder.feed.c00 r0 = r5.f103834r
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.v()
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 == 0) goto L1e
            goto L24
        L1e:
            r0 = 0
            goto L25
        L20:
            kotlin.jvm.internal.o.o(r2)
            throw r1
        L24:
            r0 = 1
        L25:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "notShare "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r4 = ", "
            r3.append(r4)
            com.tencent.mm.plugin.finder.feed.c00 r4 = r5.f103834r
            if (r4 == 0) goto L4b
            java.lang.String r2 = r4.f100572o
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r5 = r5.f103833q
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r1)
            return r0
        L4b:
            kotlin.jvm.internal.o.o(r2)
            throw r1
        L4f:
            kotlin.jvm.internal.o.o(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI.U6(com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI):boolean");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        int intExtra = getIntent().getIntExtra("key_topic_type", 1);
        if (intExtra == 1) {
            return 22;
        }
        if (intExtra != 4) {
            return intExtra != 5 ? 26 : 64;
        }
        return 49;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 3;
    }

    public void V6(vr2 vr2Var) {
        String string;
        if (vr2Var == null || (string = vr2Var.getString(18)) == null) {
            string = "";
        }
        if (string.length() > 0) {
            W6();
            AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.f39970a25);
            zk zkVar = new zk(this);
            kotlin.jvm.internal.o.d(appBarLayout);
            zkVar.a(appBarLayout, 0);
            appBarLayout.a(zkVar);
            ImageView imageView = (ImageView) getContext().findViewById(R.id.cl7);
            RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) getContext().findViewById(R.id.m6e);
            RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) getContext().findViewById(R.id.cje);
            refreshLoadMoreLayout.setSuperNestedScroll(true);
            float dimension = getContext().getResources().getDimension(R.dimen.f36490c9);
            roundedCornerFrameLayout.b(dimension, dimension, 0.0f, 0.0f);
            ViewGroup.LayoutParams layoutParams = roundedCornerFrameLayout.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((androidx.coordinatorlayout.widget.c) layoutParams)).topMargin = -((int) dimension);
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            layoutParams2.height = getContext().getResources().getDimensionPixelSize(R.dimen.f37310zj);
            imageView.setLayoutParams(layoutParams2);
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.f().b(new oe2.z3(string, f40.f119621e), p1Var.h(oe2.o1.f319025d)).c(imageView);
        }
    }

    public final void W6() {
        RelativeLayout relativeLayout = this.f103840x;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(getResources().getColor(R.color.a9e));
        }
        WeImageView weImageView = this.f103842z;
        if (weImageView != null) {
            weImageView.setIconColor(getResources().getColor(R.color.BW_BG_100));
        }
        WeImageView weImageView2 = this.f103841y;
        if (weImageView2 != null) {
            weImageView2.setIconColor(getResources().getColor(R.color.BW_BG_100));
        }
        TextView textView = this.A;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(R.color.BW_BG_100));
        }
    }

    public final void X6() {
        getController().O0(com.tencent.mm.ui.oj.C());
        getController().W0(this, getResources().getColor(R.color.a9e));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b_m;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    /* renamed from: isHideStatusBar */
    public boolean getL() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        Throwable th6;
        List list;
        String string;
        super.onCreate(bundle);
        overridePendingTransition(R.anim.f34733ea, R.anim.f34573p);
        F.clear();
        int intExtra = getIntent().getIntExtra("key_topic_type", 1);
        int intExtra2 = getIntent().getIntExtra("key_topic_extra_type", 1);
        String stringExtra = getIntent().getStringExtra("key_topic_title");
        String str = stringExtra == null ? "" : stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KEY_FOLLOW_ID");
        this.C = getIntent().getLongExtra("KEY_TOPIC_ID", 0L);
        long longExtra = getIntent().getLongExtra("key_ref_object_id", 0L);
        getIntent().getStringExtra("KEY_TOPIC_NONCE_ID");
        String stringExtra3 = getIntent().getStringExtra("key_by_pass_info");
        this.f103839w = getIntent().getIntExtra("KEY_TAB_TYPE", 0);
        com.tencent.mm.sdk.platformtools.m2.j(this.f103833q, "type:" + intExtra + ", topicName:" + str + " topicId:" + this.C, null);
        this.f103840x = (RelativeLayout) findViewById(R.id.co8);
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        getWindow().setStatusBarColor(0);
        com.tencent.mm.ui.t0.a(this, false);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        int iH = com.tencent.mm.ui.nk.h(this);
        RelativeLayout relativeLayout = this.f103840x;
        if (relativeLayout != null) {
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            layoutParams.height += iH;
            relativeLayout.setLayoutParams(layoutParams);
            relativeLayout.setPadding(0, iH, 0, 0);
        }
        ImageView imageView = (ImageView) getContext().findViewById(R.id.cl7);
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        layoutParams2.height += iH;
        imageView.setLayoutParams(layoutParams2);
        X6();
        ((LinearLayout) findViewById(R.id.backBtn)).setOnClickListener(new al(this));
        this.f103841y = (WeImageView) findViewById(R.id.aa7);
        this.f103842z = (WeImageView) findViewById(R.id.jqi);
        this.A = (TextView) findViewById(R.id.f39287hd);
        WeImageView weImageView = this.f103841y;
        if (weImageView != null) {
            weImageView.setIconColor(getResources().getColor(R.color.f35552f5));
        }
        WeImageView weImageView2 = this.f103842z;
        if (weImageView2 != null) {
            weImageView2.setIconColor(getResources().getColor(R.color.f35552f5));
        }
        TextView textView = this.A;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(R.color.f35552f5));
        }
        hm2 hm2Var = new hm2();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_SECTION_INFO");
        if (byteArrayExtra == null) {
            hm2Var = null;
        } else {
            try {
                hm2Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        this.f103837u = hm2Var;
        d51 d51Var = new d51();
        byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("KEY_TOPIC_RSP");
        if (byteArrayExtra2 == null) {
            d51Var = null;
        } else {
            try {
                d51Var.parseFrom(byteArrayExtra2);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
            }
        }
        this.f103838v = d51Var;
        FinderTopicFeedLoader finderTopicFeedLoader = new FinderTopicFeedLoader(intExtra, str, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3(), stringExtra3, 0, 16, null);
        finderTopicFeedLoader.initFromCache(getIntent());
        finderTopicFeedLoader.f101808r = stringExtra2;
        finderTopicFeedLoader.setInitDone(new bl(this, longExtra, str));
        this.f103836t = finderTopicFeedLoader;
        int a16 = getA();
        FinderTopicFeedLoader finderTopicFeedLoader2 = this.f103836t;
        if (finderTopicFeedLoader2 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        c00 c00Var = new c00(this, 2, a16, finderTopicFeedLoader2);
        c00Var.f100571n = this.C;
        c00Var.f100572o = str;
        c00Var.f100570m = intExtra;
        this.f103834r = c00Var;
        c00Var.f100573p = this.f103839w;
        String str2 = str;
        i00 i00Var = new i00(this, 2, getA(), false, false, this, 24, null);
        i00Var.G = str2;
        i00Var.E = intExtra;
        i00Var.F = intExtra2;
        i00Var.H = stringExtra2;
        i00Var.f101101J = this.C;
        this.f103835s = i00Var;
        c00 c00Var2 = this.f103834r;
        if (c00Var2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        i00Var.N(c00Var2);
        i00 i00Var2 = this.f103835s;
        if (i00Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        i00Var2.P = this.f103838v == null;
        c00 c00Var3 = this.f103834r;
        if (c00Var3 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        if (i00Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        c00Var3.n(i00Var2);
        d51 d51Var2 = this.f103838v;
        if (d51Var2 != null) {
            c00 c00Var4 = this.f103834r;
            if (c00Var4 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            hm2 hm2Var2 = this.f103837u;
            th6 = null;
            com.tencent.mm.plugin.finder.feed.model.g9 g9Var = new com.tencent.mm.plugin.finder.feed.model.g9(0, 0, null, null);
            BaseFeedLoader baseFeedLoader = c00Var4.f103191e;
            com.tencent.mm.plugin.finder.feed.model.s9 cache = baseFeedLoader.getCache();
            g9Var.setLastBuffer(cache != null ? cache.f102467b : null);
            g9Var.f102028b = d51Var2.getLong(4);
            com.tencent.mm.plugin.finder.feed.model.s9 cache2 = baseFeedLoader.getCache();
            if (cache2 == null || (list = cache2.f102466a) == null) {
                list = ph5.p0.f327427d;
            }
            g9Var.setIncrementList(j42.a0.d(list, BaseFinderFeed.class));
            g9Var.setHasMore(true);
            g9Var.f102029c = (vb5) d51Var2.getCustom(7);
            g9Var.setPullType(1);
            xx4 xx4Var = (xx4) d51Var2.getCustom(8);
            if (xx4Var == null || (string = xx4Var.getString(0)) == null) {
                string = "";
            }
            g9Var.f102030d = string;
            ((FinderTopicFeedLoader) baseFeedLoader).f101806p = hm2Var2;
            baseFeedLoader.onFetchDone(g9Var);
        } else {
            th6 = null;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this, 0, false);
        i1Var.f198461i = new el(this);
        i1Var.f198469q = new fl(this);
        c00 c00Var5 = this.f103834r;
        if (c00Var5 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw th6;
        }
        if (c00Var5.f100570m == 4) {
            i1Var.f198463m = new gl(this);
            i1Var.f198475t = new hl(this);
        }
        i1Var.f198453d = il.f104415d;
        ((LinearLayout) findViewById(R.id.jqg)).setOnClickListener(new jl(i1Var));
        int intExtra3 = getIntent().getIntExtra("key_report_scene", 0);
        if (intExtra3 != 0) {
            String stringExtra4 = getIntent().getStringExtra("key_from_user");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ad(intExtra3, stringExtra4, str2, intExtra);
            if (getIntent().getIntExtra("key_topic_type", 1) == 4) {
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                fk2.f3 f3Var = (fk2.f3) mVarC;
                long longExtra2 = getIntent().getLongExtra("key_ref_object_id", 0L);
                AppCompatActivity context = getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                f3Var.dd(longExtra2, intExtra3, 4L, stringExtra4, 0, (com.tencent.mm.plugin.appbrand.jsapi.wb.CTRL_INDEX & 32) != 0 ? 0 : 2, (com.tencent.mm.plugin.appbrand.jsapi.wb.CTRL_INDEX & 64) != 0 ? null : null, (com.tencent.mm.plugin.appbrand.jsapi.wb.CTRL_INDEX & 128) != 0 ? null : ((jz) d05.z.f207384a.a(context).a(jz.class)).f126832o, (com.tencent.mm.plugin.appbrand.jsapi.wb.CTRL_INDEX & 256) != 0 ? 0 : 0, (com.tencent.mm.plugin.appbrand.jsapi.wb.CTRL_INDEX & 512) != 0 ? 0L : 0L, (com.tencent.mm.plugin.appbrand.jsapi.wb.CTRL_INDEX & 1024) != 0 ? null : null);
            }
        }
        i00 i00Var3 = this.f103835s;
        if (i00Var3 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw th6;
        }
        i00Var3.getRecyclerView().f(this.D);
        long j16 = this.C;
        gu guVar = (gu) d05.z.f207384a.a(this).a(gu.class);
        guVar.C3("feedid", ah0.v.t(longExtra));
        guVar.C3("topicid", ah0.v.t(j16));
        guVar.C3("topicname", str2);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderTopicFeedUI);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).sd(this, qq1.a.Finder);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, "FinderTopicFeedUI");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, x61.r0.CTRL_INDEX, 24184);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new cl(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        c00 c00Var = this.f103834r;
        if (c00Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        c00Var.onDetach();
        F.clear();
        i00 i00Var = this.f103835s;
        if (i00Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        i00Var.getRecyclerView().U0(this.D);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.K3((pp2.qa) mVarC, null, yc2.u1.f434586f, "26", yc2.w.f434644f, 0, 0L, 0, 112, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws JSONException {
        super.onResume();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.K3((pp2.qa) mVarC, null, yc2.u1.f434586f, "26", yc2.w.f434643e, 0, 0L, 0, 112, null);
        c00 c00Var = this.f103834r;
        if (c00Var != null) {
            c00Var.s();
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }
}
