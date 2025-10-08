package com.tencent.mm.plugin.eggspring.ui;

import android.R;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PaintDrawable;
import android.os.Bundle;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import b32.a1;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.w6;
import gb0.e1;
import ht1.k;
import j11.w0;
import kotlin.Metadata;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import lt1.a0;
import lt1.f;
import lt1.g0;
import lt1.i;
import lt1.l0;
import lt1.o;
import lt1.q;
import lt1.r;
import lt1.s;
import lt1.u;
import lt1.w;
import lt1.y;
import lt1.z;
import nt0.w1;
import oh5.g;
import oh5.h;
import oh5.n;
import oq4.l;
import pp.a;
import pp.b;
import pp.c;
import pp.d;
import pp.m;
import pp.t;
import pp2.f5;
import pp2.m9;
import u3.e;
import u3.j;
import wk5.i0;
import wk5.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/eggspring/ui/SpringLuckyEggActivity;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-eggspring_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SpringLuckyEggActivity extends MMActivity {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f92061o = 0;

    /* renamed from: g, reason: collision with root package name */
    public z f92064g;

    /* renamed from: h, reason: collision with root package name */
    public l0 f92065h;

    /* renamed from: i, reason: collision with root package name */
    public long f92066i;

    /* renamed from: e, reason: collision with root package name */
    public final x0 f92062e = y0.b();

    /* renamed from: f, reason: collision with root package name */
    public final g f92063f = h.a(new y(this));

    /* renamed from: m, reason: collision with root package name */
    public final g f92067m = h.a(new o(this));

    /* renamed from: n, reason: collision with root package name */
    public final g f92068n = h.a(new f(this));

    public static final ColorStateList K6(SpringLuckyEggActivity springLuckyEggActivity, int i16, float f16) {
        springLuckyEggActivity.getClass();
        float f17 = 255;
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, StateSet.WILD_CARD}, new int[]{Color.argb((int) (f17 * Math.min(f16 - 0.2f, 1.0f)), Color.red(i16), Color.green(i16), Color.blue(i16)), Color.argb((int) (f17 * f16), Color.red(i16), Color.green(i16), Color.blue(i16))});
    }

    public static final void L6(SpringLuckyEggActivity springLuckyEggActivity, Object obj) {
        String str;
        String str2;
        springLuckyEggActivity.getClass();
        m2.j("MicroMsg.SpringLuckyEggActivity", "redirect: target=" + obj, null);
        if (obj instanceof a) {
            Intent intent = new Intent();
            a aVar = (a) obj;
            String ad_xml = aVar.f329284e;
            kotlin.jvm.internal.o.f(ad_xml, "ad_xml");
            if (n0.I(ad_xml, "<adxml", 0, false, 6, null) >= 0) {
                str2 = aVar.f329284e;
            } else {
                str2 = "<adxml>" + aVar.f329284e + "</adxml>";
            }
            intent.putExtra("sns_landing_pages_xml", str2);
            intent.putExtra("sns_landig_pages_from_source", 14);
            intent.putExtra("sns_landing_pages_need_enter_and_exit_animation", false);
            l.j(springLuckyEggActivity.getContext(), "sns", ".ui.SnsAdNativeLandingPagesPreviewUI", intent, null);
            return;
        }
        if (obj instanceof t) {
            w0 w0Var = new w0();
            t tVar = (t) obj;
            String app_user_name = tVar.f329347d;
            kotlin.jvm.internal.o.f(app_user_name, "app_user_name");
            if (i0.l(app_user_name, "@app", false)) {
                str = tVar.f329347d;
            } else {
                str = tVar.f329347d + "@app";
            }
            w0Var.f275950a = str;
            w0Var.f275960f = tVar.f329348e;
            w0Var.f275967k = 1189;
            w0Var.f275954c = 0;
            ((oc) ((b5) bv4.n0.c(b5.class))).Ia(a3.f181960a, w0Var);
            return;
        }
        if (obj instanceof m) {
            String str3 = ((m) obj).f329314d;
            Intent intent2 = new Intent();
            intent2.putExtra("rawUrl", str3);
            intent2.putExtra("from_shortcut", true);
            intent2.putExtra("disable_minimize", true);
            intent2.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, com.tencent.mm.R.anim.f34573p);
            intent2.putExtra("MMActivity.OverrideExitAnimation", com.tencent.mm.R.anim.f34702dd);
            l.n(springLuckyEggActivity, "webview", ".ui.tools.WebViewUI", intent2, 3001);
            springLuckyEggActivity.overridePendingTransition(com.tencent.mm.R.anim.f34704df, com.tencent.mm.R.anim.f34573p);
            return;
        }
        if (obj instanceof d) {
            g0 g0VarP6 = springLuckyEggActivity.P6();
            d dVar = (d) obj;
            String str4 = dVar.f329288d;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = dVar.f329289e;
            String str6 = str5 != null ? str5 : "";
            g0VarP6.getClass();
            m2.j("MicroMsg.SpringLuckyEggViewModel", "accept coupon: appId=" + str4 + ", stockId=" + str6 + ", traceId=" + g0VarP6.f300329g, null);
            kotlinx.coroutines.l.d(g0VarP6.f300330h, null, null, new a0(str4, str6, g0VarP6, null), 3, null);
            return;
        }
        boolean z16 = obj instanceof c;
        a1 a1Var = a1.f11528a;
        g gVar = springLuckyEggActivity.f92067m;
        if (z16) {
            Intent intent3 = new Intent();
            intent3.putExtra("finder_username", ((c) obj).f329287d);
            intent3.putExtra("key_session_id", String.valueOf(k.f264786e));
            intent3.putExtra("key_comment_scene", 32);
            if (((Boolean) ((n) gVar).getValue()).booleanValue()) {
                ((w6) ((f5) bv4.n0.c(f5.class))).Rb(3, 12, 32, intent3);
            } else {
                ((w6) ((f5) bv4.n0.c(f5.class))).Rb(2, 12, 32, intent3);
            }
            ((f5) bv4.n0.c(f5.class)).getClass();
            a1Var.t(springLuckyEggActivity, intent3);
            return;
        }
        if (!(obj instanceof b)) {
            springLuckyEggActivity.finish();
            return;
        }
        Intent intent4 = new Intent();
        intent4.putExtra("from_user", w1.s());
        b bVar = (b) obj;
        intent4.putExtra("feed_encrypted_object_id", bVar.f329285d);
        intent4.putExtra("feed_object_nonceId", bVar.f329286e);
        intent4.putExtra("key_session_id", String.valueOf(k.f264786e));
        intent4.putExtra("key_comment_scene", 25);
        if (((Boolean) ((n) gVar).getValue()).booleanValue()) {
            ((w6) ((f5) bv4.n0.c(f5.class))).Rb(3, 12, 25, intent4);
        } else {
            ((w6) ((f5) bv4.n0.c(f5.class))).Rb(2, 12, 25, intent4);
        }
        ((f5) bv4.n0.c(f5.class)).getClass();
        m9.c(a1Var, springLuckyEggActivity, intent4, false, 4, null);
    }

    public static final int M6(SpringLuckyEggActivity springLuckyEggActivity, String str, int i16) {
        springLuckyEggActivity.getClass();
        if (str == null) {
            Object obj = j.f369215a;
            return u3.f.a(springLuckyEggActivity, i16);
        }
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            m2.s("MicroMsg.SpringLuckyEggActivity", "Illegal color value: ".concat(str), null);
            Object obj2 = j.f369215a;
            return u3.f.a(springLuckyEggActivity, i16);
        }
    }

    public static final void N6(SpringLuckyEggActivity springLuckyEggActivity, String str, boolean z16) {
        Drawable drawableB;
        z zVar = springLuckyEggActivity.f92064g;
        if (zVar == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = zVar.f300403p.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (z16) {
            layoutParams2.width = springLuckyEggActivity.getResources().getDimensionPixelSize(com.tencent.mm.R.dimen.f36970px);
            layoutParams2.height = springLuckyEggActivity.getResources().getDimensionPixelSize(com.tencent.mm.R.dimen.f36968pv);
            layoutParams2.topMargin = springLuckyEggActivity.getResources().getDimensionPixelSize(com.tencent.mm.R.dimen.f36969pw);
            layoutParams2.gravity = 1;
            Object obj = j.f369215a;
            drawableB = e.b(springLuckyEggActivity, com.tencent.mm.R.drawable.cfr);
            kotlin.jvm.internal.o.d(drawableB);
        } else {
            layoutParams2.width = springLuckyEggActivity.getResources().getDimensionPixelSize(com.tencent.mm.R.dimen.f36964pr);
            layoutParams2.height = springLuckyEggActivity.getResources().getDimensionPixelSize(com.tencent.mm.R.dimen.f36963pq);
            layoutParams2.topMargin = 0;
            layoutParams2.gravity = 17;
            drawableB = null;
        }
        z zVar2 = springLuckyEggActivity.f92064g;
        if (zVar2 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar2.f300403p.requestLayout();
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417301v = true;
        fVar.f417285f = dz.a.f217038f + '/' + str.hashCode();
        fVar.f417295p = drawableB;
        fVar.f417300u = (float) springLuckyEggActivity.getResources().getDimensionPixelSize(com.tencent.mm.R.dimen.f36971py);
        wu0.g gVarA = fVar.a();
        vu0.a aVarB = vu0.a.b();
        z zVar3 = springLuckyEggActivity.f92064g;
        if (zVar3 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        aVarB.j(str, zVar3.f300404q, gVarA, new q(springLuckyEggActivity));
    }

    public final Drawable O6(int i16) {
        PaintDrawable paintDrawable = new PaintDrawable(i16);
        paintDrawable.setCornerRadius(is4.a.a(this, 4.0f));
        return paintDrawable;
    }

    public final g0 P6() {
        return (g0) this.f92063f.getValue();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return com.tencent.mm.R.layout.cvf;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f92066i = System.currentTimeMillis();
        k.f264788g = getIntent().getStringExtra(ConstantsKinda.INTENT_LITEAPP_APPID);
        setMMTitle("");
        setBackBtn(new r(this), com.tencent.mm.R.raw.icons_outlined_close);
        hideActionbarLine();
        getWindow().addFlags(128);
        getWindow().clearFlags(67108864);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        getWindow().addFlags(Integer.MIN_VALUE);
        setActionbarColor(0);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        getWindow().setFormat(-3);
        ViewGroup viewGroup = (ViewGroup) findViewById(com.tencent.mm.R.id.m7g);
        MMAnimateView mMAnimateView = (MMAnimateView) findViewById(com.tencent.mm.R.id.ilr);
        WeImageView weImageView = (WeImageView) findViewById(com.tencent.mm.R.id.atw);
        TextView textView = (TextView) findViewById(com.tencent.mm.R.id.atv);
        TextView textView2 = (TextView) findViewById(com.tencent.mm.R.id.atu);
        View viewFindViewById = findViewById(com.tencent.mm.R.id.avo);
        TextView textView3 = (TextView) findViewById(com.tencent.mm.R.id.att);
        ImageView imageView = (ImageView) findViewById(com.tencent.mm.R.id.ati);
        ViewGroup viewGroup2 = (ViewGroup) findViewById(com.tencent.mm.R.id.bbs);
        ViewGroup viewGroup3 = (ViewGroup) findViewById(com.tencent.mm.R.id.b7w);
        MMAnimateView mMAnimateView2 = (MMAnimateView) findViewById(com.tencent.mm.R.id.b8a);
        TextView textView4 = (TextView) findViewById(com.tencent.mm.R.id.b8b);
        TextView textView5 = (TextView) findViewById(com.tencent.mm.R.id.f40244b80);
        TextView textView6 = (TextView) findViewById(com.tencent.mm.R.id.b7z);
        Button button = (Button) findViewById(com.tencent.mm.R.id.b7v);
        MMAnimateView mMAnimateView3 = (MMAnimateView) findViewById(com.tencent.mm.R.id.b7x);
        ViewGroup viewGroup4 = (ViewGroup) findViewById(com.tencent.mm.R.id.b7y);
        ViewGroup viewGroup5 = (ViewGroup) findViewById(com.tencent.mm.R.id.cks);
        TextView textView7 = (TextView) findViewById(com.tencent.mm.R.id.jq_);
        ViewGroup viewGroup6 = (ViewGroup) findViewById(com.tencent.mm.R.id.f42342jq0);
        SpringEggVideoView springEggVideoView = (SpringEggVideoView) findViewById(com.tencent.mm.R.id.f40245b81);
        WeImageView weImageView2 = (WeImageView) findViewById(com.tencent.mm.R.id.f40246b82);
        kotlin.jvm.internal.o.d(viewGroup);
        kotlin.jvm.internal.o.d(mMAnimateView);
        kotlin.jvm.internal.o.d(weImageView);
        kotlin.jvm.internal.o.d(textView);
        kotlin.jvm.internal.o.d(textView2);
        kotlin.jvm.internal.o.d(viewFindViewById);
        kotlin.jvm.internal.o.d(textView3);
        kotlin.jvm.internal.o.d(imageView);
        kotlin.jvm.internal.o.d(textView4);
        kotlin.jvm.internal.o.d(mMAnimateView2);
        kotlin.jvm.internal.o.d(viewGroup2);
        kotlin.jvm.internal.o.d(viewGroup3);
        kotlin.jvm.internal.o.d(textView5);
        kotlin.jvm.internal.o.d(textView6);
        kotlin.jvm.internal.o.d(button);
        kotlin.jvm.internal.o.d(viewGroup4);
        kotlin.jvm.internal.o.d(mMAnimateView3);
        kotlin.jvm.internal.o.d(viewGroup5);
        kotlin.jvm.internal.o.d(textView7);
        kotlin.jvm.internal.o.d(viewGroup6);
        kotlin.jvm.internal.o.d(springEggVideoView);
        kotlin.jvm.internal.o.d(weImageView2);
        z zVar = new z(viewGroup, mMAnimateView, weImageView, textView, textView2, viewFindViewById, textView3, imageView, textView4, mMAnimateView2, viewGroup2, viewGroup3, textView5, textView6, button, viewGroup4, mMAnimateView3, viewGroup5, textView7, viewGroup6, springEggVideoView, weImageView2);
        this.f92064g = zVar;
        zVar.f300388a.getViewTreeObserver().addOnGlobalLayoutListener(new s(this));
        String str = dz.a.f217039g;
        if (com.tencent.mm.vfs.w6.k(str)) {
            z zVar2 = this.f92064g;
            if (zVar2 == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            zVar2.f300389b.setImageFilePath(str);
        } else {
            z zVar3 = this.f92064g;
            if (zVar3 == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            zVar3.f300389b.setImageResource(com.tencent.mm.R.drawable.c8e);
        }
        z zVar4 = this.f92064g;
        if (zVar4 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar4.f300402o.setOnClickListener(new lt1.t(this));
        findViewById(com.tencent.mm.R.id.atx).setOnClickListener(new u(this));
        z zVar5 = this.f92064g;
        if (zVar5 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar5.f300394g.setOnClickListener(new w(this));
        P6().f300333n.observe(this, new lt1.g(this));
        P6().f300331i.observe(this, new lt1.h(this));
        P6().f300336q.observe(this, new i(this));
        P6().f300337r.observe(this, new lt1.j(this));
        P6().f300332m.observe(this, new lt1.k(this));
        P6().f300338s.observe(this, new lt1.l(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        long jCurrentTimeMillis;
        super.onDestroy();
        pp.n nVar = (pp.n) P6().f300336q.getValue();
        long j16 = nVar != null ? nVar.f329329u : 0L;
        l0 l0Var = this.f92065h;
        long j17 = l0Var != null ? l0Var.f300369o : 0L;
        int i16 = l0Var != null ? l0Var.f300368n : 0;
        if (l0Var != null) {
            long j18 = l0Var.f300366i;
            if (j18 > 0) {
                long j19 = l0Var.f300367m;
                boolean z16 = x8.f182599a;
                jCurrentTimeMillis = j19 + (System.currentTimeMillis() - j18);
            } else {
                jCurrentTimeMillis = l0Var.f300367m;
            }
        } else {
            jCurrentTimeMillis = 0;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18916, k.f264786e, "", 16, "", Long.valueOf(j17), Integer.valueOf(i16), Long.valueOf(jCurrentTimeMillis), "", k.f264788g, Long.valueOf(j16));
        l0 l0Var2 = this.f92065h;
        if (l0Var2 != null) {
            m2.j("MicroMsg.VideoController", "release", null);
            String str = l0Var2.f300364g;
            if (str != null) {
                ((e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
                aw0.m2.ga().f(str, null);
            }
            l0Var2.f300361d.c();
            l0Var2.f300366i = 0L;
        }
        z zVar = this.f92064g;
        if (zVar == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar.f300389b.y();
        y0.e(this.f92062e, null, 1, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.SpringLuckyEggActivity", "onPause", null);
        l0 l0Var = this.f92065h;
        if (l0Var != null) {
            m2.j("MicroMsg.VideoController", "pause", null);
            l0Var.f300361d.e();
            long j16 = l0Var.f300367m;
            long j17 = l0Var.f300366i;
            boolean z16 = x8.f182599a;
            l0Var.f300367m = j16 + (System.currentTimeMillis() - j17);
            l0Var.f300366i = 0L;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws IllegalStateException {
        super.onResume();
        m2.j("MicroMsg.SpringLuckyEggActivity", "onResume", null);
        l0 l0Var = this.f92065h;
        if (l0Var != null) {
            m2.j("MicroMsg.VideoController", "resume", null);
            l0Var.f300368n--;
            l0Var.f300361d.g();
            boolean z16 = x8.f182599a;
            l0Var.f300366i = System.currentTimeMillis();
        }
    }
}
