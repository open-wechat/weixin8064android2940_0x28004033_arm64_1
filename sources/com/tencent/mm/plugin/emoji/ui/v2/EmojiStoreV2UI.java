package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMTabView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import rd5.t0;
import rg0.a2;
import rg0.j1;

@a2
/* loaded from: classes9.dex */
public class EmojiStoreV2UI extends MMActivity {

    /* renamed from: s */
    public static final /* synthetic */ int f92818s = 0;

    /* renamed from: f */
    public EmojiStoreV2TabView f92820f;

    /* renamed from: g */
    public EmojiStoreV2ViewPager f92821g;

    /* renamed from: h */
    public m0 f92822h;

    /* renamed from: r */
    public n0 f92829r;

    /* renamed from: e */
    public final HashMap f92819e = new HashMap();

    /* renamed from: i */
    public int f92823i = 0;

    /* renamed from: m */
    public boolean f92824m = true;

    /* renamed from: n */
    public boolean f92825n = false;

    /* renamed from: o */
    public int f92826o = -1;

    /* renamed from: p */
    public int f92827p = -1;

    /* renamed from: q */
    public String f92828q = "";

    public EmojiStoreV2BaseFragment K6(int i16) {
        EmojiStoreV2BaseFragment emojiStoreV2BaseFragment = null;
        if (i16 < 0) {
            return null;
        }
        HashMap map = this.f92819e;
        if (map.containsKey(Integer.valueOf(i16))) {
            return (EmojiStoreV2BaseFragment) map.get(Integer.valueOf(i16));
        }
        if (i16 == 0) {
            emojiStoreV2BaseFragment = (EmojiStoreV2BaseFragment) Fragment.instantiate(this, EmojiStoreV2MainFragment.class.getName(), null);
            emojiStoreV2BaseFragment.H = this.f92828q;
        } else if (i16 != 1) {
            m2.s("MicroMsg.emoji.EmojiStoreV2UI", "create fragment failed.", null);
        } else {
            emojiStoreV2BaseFragment = (EmojiStoreV2BaseFragment) Fragment.instantiate(this, EmojiStoreV2PersonFragment.class.getName(), null);
        }
        if (emojiStoreV2BaseFragment != null) {
            emojiStoreV2BaseFragment.setParent(this);
        }
        map.put(Integer.valueOf(i16), emojiStoreV2BaseFragment);
        return emojiStoreV2BaseFragment;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a89;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        if (!EmojiLogic.u().booleanValue()) {
            addIconOptionMenu(0, R.string.y8, R.raw.actionbar_icon_dark_search, new i0(this));
            boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_emoticon_new_personal_center_andr, false);
            addIconOptionMenu(1, R.string.w0, zNa ? R.raw.person_regular : R.raw.actionbar_setting_icon, new j0(this, zNa));
        }
        this.f92829r = new n0(this, 1, "stickernavright");
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.f92829r);
        this.f92820f = (EmojiStoreV2TabView) findViewById(R.id.dek);
        EmojiStoreV2ViewPager emojiStoreV2ViewPager = (EmojiStoreV2ViewPager) findViewById(R.id.dej);
        this.f92821g = emojiStoreV2ViewPager;
        emojiStoreV2ViewPager.setOffscreenPageLimit(0);
        this.f92822h = new m0(this, this, this.f92821g, this.f92824m);
        if (!this.f92824m) {
            this.f92820f.setVisibility(8);
        } else {
            this.f92820f.setVisibility(0);
            this.f92820f.f92816q.alive();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m0 m0Var = this.f92822h;
        if (m0Var != null) {
            if (m0Var.f92863f.K6(this.f92823i) != null) {
                m0 m0Var2 = this.f92822h;
                m0Var2.f92863f.K6(this.f92823i).onActivityResult(i16, i17, intent);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        MMTabView mMTabView;
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onCreate(bundle);
        this.f92828q = String.valueOf(jCurrentTimeMillis);
        Boolean boolValueOf = Boolean.valueOf((EmojiLogic.t().booleanValue() || EmojiLogic.u().booleanValue()) ? false : true);
        Boolean boolU = EmojiLogic.u();
        if (boolValueOf.booleanValue()) {
            m2.j("MicroMsg.emoji.EmojiStoreV2UI", "exit in teen mode", null);
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(this);
            finish();
            return;
        }
        this.f92826o = getIntent().getIntExtra("download_entrance_scene", -1);
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("ShowPersonalEmotion");
        m2.j("MicroMsg.emoji.EmojiStoreV2UI", "get dynamic config value:%s", strD);
        if (x8.K0(strD) || x8.D1(strD, 0) != 1 || boolU.booleanValue()) {
            this.f92824m = false;
        } else {
            this.f92824m = true;
        }
        if (this.f92824m) {
            this.f92823i = getIntent().getIntExtra("emoji_tab", 0);
        }
        this.f92827p = getIntent().getIntExtra("report_entrance_scence", 24);
        nu1.a.f314726a = System.currentTimeMillis();
        if (EmojiLogic.a()) {
            Intent intent = new Intent(this, (Class<?>) EmojiStoreV3HomeUI.class);
            intent.putExtra("emoji_tab", this.f92823i);
            intent.putExtra("download_entrance_scene", this.f92826o);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2UI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2UI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2UI$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f92830d.finish();
                }
            });
        }
        initView();
        j1.e().j(new o0(null));
        boolean zBooleanValue = ((Boolean) j1.u().d().m(y2.USERINFO_EMOJI_STORE_NEW_ORIGINAL_BOOLEAN, Boolean.FALSE)).booleanValue();
        EmojiStoreV2TabView emojiStoreV2TabView = this.f92820f;
        if (emojiStoreV2TabView != null && (mMTabView = emojiStoreV2TabView.f92813n) != null) {
            mMTabView.f185341e.setVisibility(zBooleanValue ? 0 : 4);
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(406L, 0L, 1L, false);
        g0Var.idkeyStat(406L, 2L, System.currentTimeMillis() - jCurrentTimeMillis, false);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.EmojiStoreV2UI);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).sd(this, qq1.a.Emoji);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, "MMEmotionStoreViewController");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(this, 12, 10, false);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(this, "requestid", this.f92828q);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        HashMap map = this.f92819e;
        if (map != null) {
            map.clear();
        }
        EmojiStoreV2TabView emojiStoreV2TabView = this.f92820f;
        if (emojiStoreV2TabView != null) {
            emojiStoreV2TabView.f92816q.dead();
        }
        if (this.f92829r != null) {
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().r(this.f92829r);
            this.f92829r = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Looper.myQueue().addIdleHandler(new l0(this));
    }
}
