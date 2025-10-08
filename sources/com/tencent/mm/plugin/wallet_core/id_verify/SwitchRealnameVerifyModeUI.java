package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.aa;
import com.tencent.mm.plugin.wallet_core.ui.ca;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.dz;

/* loaded from: classes10.dex */
public class SwitchRealnameVerifyModeUI extends WalletBaseUI implements View.OnClickListener {

    /* renamed from: g, reason: collision with root package name */
    public View f169189g;

    /* renamed from: h, reason: collision with root package name */
    public View f169190h;

    /* renamed from: i, reason: collision with root package name */
    public View f169191i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f169192m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f169193n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f169194o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f169195p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f169196q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f169197r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f169198s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f169199t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f169200u;

    /* renamed from: v, reason: collision with root package name */
    public String f169201v;

    /* renamed from: w, reason: collision with root package name */
    public String f169202w;

    /* renamed from: x, reason: collision with root package name */
    public String f169203x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f169204y;

    /* renamed from: e, reason: collision with root package name */
    public final int f169187e = 500;

    /* renamed from: f, reason: collision with root package name */
    public long f169188f = 0;

    /* renamed from: z, reason: collision with root package name */
    public int f169205z = 0;
    public boolean A = false;
    public final ca B = new ca();
    public boolean C = false;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean L6(boolean r23) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 922
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.id_verify.SwitchRealnameVerifyModeUI.L6(boolean):boolean");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45616d82;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws JSONException, Resources.NotFoundException {
        setMMTitle("");
        this.f169189g = findViewById(R.id.nu7);
        this.f169190h = findViewById(R.id.nu8);
        this.f169191i = findViewById(R.id.nu9);
        this.f169190h.setOnClickListener(this);
        this.f169189g.setOnClickListener(this);
        this.f169191i.setOnClickListener(this);
        this.f169192m = (TextView) findViewById(R.id.aho);
        this.f169193n = (TextView) findViewById(R.id.ahn);
        this.f169194o = (TextView) findViewById(R.id.ahs);
        this.f169195p = (TextView) findViewById(R.id.ahr);
        this.f169196q = (TextView) findViewById(R.id.dlr);
        this.f169197r = (TextView) findViewById(R.id.m9d);
        this.f169199t = (TextView) findViewById(R.id.ox7);
        this.f169200u = (TextView) findViewById(R.id.ox6);
        TextView textView = (TextView) findViewById(R.id.f43390nu3);
        this.f169198s = textView;
        if (this.A) {
            textView.setText(R.string.kxa);
        }
        L6(false);
        pf4.e eVar = new pf4.e("");
        addSceneEndListener(1666);
        doSceneProgress(eVar);
        setBackBtn(new p0(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1) {
            ca caVar = this.B;
            if (i17 == -1) {
                caVar.a(intent);
                return;
            }
            aa aaVar = caVar.f170150g;
            if (aaVar != null) {
                aaVar.cancel();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/SwitchRealnameVerifyModeUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (System.currentTimeMillis() - this.f169188f <= this.f169187e) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SwitchRealnameVerifyModeUI", "process pass", null);
            ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/SwitchRealnameVerifyModeUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f169188f = System.currentTimeMillis();
        this.B.d(new r0(this, view), this.C);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/SwitchRealnameVerifyModeUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public void onClickImp(View view) {
        int id6 = view.getId();
        com.tencent.mm.wallet_core.h process = getProcess();
        if (process != null) {
            Bundle bundle = process.f200444c;
            if (id6 == R.id.nu7) {
                com.tencent.mm.wallet_core.ui.r1.t0(15, 1, x8.i1(), this.f169205z);
                if (bundle.getInt("realname_scene") == 1) {
                    if (getIntent() == null) {
                        tw4.e1.F(this, x8.K0("") ? getString(R.string.l0g) : "", null, false, new t0(this));
                        return;
                    } else {
                        addSceneEndListener(580);
                        doSceneForceProgress(new jf4.d(getIntent().getStringExtra("appId"), getIntent().getStringExtra("timeStamp"), getIntent().getStringExtra("nonceStr"), getIntent().getStringExtra("packageExt"), getIntent().getStringExtra("signtype"), getIntent().getStringExtra("paySignature"), getIntent().getStringExtra("url"), 8, "idCardRealnameVerify", getIntent().getIntExtra("pay_channel", 0)));
                        return;
                    }
                }
                bundle.putInt("real_name_verify_mode", 1);
            } else if (id6 == R.id.nu8) {
                com.tencent.mm.wallet_core.ui.r1.t0(17, 1, x8.i1(), this.f169205z);
                bundle.putInt("real_name_verify_mode", 2);
            } else if (id6 == R.id.nu9) {
                com.tencent.mm.wallet_core.ui.r1.t0(16, 1, x8.i1(), this.f169205z);
                if (this.f169204y && !x8.K0(this.f169203x)) {
                    tw4.e1.D(this, this.f169203x, "", this.f169202w, false, new s0(this, process));
                    return;
                } else {
                    bundle.putInt("real_name_verify_mode", 3);
                    bundle.putString("verify_card_flag", "1");
                }
            }
            com.tencent.mm.wallet_core.a.d(this, bundle);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException, Resources.NotFoundException {
        super.onCreate(bundle);
        if (getIntent().getExtras().getBoolean("is_from_new_cashier") && getProcess() == null) {
            boolean z16 = getIntent().getExtras().getBoolean("key_process_is_end");
            boolean z17 = getIntent().getExtras().getBoolean("key_process_is_stay");
            if (z16 && !z17) {
                finish();
            }
        }
        this.A = getInput().getBoolean("key_from_set_pwd", false);
        initView();
        getProcess();
        this.f169205z = getInput().getInt("entry_scene", this.f169205z);
        com.tencent.mm.wallet_core.ui.r1.t0(13, 1, x8.i1(), this.f169205z);
        if (this.A) {
            setMMTitle(R.string.kx_);
        }
        this.B.f170149f = new o0(this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.B.getClass();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            com.tencent.mm.wallet_core.h process = getProcess();
            if (process != null) {
                com.tencent.mm.wallet_core.ui.r1.t0(14, 1, x8.i1(), this.f169205z);
                process.c(this, 0);
                return true;
            }
            finish();
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.B.b();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.B.c();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws JSONException, Resources.NotFoundException {
        if (n1Var instanceof jf4.d) {
            if (i16 == 0 && i17 == 0) {
                jf4.d dVar = (jf4.d) n1Var;
                mq4.x.f306284a = dVar.K();
                removeSceneEndListener(580);
                String str2 = ((dz) dVar.f279658e.f66621b.f66604a).f397777f;
                com.tencent.mm.wallet_core.h process = getProcess();
                if (process != null) {
                    Bundle bundle = process.f200444c;
                    bundle.putInt("real_name_verify_mode", 1);
                    com.tencent.mm.wallet_core.a.d(this, bundle);
                }
                return true;
            }
        } else if (n1Var instanceof pf4.e) {
            removeSceneEndListener(1666);
            L6(true);
            pf4.e eVar = (pf4.e) n1Var;
            this.C = eVar.f326923g;
            com.tencent.mm.wallet_core.model.p0 p0Var = eVar.f326924h;
            if (p0Var != null) {
                p0Var.g(this, new q0(this));
                return true;
            }
        }
        return false;
    }
}
