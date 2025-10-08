package com.tencent.mm.plugin.remittance.bankcard.ui;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import je0.c;
import tw4.a;
import uk3.f;
import vk3.j;
import xk3.o0;
import xk3.p0;
import xk3.q0;
import xk3.r0;

@a(19)
/* loaded from: classes4.dex */
public class BankRemitDetailUI extends BankRemitBaseUI {

    /* renamed from: f */
    public ImageView f147194f;

    /* renamed from: g */
    public ImageView f147195g;

    /* renamed from: h */
    public TextView f147196h;

    /* renamed from: i */
    public TextView f147197i;

    /* renamed from: m */
    public TextView f147198m;

    /* renamed from: n */
    public TextView f147199n;

    /* renamed from: o */
    public View f147200o;

    /* renamed from: p */
    public View f147201p;

    /* renamed from: q */
    public LinearLayout f147202q;

    /* renamed from: r */
    public ViewGroup f147203r;

    /* renamed from: s */
    public String f147204s;

    /* renamed from: t */
    public int f147205t;

    @Override // com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBaseUI
    public void L6() {
        getSupportActionBar().w(new ColorDrawable(getResources().getColor(R.color.aaw)));
        View viewJ = getSupportActionBar().j();
        if (viewJ != null) {
            View viewFindViewById = viewJ.findViewById(R.id.d0v);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(getResources().getColor(R.color.ta));
            }
            View viewFindViewById2 = viewJ.findViewById(android.R.id.text1);
            if (viewFindViewById2 != null && (viewFindViewById2 instanceof TextView)) {
                ((TextView) viewFindViewById2).setTextColor(getResources().getColor(R.color.a0c));
            }
        }
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.aaw));
        getWindow().getDecorView().setSystemUiVisibility(8192);
        getContentView().setFitsSystemWindows(true);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.js;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f147194f = (ImageView) findViewById(R.id.axl);
        this.f147195g = (ImageView) findViewById(R.id.axm);
        this.f147196h = (TextView) findViewById(R.id.axw);
        this.f147197i = (TextView) findViewById(R.id.axx);
        this.f147198m = (TextView) findViewById(R.id.axi);
        this.f147199n = (TextView) findViewById(R.id.axj);
        this.f147200o = findViewById(R.id.axq);
        this.f147201p = findViewById(R.id.axr);
        this.f147202q = (LinearLayout) findViewById(R.id.axb);
        this.f147203r = (ViewGroup) findViewById(R.id.axg);
        if (this.f147205t != 1) {
            ((Button) findViewById(R.id.axe)).setOnClickListener(new p0(this));
            return;
        }
        View viewFindViewById = findViewById(R.id.axf);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitDetailUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitDetailUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addSceneEndListener(1579);
        this.f147204s = getIntent().getStringExtra("key_transfer_bill_id");
        int intExtra = getIntent().getIntExtra("key_enter_scene", 0);
        this.f147205t = intExtra;
        m2.j("MicroMsg.BankRemitDetailUI", "billId: %s, enterScene: %s", this.f147204s, Integer.valueOf(intExtra));
        initView();
        m2.j("MicroMsg.BankRemitDetailUI", "do query detail", null);
        doSceneProgress(new j(this.f147204s));
        if (this.f147205t == 0) {
            showHomeBtn(false);
            enableBackMenu(false);
            setMMTitle(R.string.ae8);
        } else {
            showHomeBtn(true);
            enableBackMenu(true);
            setMMTitle(R.string.ae7);
        }
        setBackBtn(new o0(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1579);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof j) {
            j jVar = (j) n1Var;
            jVar.R(new r0(this, jVar));
            jVar.M(new q0(this, jVar));
            if (jVar.f200674i) {
                m2.e("MicroMsg.BankRemitDetailUI", "net error: %s", jVar);
                co.a.makeText(this, R.string.adu, 1).show();
            }
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(f.class);
    }
}
