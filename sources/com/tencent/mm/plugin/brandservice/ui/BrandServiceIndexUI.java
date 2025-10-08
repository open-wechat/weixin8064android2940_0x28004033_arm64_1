package com.tencent.mm.plugin.brandservice.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import bu0.x2;
import bv4.n0;
import ck1.s;
import ck1.t;
import ck1.u;
import ck1.v;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.base.BrandServiceSortView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.contact.h5;
import dk1.h;
import ht4.o0;
import ht4.u0;
import java.util.HashSet;
import kq1.a;
import nc0.d0;
import qq1.c;
import rg0.a2;
import rg0.j1;
import vj.w6;

@a2
/* loaded from: classes7.dex */
public class BrandServiceIndexUI extends MMActivity implements o0, h {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f88558p = 0;

    /* renamed from: f, reason: collision with root package name */
    public BrandServiceSortView f88560f;

    /* renamed from: e, reason: collision with root package name */
    public TextView f88559e = null;

    /* renamed from: g, reason: collision with root package name */
    public int f88561g = 251658241;

    /* renamed from: h, reason: collision with root package name */
    public boolean f88562h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f88563i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f88564m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f88565n = false;

    /* renamed from: o, reason: collision with root package name */
    public final HashSet f88566o = new HashSet();

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44347o0;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        int i16 = this.f88561g;
        if (i16 == 251658241 || i16 == 0) {
            setMMTitle(R.string.f45890fj);
        } else if (i16 == 1) {
            setMMTitle(R.string.mdy);
        }
        BrandServiceSortView brandServiceSortView = (BrandServiceSortView) findViewById(R.id.ndr);
        this.f88560f = brandServiceSortView;
        brandServiceSortView.setServiceType(this.f88561g);
        this.f88560f.setShowFooterView(true);
        this.f88560f.setReturnResult(this.f88565n);
        this.f88560f.setDelegate(this);
        TextView textView = (TextView) findViewById(R.id.kn9);
        this.f88559e = textView;
        textView.setOnClickListener(new s(this));
        this.f88559e.setVisibility(8);
        setBackBtn(new t(this));
        if (((w6) j1.s(w6.class)).i9() && this.f88562h) {
            addIconOptionMenu(0, R.string.jzr, R.raw.actionbar_icon_dark_search, new u(this));
        }
        if (this.f88563i) {
            addIconOptionMenu(1, R.string.jzq, R.raw.actionbar_icon_dark_more, new v(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1 && i17 == -1 && this.f88565n) {
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f88561g = getIntent().getIntExtra("intent_service_type", 251658241);
        this.f88562h = getIntent().getBooleanExtra("intent_should_show_search", true);
        this.f88563i = getIntent().getBooleanExtra("intent_should_show_menu", true);
        this.f88565n = h5.d(getIntent().getIntExtra("list_attr", 0), 16384);
        initView();
        x2.Ka().add(this);
        g0.INSTANCE.idkeyStat(1378L, 7L, 1L, false);
        ((a) ((a) ((lq1.v) n0.c(lq1.v.class))).Ld(this, c.BrandServiceIndexUI)).sd(this, qq1.a.ServiceBizList);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (j1.a()) {
            this.f88560f.j();
            x2.Ka().remove(this);
        }
        super.onDestroy();
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        this.f88564m = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        j1.i();
        j1.u().d().w(233474, Long.valueOf(System.currentTimeMillis()));
        j1.i();
        j1.u().d().w(233473, Long.valueOf(System.currentTimeMillis()));
        j1.i();
        j1.u().d().w(233476, Long.valueOf(System.currentTimeMillis()));
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        if (this.f88564m) {
            this.f88564m = false;
            this.f88560f.i();
        }
        super.onResume();
        ((d0) ((oc0.u) n0.c(oc0.u.class))).da();
        enableOptionMenu(1, true);
    }
}
