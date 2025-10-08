package com.tencent.mm.plugin.honey_pay.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import ay2.a;
import ay2.b;
import ay2.f;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.r1;
import dy2.h;
import ey2.o0;
import ey2.s0;
import ey2.t0;
import ey2.u0;
import ey2.v0;
import ey2.y0;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes4.dex */
public class HoneyPayMainUI extends HoneyPayBaseUI {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f133866v = 0;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f133867g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f133868h;

    /* renamed from: i, reason: collision with root package name */
    public RelativeLayout f133869i;

    /* renamed from: m, reason: collision with root package name */
    public Button f133870m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f133871n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f133872o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f133873p;

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f133874q;

    /* renamed from: r, reason: collision with root package name */
    public CheckBox f133875r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f133876s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public String f133877t = "";

    /* renamed from: u, reason: collision with root package name */
    public boolean f133878u = false;

    public static void M6(HoneyPayMainUI honeyPayMainUI) {
        m2.j(honeyPayMainUI.f133794e, "do check payer", null);
        a aVar = new a();
        aVar.N(honeyPayMainUI);
        honeyPayMainUI.doSceneProgress(aVar, true);
    }

    public final void N6(String str, boolean z16, String str2) throws ClassNotFoundException {
        m2.j(this.f133794e, "go to card manager: %s", str);
        Intent intent = new Intent(this, (Class<?>) HoneyPayCardManagerUI.class);
        intent.putExtra("key_card_no", str);
        intent.putExtra("key_scene", 0);
        intent.putExtra("key_is_create", z16);
        intent.putExtra("key_card_type", str2);
        startActivityForResult(intent, 3);
    }

    public final void O6(Intent intent) throws ClassNotFoundException {
        boolean booleanExtra = intent.getBooleanExtra("key_create_succ", false);
        String stringExtra = intent.getStringExtra("key_card_no");
        String stringExtra2 = intent.getStringExtra("key_card_type");
        m2.j(this.f133794e, "create succ: %s", Boolean.valueOf(booleanExtra));
        if (booleanExtra) {
            N6(stringExtra, true, stringExtra2);
            if (this.f133878u) {
                g0.INSTANCE.c(24522, 1, 2);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bjr;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f133871n = (LinearLayout) findViewById(R.id.f41736h44);
        this.f133869i = (RelativeLayout) findViewById(R.id.h4d);
        this.f133868h = (ImageView) findViewById(R.id.h4c);
        Button button = (Button) findViewById(R.id.h4a);
        this.f133870m = button;
        oj.o0(button.getPaint(), 0.8f);
        TextView textView = (TextView) findViewById(R.id.h4e);
        this.f133872o = textView;
        if (textView != null) {
            r1.d(textView);
        }
        TextView textView2 = (TextView) findViewById(R.id.h4i);
        if (textView2 != null) {
            r1.d(textView2);
        }
        this.f133874q = (LinearLayout) findViewById(R.id.h48);
        this.f133875r = (CheckBox) findViewById(R.id.h47);
        this.f133873p = (TextView) findViewById(R.id.h49);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.f41737h45);
        this.f133867g = linearLayout;
        linearLayout.setOnClickListener(new s0(this));
        this.f133870m.setOnClickListener(new t0(this));
        if (oj.C()) {
            this.f133868h.setImageResource(R.raw.honey_pay_input_logo_dm);
            this.f133875r.setBackgroundResource(R.drawable.agk);
        } else {
            this.f133868h.setImageResource(R.raw.honey_pay_input_logo);
            this.f133875r.setBackgroundResource(R.drawable.agj);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 3) {
            m2.j(this.f133794e, "get payer list", null);
            f fVar = new f();
            fVar.N(this);
            doSceneProgress(fVar, false);
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.honey_pay.ui.HoneyPayBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws ClassNotFoundException {
        fixStatusbar(true);
        super.onCreate(bundle);
        addSceneEndListener(2725);
        addSceneEndListener(2618);
        addSceneEndListener(2926);
        O6(getIntent());
        initView();
        m2.j(this.f133794e, "get payer list", null);
        f fVar = new f();
        fVar.N(this);
        doSceneProgress(fVar, true);
        setMMTitle("");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(2725);
        removeSceneEndListener(2618);
        removeSceneEndListener(2926);
        if (this.f133878u) {
            g0.INSTANCE.c(24522, 1, 3);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) throws ClassNotFoundException {
        m2.j(this.f133794e, "on new intent", null);
        O6(intent);
        super.onNewIntent(intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof f) {
            f fVar = (f) n1Var;
            fVar.R(new u0(this, fVar));
            if (fVar.f200675m) {
                g0.INSTANCE.B(875L, 1L, 1L);
            }
            if (fVar.f200674i) {
                g0.INSTANCE.B(875L, 1L, 1L);
            }
        } else if (n1Var instanceof a) {
            a aVar = (a) n1Var;
            aVar.R(new v0(this, aVar));
            if (aVar.f200675m && aVar.f10311r.f398610f != null) {
                m2.j(this.f133794e, "do realname guide", null);
                Bundle bundle = new Bundle();
                bundle.putString("realname_verify_process_jump_activity", ".ui.HoneyPayMainUI");
                h.i(this, bundle, aVar.f10311r.f398610f, true);
            }
        } else if (n1Var instanceof b) {
            b bVar = (b) n1Var;
            bVar.R(new o0(this, bVar));
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(y0.class);
    }
}
