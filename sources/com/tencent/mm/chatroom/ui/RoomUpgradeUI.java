package com.tencent.mm.chatroom.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class RoomUpgradeUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: y */
    public static final /* synthetic */ int f60952y = 0;

    /* renamed from: e */
    public String f60953e;

    /* renamed from: f */
    public ProgressDialog f60954f = null;

    /* renamed from: g */
    public TextView f60955g;

    /* renamed from: h */
    public View f60956h;

    /* renamed from: i */
    public View f60957i;

    /* renamed from: m */
    public ImageView f60958m;

    /* renamed from: n */
    public TextView f60959n;

    /* renamed from: o */
    public TextView f60960o;

    /* renamed from: p */
    public TextView f60961p;

    /* renamed from: q */
    public TextView f60962q;

    /* renamed from: r */
    public km.t f60963r;

    /* renamed from: s */
    public com.tencent.mm.storage.e2 f60964s;

    /* renamed from: t */
    public String f60965t;

    /* renamed from: u */
    public int f60966u;

    /* renamed from: v */
    public int f60967v;

    /* renamed from: w */
    public boolean f60968w;

    /* renamed from: x */
    public boolean f60969x;

    public final void K6() {
        Intent intent = new Intent(this, (Class<?>) RoomAlphaProcessUI.class);
        intent.addFlags(67108864);
        intent.addFlags(65536);
        intent.putExtra("RoomInfo_Id", this.f60953e);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/chatroom/ui/RoomUpgradeUI", "doUpgrade", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/chatroom/ui/RoomUpgradeUI", "doUpgrade", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void L6() {
        String stringExtra = getIntent().getStringExtra("room_name");
        this.f60953e = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomUpgradeProductsUI", "the roomName is %s", stringExtra);
        rg0.j1.n().f345592b.a(i61.e1.CTRL_INDEX, this);
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60953e);
        this.f60964s = e2VarG0;
        if (e2VarG0 == null) {
            finish();
        } else {
            this.f60968w = nt0.w1.s().equals(this.f60964s.field_roomowner);
            this.f60969x = !com.tencent.mm.sdk.platformtools.k2.l();
        }
    }

    public final void M6(String str) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        String strF0 = (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) ? null : d3VarN.F0();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strF0)) {
            com.tencent.mm.storage.e2 e2Var = this.f60964s;
            strF0 = e2Var != null ? e2Var.I0(str) : null;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strF0) && d3VarN != null && ((int) d3VarN.f61774x2) > 0) {
            strF0 = d3VarN.k2();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strF0)) {
            strF0 = str;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f60958m, str);
        this.f60959n.setVisibility(0);
        this.f60959n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(this, strF0, (int) this.f60959n.getTextSize()));
    }

    public final void N6() {
        String str = this.f60964s.field_roomowner;
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) > 0) {
            M6(str);
        } else {
            ((nt0.w6) nt0.x7.a()).a(str, this.f60953e, new d8(this, str));
        }
        int iF0 = this.f60964s.F0();
        this.f60960o.setVisibility(0);
        if (iF0 <= 40) {
            this.f60960o.setText(getString(R.string.i71, getString(R.string.i6v)));
        } else {
            this.f60960o.setText(getString(R.string.i71, getString(R.string.i6u)));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.sr;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.i6t);
        setBackBtn(new z7(this));
        this.f60956h = findViewById(R.id.otm);
        this.f60957i = findViewById(R.id.oto);
        this.f60958m = (ImageView) findViewById(R.id.otl);
        this.f60959n = (TextView) findViewById(R.id.otn);
        this.f60960o = (TextView) findViewById(R.id.otj);
        this.f60962q = (TextView) findViewById(R.id.otk);
        TextView textView = (TextView) findViewById(R.id.oti);
        this.f60961p = textView;
        textView.setOnClickListener(new a8(this));
        TextView textView2 = (TextView) findViewById(R.id.h1y);
        this.f60955g = textView2;
        textView2.setOnClickListener(new b8(this));
        if (this.f60968w) {
            this.f60954f = tw4.e1.P(this, null, getString(R.string.ggc), true, true, new e8(this));
            this.f60963r = new km.t(this.f60953e);
            rg0.j1.n().f345592b.g(this.f60963r);
        } else {
            N6();
            if (!this.f60969x) {
                this.f60955g.setVisibility(0);
            }
            this.f60955g.setText(R.string.i6w);
            this.f60961p.setVisibility(8);
            this.f60962q.setVisibility(8);
        }
        if (this.f60969x) {
            this.f60955g.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 400) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RoomUpgradeProductsUI", "onActivityResult unknow request", null);
        } else {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        L6();
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.n().f345592b.d(this.f60963r);
        rg0.j1.n().f345592b.s(i61.e1.CTRL_INDEX, this);
        ProgressDialog progressDialog = this.f60954f;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        boolean booleanExtra;
        if (intent.hasExtra("upgrade_success")) {
            booleanExtra = intent.getBooleanExtra("upgrade_success", false);
        } else {
            if (intent.hasExtra("wizard_activity_result_code") && intent.getIntExtra("wizard_activity_result_code", -1) == -1) {
                K6();
            }
            if (intent.hasExtra("announce_ok")) {
                K6();
            }
            booleanExtra = false;
        }
        if (booleanExtra) {
            L6();
            int intExtra = intent.getIntExtra("left_quota", 0);
            N6();
            this.f60961p.setVisibility(8);
            this.f60966u = intExtra;
            if (intExtra > 0) {
                this.f60962q.setText(getString(R.string.i6z, Integer.valueOf(intExtra)));
            } else {
                this.f60962q.setText(getString(R.string.i70));
            }
            if (!this.f60969x) {
                this.f60955g.setVisibility(0);
            }
            this.f60955g.setText(R.string.i6w);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        ProgressDialog progressDialog = this.f60954f;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            tw4.e1.F(this, getString(R.string.i6y), getString(R.string.yv), false, new f8(this));
            return;
        }
        if (i16 == 0 && i17 == 0 && n1Var.getType() == 519) {
            km.t tVar = (km.t) n1Var;
            this.f60967v = tVar.f291436f;
            this.f60966u = tVar.f291437g;
            N6();
            this.f60962q.setVisibility(0);
            this.f60961p.setText(getString(R.string.i6s));
            int i18 = this.f60966u;
            if (i18 > 0) {
                this.f60962q.setText(getString(R.string.i6z, Integer.valueOf(i18)));
            } else {
                this.f60962q.setText(getString(R.string.i70));
            }
            if (!this.f60969x) {
                this.f60955g.setVisibility(0);
            }
            switch (this.f60967v) {
                case 1:
                case 2:
                case 5:
                    this.f60961p.setVisibility(0);
                    this.f60955g.setText(R.string.i6x);
                    break;
                case 3:
                case 4:
                case 6:
                    this.f60961p.setVisibility(0);
                    this.f60961p.setEnabled(false);
                    this.f60955g.setText(R.string.i6x);
                    break;
                case 7:
                    this.f60961p.setVisibility(8);
                    this.f60955g.setText(R.string.i6w);
                    this.f60961p.setEnabled(false);
                    break;
            }
        }
    }
}
