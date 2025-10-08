package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMClearEditText;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class RegAffiliateAccountUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public boolean f69242e = true;

    /* renamed from: f, reason: collision with root package name */
    public MMClearEditText f69243f;

    /* renamed from: g, reason: collision with root package name */
    public MMClearEditText f69244g;

    /* renamed from: h, reason: collision with root package name */
    public MMClearEditText f69245h;

    /* renamed from: i, reason: collision with root package name */
    public Button f69246i;

    /* renamed from: m, reason: collision with root package name */
    public CheckBox f69247m;

    /* renamed from: n, reason: collision with root package name */
    public Button f69248n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f69249o;

    /* renamed from: p, reason: collision with root package name */
    public int f69250p;

    /* renamed from: q, reason: collision with root package name */
    public String f69251q;

    /* renamed from: r, reason: collision with root package name */
    public String f69252r;

    /* renamed from: s, reason: collision with root package name */
    public String f69253s;

    /* renamed from: t, reason: collision with root package name */
    public String f69254t;

    /* renamed from: u, reason: collision with root package name */
    public String f69255u;

    public static void K6(RegAffiliateAccountUI regAffiliateAccountUI) {
        String str = regAffiliateAccountUI.f69253s;
        int length = str != null ? str.length() : 0;
        if (length < 1 || length > 32 || !regAffiliateAccountUI.f69247m.isChecked()) {
            regAffiliateAccountUI.f69246i.setEnabled(false);
        } else {
            regAffiliateAccountUI.f69246i.setEnabled(true);
        }
    }

    public void L6(c01.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            tw4.e1.i(this, R.string.hwv, R.string.hwx);
            return;
        }
        if (iOrdinal == 1) {
            tw4.e1.i(this, R.string.hww, R.string.hwx);
        } else if (iOrdinal == 2) {
            tw4.e1.i(this, R.string.k69, R.string.hwx);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            tw4.e1.i(this, R.string.k66, R.string.hwx);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cdn;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        if (this.f69242e) {
            View viewFindViewById = findViewById(R.id.kos);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI", "initStepOneView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI", "initStepOneView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f69246i = (Button) findViewById(R.id.kao);
            MMClearEditText mMClearEditText = (MMClearEditText) findViewById(R.id.kbl);
            this.f69243f = mMClearEditText;
            a45.f fVarB = a45.f.b(mMClearEditText);
            fVarB.f1004f = 1;
            fVarB.f1003e = 32;
            fVarB.f999a = false;
            fVarB.d(null);
            this.f69246i.setOnClickListener(new md(this));
            this.f69243f.requestFocus();
            this.f69243f.addTextChangedListener(new nd(this));
            findViewById(R.id.mnq).setOnClickListener(new od(this));
            findViewById(R.id.lrs).setOnClickListener(new pd(this));
            CheckBox checkBox = (CheckBox) findViewById(R.id.lrt);
            this.f69247m = checkBox;
            checkBox.setOnCheckedChangeListener(new qd(this));
            if (this.f69250p == 0) {
                View viewFindViewById2 = findViewById(R.id.o2m);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI", "initStepOneView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI", "initStepOneView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                this.f69247m.setChecked(true);
                this.f69246i.setEnabled(true);
            }
        } else {
            View viewFindViewById3 = findViewById(R.id.kot);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI", "initStepTwoView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI", "initStepTwoView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f69244g = (MMClearEditText) findViewById(R.id.kpr);
            this.f69245h = (MMClearEditText) findViewById(R.id.c_s);
            Button button = (Button) findViewById(R.id.c8v);
            this.f69248n = button;
            button.setEnabled(true);
            this.f69248n.setOnClickListener(new rd(this));
        }
        setBackBtn(new ld(this));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[8];
        objArr[0] = this.f69252r;
        objArr[1] = vn.w0.k();
        objArr[2] = 0;
        objArr[3] = 1;
        objArr[4] = Integer.valueOf(this.f69242e ? 1005 : 1006);
        objArr[5] = 0;
        objArr[6] = null;
        objArr[7] = Integer.valueOf(this.f69250p);
        g0Var.c(23530, objArr);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 702 && i17 == -1) {
            setResult(-1, intent);
            finish();
            return;
        }
        if (((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ba(this, i16, i17, intent) != null) {
            String str = vj0.b.j() + "temp.avatar";
            rt.k0 k0Var = (rt.k0) bv4.n0.c(rt.k0.class);
            td tdVar = new td(this, str);
            ((com.tencent.mm.feature.avatar.k0) k0Var).getClass();
            new com.tencent.mm.modelavatar.p0(str, tdVar).a();
            this.f69249o = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.f46576zq), true, true, null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f69250p = getIntent().getIntExtra("RegScene", 0);
        this.f69251q = getIntent().getStringExtra("RegTicket");
        this.f69252r = getIntent().getStringExtra("sessionID");
        this.f69253s = getIntent().getStringExtra("NickName");
        this.f69254t = getIntent().getStringExtra("AvatarFileID");
        this.f69255u = getIntent().getStringExtra("AvatarAESKey");
        this.f69242e = getIntent().getBooleanExtra("STEP_ONE", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegAffiliateAccountUI", "regScene:%d", Integer.valueOf(this.f69250p));
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        finish();
        return false;
    }
}
