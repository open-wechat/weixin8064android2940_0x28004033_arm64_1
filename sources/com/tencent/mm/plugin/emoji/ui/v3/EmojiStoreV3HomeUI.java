package com.tencent.mm.plugin.emoji.ui.v3;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.b;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import bv4.n0;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment;
import com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2PersonFragment;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.zero.a;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.base.CustomViewPager;
import com.tencent.mm.ui.oj;
import di5.l;
import ea.i;
import eo4.e;
import i60.m;
import j60.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ku1.b0;
import ku1.c0;
import ku1.d0;
import ku1.e0;
import ku1.u;
import ku1.v;
import ku1.w;
import ku1.y;
import ku1.z;
import l44.a0;
import rg0.j1;
import s65.x;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "EmojiStoreEmptyFragment", "ku1/v", "ku1/w", "ku1/x", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class EmojiStoreV3HomeUI extends MMActivity {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f92923w = 0;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f92924e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f92925f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f92926g;

    /* renamed from: i, reason: collision with root package name */
    public int f92928i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f92929m;

    /* renamed from: o, reason: collision with root package name */
    public TabLayout f92931o;

    /* renamed from: p, reason: collision with root package name */
    public CustomViewPager f92932p;

    /* renamed from: q, reason: collision with root package name */
    public List f92933q;

    /* renamed from: r, reason: collision with root package name */
    public u f92934r;

    /* renamed from: t, reason: collision with root package name */
    public w f92936t;

    /* renamed from: h, reason: collision with root package name */
    public int f92927h = -1;

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f92930n = new HashMap();

    /* renamed from: s, reason: collision with root package name */
    public boolean f92935s = true;

    /* renamed from: u, reason: collision with root package name */
    public final l f92937u = new z(this);

    /* renamed from: v, reason: collision with root package name */
    public final ViewPager.OnPageChangeListener f92938v = new e0(this);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI$EmojiStoreEmptyFragment;", "Lcom/tencent/mm/ui/MMFragment;", "<init>", "()V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
    public static final class EmojiStoreEmptyFragment extends MMFragment {
        @Override // com.tencent.mm.ui.MMFragment
        public int getLayoutId() {
            return -1;
        }
    }

    public final MMFragment K6(int i16) {
        MMFragment emojiStoreEmptyFragment;
        if (i16 == 0) {
            Fragment fragmentInstantiate = Fragment.instantiate(this, EmojiStoreV3HomeMainFragment.class.getName(), null);
            o.e(fragmentInstantiate, "null cannot be cast to non-null type com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeBaseFragment");
            emojiStoreEmptyFragment = (EmojiStoreV3HomeBaseFragment) fragmentInstantiate;
        } else if (i16 != 1) {
            m2.s("MicroMsg.EmojiStoreV3HomeUI", "create fragment failed.", null);
            emojiStoreEmptyFragment = new EmojiStoreEmptyFragment();
        } else {
            Fragment fragmentInstantiate2 = Fragment.instantiate(this, EmojiStoreV2PersonFragment.class.getName(), null);
            o.e(fragmentInstantiate2, "null cannot be cast to non-null type com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment");
            emojiStoreEmptyFragment = (EmojiStoreV2BaseFragment) fragmentInstantiate2;
        }
        emojiStoreEmptyFragment.setParent(this);
        return emojiStoreEmptyFragment;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a8h;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        u uVar = this.f92934r;
        if (uVar != null) {
            MMFragment mMFragment = (MMFragment) uVar.f294132e.invoke(Integer.valueOf(this.f92928i));
            if (mMFragment != null) {
                mMFragment.onActivityResult(i16, i17, intent);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        v vVar;
        EmojiStoreV3TabView emojiStoreV3TabView;
        ImageView imageView;
        i iVarK;
        v vVar2;
        EmojiStoreV3TabView emojiStoreV3TabView2;
        TabLayout tabLayout;
        View view;
        View view2;
        super.onCreate(bundle);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (((a0) n0.c(a0.class)).isTeenMode()) {
            m2.j("MicroMsg.EmojiStoreV3HomeUI", "exit in teen mode", null);
            ((a0) n0.c(a0.class)).b8(this);
            finish();
            return;
        }
        this.f92927h = getIntent().getIntExtra("download_entrance_scene", -1);
        String strD = ((a) ((e) j1.s(e.class))).b().d("ShowPersonalEmotion");
        m2.j("MicroMsg.EmojiStoreV3HomeUI", "get dynamic config value:%s", strD);
        boolean z16 = !x8.K0(strD) && x8.D1(strD, 0) == 1;
        this.f92935s = z16;
        if (z16) {
            this.f92928i = getIntent().getIntExtra("emoji_tab", 0);
        }
        CustomViewPager customViewPager = (CustomViewPager) findViewById(R.id.dem);
        this.f92932p = customViewPager;
        if (customViewPager != null) {
            customViewPager.setOffscreenPageLimit(0);
            this.f92934r = new u(this, this.f92928i, this.f92938v, customViewPager, this.f92935s, this.f92937u);
        }
        this.f92924e = (ImageView) findViewById(R.id.f39215fi);
        this.f92925f = (ImageView) findViewById(R.id.actionbar_up_indicator_btn);
        this.f92926g = (ImageView) findViewById(R.id.f39236g3);
        ImageView imageView2 = this.f92925f;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new b0(this));
        }
        ImageView imageView3 = this.f92924e;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new c0(this));
        }
        ImageView imageView4 = this.f92926g;
        if (imageView4 != null) {
            imageView4.setOnClickListener(new d0(this));
        }
        ImageView imageView5 = (ImageView) findViewById(R.id.hmu);
        if (imageView5 != null) {
            this.f92936t = new w(imageView5);
            ((m) ((p) n0.c(p.class))).getClass();
            jc3.i.ga().k(this.f92936t);
        }
        b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        TabLayout tabLayout2 = (TabLayout) findViewById(R.id.nup);
        this.f92931o = tabLayout2;
        if (tabLayout2 != null) {
            tabLayout2.setVisibility(0);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.f92935s ? ph5.c0.k(getContext().getResources().getString(R.string.byw), getContext().getResources().getString(R.string.f47058bz2)) : ph5.c0.k(getContext().getResources().getString(R.string.bzu))) {
            o.d(str);
            arrayList.add(new v(str));
        }
        this.f92933q = arrayList;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v vVar3 = (v) it.next();
            TabLayout tabLayout3 = this.f92931o;
            i iVarL = tabLayout3 != null ? tabLayout3.l() : null;
            vVar3.f294138b = iVarL;
            if (iVarL != null) {
                iVarL.d(R.layout.a8g);
            }
            i iVar = vVar3.f294138b;
            if (iVar != null && (view2 = iVar.f219940f) != null) {
                EmojiStoreV3TabView emojiStoreV3TabView3 = (EmojiStoreV3TabView) view2.findViewById(R.id.f43633oq2);
                vVar3.f294140d = emojiStoreV3TabView3;
                if (emojiStoreV3TabView3 != null) {
                    emojiStoreV3TabView3.setTitleText(vVar3.f294137a);
                }
                EmojiStoreV3TabView emojiStoreV3TabView4 = vVar3.f294140d;
                if (emojiStoreV3TabView4 != null) {
                    emojiStoreV3TabView4.setTitleTextSize(x.a(getContext(), 15.0f));
                }
                EmojiStoreV3TabView emojiStoreV3TabView5 = vVar3.f294140d;
                if (emojiStoreV3TabView5 != null) {
                    emojiStoreV3TabView5.setTitleTextColor(getContext().getResources().getColor(R.color.FG_1));
                }
                EmojiStoreV3TabView emojiStoreV3TabView6 = vVar3.f294140d;
                if (emojiStoreV3TabView6 != null) {
                    TextView textView = emojiStoreV3TabView6.f92959e;
                    oj.p0(textView != null ? textView.getPaint() : null);
                }
                List list = this.f92933q;
                if ((list != null ? ((ArrayList) list).size() : 0) > 1) {
                    vVar3.f294141e = view2.findViewById(R.id.f43396nv4);
                }
            }
            i iVar2 = vVar3.f294138b;
            View viewFindViewById = (iVar2 == null || (view = iVar2.f219940f) == null) ? null : view.findViewById(R.id.dea);
            vVar3.f294139c = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.setPadding((int) getContext().getResources().getDimension(R.dimen.f37204wi), viewFindViewById.getPaddingTop(), (int) getContext().getResources().getDimension(R.dimen.f37204wi), viewFindViewById.getPaddingBottom());
            }
            i iVar3 = vVar3.f294138b;
            if (iVar3 != null && (tabLayout = this.f92931o) != null) {
                tabLayout.d(iVar3, false);
            }
        }
        TabLayout tabLayout4 = this.f92931o;
        if (tabLayout4 != null) {
            tabLayout4.a(new ku1.a0(this));
        }
        List list2 = this.f92933q;
        if (list2 != null && (vVar2 = (v) ((ArrayList) list2).get(0)) != null && (emojiStoreV3TabView2 = vVar2.f294140d) != null) {
            if (!x8.K0(com.tencent.mm.plugin.emoji.model.o.a().f92197e)) {
                String str2 = com.tencent.mm.plugin.emoji.model.o.a().f92197e;
                o.f(str2, "getMainTabWording(...)");
                emojiStoreV3TabView2.setTitleText(str2);
            } else if (com.tencent.mm.plugin.emoji.model.o.a().f92196d) {
                emojiStoreV3TabView2.setTitleText(R.string.byx);
            } else {
                emojiStoreV3TabView2.setTitleText(R.string.byw);
            }
            if (!this.f92935s) {
                emojiStoreV3TabView2.setTitleText(R.string.bzu);
            }
        }
        TabLayout tabLayout5 = this.f92931o;
        if (tabLayout5 != null && (iVarK = tabLayout5.k(0)) != null) {
            iVarK.b();
        }
        j1.e().j(new ku1.x());
        if (this.f92935s && this.f92931o != null) {
            List list3 = this.f92933q;
            if ((list3 != null ? ((ArrayList) list3).size() : 0) > 1) {
                Object objM = j1.u().d().m(y2.USERINFO_EMOJI_STORE_NEW_ORIGINAL_BOOLEAN, Boolean.FALSE);
                o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) objM).booleanValue();
                m2.j("MicroMsg.EmojiStoreV3HomeUI", "updatePersonPoint: " + zBooleanValue, null);
                List list4 = this.f92933q;
                if (list4 != null && (vVar = (v) ((ArrayList) list4).get(1)) != null && (emojiStoreV3TabView = vVar.f294140d) != null && (imageView = emojiStoreV3TabView.f92960f) != null) {
                    imageView.setVisibility(zBooleanValue ? 0 : 4);
                }
            }
        }
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(406L, 0L, 1L, false);
        g0Var.idkeyStat(406L, 2L, System.currentTimeMillis() - jCurrentTimeMillis, false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.EmojiStoreV3HomeUI", "onDestroy", null);
        super.onDestroy();
        if (this.f92936t != null) {
            ((m) ((p) n0.c(p.class))).getClass();
            jc3.i.ga().r(this.f92936t);
            this.f92936t = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Looper.myQueue().addIdleHandler(y.f294143d);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public void setRequestedOrientation(int i16) {
        super.setRequestedOrientation(1);
    }
}
