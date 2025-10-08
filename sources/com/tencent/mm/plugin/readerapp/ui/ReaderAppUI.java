package com.tencent.mm.plugin.readerapp.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.i0;
import com.tencent.mm.pluginsdk.ui.tools.m3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMPullDownView;
import ed3.h;
import gd3.j;
import gh3.a;
import gh3.d0;
import gh3.o;
import gh3.q;
import lq1.v;
import nt0.ba;
import nt0.e2;
import nt0.k2;
import o55.r;
import org.json.JSONException;
import p55.d;
import qq1.c;
import r53.i3;
import rg0.a2;
import rg0.j1;
import tw4.t4;

@a2
@d(0)
/* loaded from: classes7.dex */
public class ReaderAppUI extends MMActivity {

    /* renamed from: v */
    public static float f145839v;

    /* renamed from: e */
    public m3 f145840e;

    /* renamed from: f */
    public MMPullDownView f145841f;

    /* renamed from: g */
    public View f145842g;

    /* renamed from: h */
    public a f145843h;

    /* renamed from: r */
    public r f145850r;

    /* renamed from: s */
    public FrameLayout f145851s;

    /* renamed from: t */
    public TextView f145852t;

    /* renamed from: i */
    public int f145844i = 0;

    /* renamed from: m */
    public int f145845m = 0;

    /* renamed from: n */
    public String f145846n = "";

    /* renamed from: o */
    public String f145847o = "";

    /* renamed from: p */
    public i0 f145848p = null;

    /* renamed from: q */
    public int f145849q = 0;

    /* renamed from: u */
    public final t4 f145853u = new gh3.r(this);

    public View.OnClickListener K6(ba baVar, int i16, int i17, int i18, String str) {
        if (baVar != null) {
            String strA = com.tencent.mm.sdk.platformtools.ba.a(baVar.h());
            String strA2 = com.tencent.mm.sdk.platformtools.ba.a(str);
            String strA3 = com.tencent.mm.sdk.platformtools.ba.a(baVar.f());
            g0 g0Var = g0.INSTANCE;
            baVar.i();
            String str2 = baVar.f314144w;
            String strG = baVar.g();
            baVar.i();
            Integer numValueOf = Integer.valueOf(baVar.f314143v);
            baVar.i();
            g0Var.c(15413, 9, strA2, strA3, str2, strG, strA, numValueOf, Integer.valueOf(baVar.f314142u));
        }
        return new o(this, i16, baVar, str, i18);
    }

    public void L6() {
        ScrollView scrollView = (ScrollView) findViewById(R.id.dfo);
        if (this.f145843h.getCount() == 0) {
            this.f145841f.setVisibility(8);
            scrollView.setVisibility(0);
        } else {
            scrollView.setVisibility(8);
            this.f145841f.setVisibility(0);
        }
        m3 m3Var = this.f145840e;
        if (m3Var == null || !(this.f145843h instanceof d0)) {
            return;
        }
        m3Var.post(new q(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cbz;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0141  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.readerapp.ui.ReaderAppUI.initView():void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("type", 0);
        this.f145844i = intExtra;
        m2.j("MicroMsg.ReaderAppUI", "[onCreate] readerType:%s", Integer.valueOf(intExtra));
        this.f145844i = 20;
        f145839v = is4.a.g(this);
        this.f145845m = 15;
        this.f145846n = k2.a("reader_app");
        g0 g0Var = g0.INSTANCE;
        g0Var.c(15413, Integer.valueOf(this.f145845m), "", "", "", "", "", 0, 0, this.f145846n);
        long jCurrentTimeMillis = System.currentTimeMillis();
        initView();
        m2.j("MicroMsg.ReaderAppUI", "[initView] cost:%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        this.f145847o = ba.e(this.f145844i);
        if (20 == this.f145844i && e2.d("newsapp", null) > 0) {
            g0Var.c(13440, 2);
        }
        ((kq1.a) ((kq1.a) ((v) n0.c(v.class))).Ld(this, c.ReaderAppUI)).sd(this, qq1.a.ReaderAppUI);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        a aVar = this.f145843h;
        if (aVar != null) {
            aVar.c();
            this.f145843h.f196428h = null;
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((x) ((h) ((j) n0.c(j.class))).f220517d).f60610b = "";
        fh3.d0.ga().remove(this.f145843h);
        ((u1) ((i3) j1.s(i3.class))).ga().d0(this.f145847o);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f145844i == 20) {
            setMMTitle(R.string.fvh);
        } else {
            setMMTitle(R.string.fvk);
        }
        ((x) ((h) ((j) n0.c(j.class))).f220517d).f60610b = this.f145847o;
        ((x) ((h) ((j) n0.c(j.class))).f220517d).i(this.f145847o);
        ((u1) ((i3) j1.s(i3.class))).ga().d0(this.f145847o);
        fh3.d0.ga().add(this.f145843h);
        this.f145843h.f();
        L6();
    }
}
