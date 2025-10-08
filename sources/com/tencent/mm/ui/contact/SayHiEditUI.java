package com.tencent.mm.ui.contact;

import android.app.ProgressDialog;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class SayHiEditUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public MMEditText f193609e;

    /* renamed from: f */
    public ProgressDialog f193610f = null;

    public static void K6(SayHiEditUI sayHiEditUI) {
        sayHiEditUI.getClass();
        xc3.r.INSTANCE.j6(2, 1, 5);
        String stringExtra = sayHiEditUI.getIntent().getStringExtra("Contact_User");
        int intExtra = sayHiEditUI.getIntent().getIntExtra("Contact_Scene", 18);
        String stringExtra2 = sayHiEditUI.getIntent().getStringExtra("AntispamTicket");
        LinkedList linkedList = new LinkedList();
        linkedList.add(stringExtra);
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(Integer.valueOf(intExtra));
        LinkedList linkedList3 = new LinkedList();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
            linkedList3.add(stringExtra2);
        }
        String strTrim = sayHiEditUI.f193609e.getText().toString().trim();
        if (strTrim.length() > 50) {
            strTrim = strTrim.substring(0, 50);
        }
        xp4.d4 d4Var = new xp4.d4(sayHiEditUI.getContext(), null);
        d4Var.f425932q = strTrim;
        d4Var.g(linkedList, linkedList2);
        sayHiEditUI.f193610f = tw4.e1.P(sayHiEditUI.getContext(), sayHiEditUI.getString(R.string.yv), sayHiEditUI.getString(R.string.iin), true, true, new z8(sayHiEditUI, d4Var));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.chh;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        MMEditText mMEditText = (MMEditText) findViewById(R.id.m9y);
        this.f193609e = mMEditText;
        mMEditText.requestFocus();
        this.f193609e.addTextChangedListener(new a9(null));
        this.f193609e.setOnEditorActionListener(new w8(this));
        a45.f fVarB = a45.f.b(this.f193609e);
        fVarB.f1004f = 0;
        fVarB.f1003e = 100;
        fVarB.d(null);
        addTextOptionMenu(0, getString(R.string.ya), new x8(this), null, com.tencent.mm.ui.xa.GREEN);
        setBackBtn(new y8(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        nt0.n8.e().a(30, this);
        setMMTitle(R.string.h6c);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        nt0.n8.e().s(30, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        tl.a aVarB;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiEditUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        try {
            ProgressDialog progressDialog = this.f193610f;
            if (progressDialog != null) {
                progressDialog.dismiss();
                this.f193610f = null;
            }
            boolean z16 = true;
            if (i17 == -34 || i17 == -24) {
                co.a.makeText(this, R.string.h6g, 0).show();
            } else if (i17 != -22) {
                z16 = false;
            } else {
                co.a.makeText(this, R.string.h6d, 0).show();
            }
            if (z16) {
                return;
            }
            if (i16 == 0 && i17 == 0) {
                tw4.e1.S(this, getString(R.string.bb2));
                finish();
                return;
            }
            String str2 = "";
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && ((aVarB = tl.a.b(str)) == null || (str2 = aVarB.f365352b) == null)) {
                str2 = str;
            }
            if (i16 == 4 && i17 == -24 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                ((em.a) ((em.k) bv4.n0.c(em.k.class))).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, str);
            } else if (i17 != -101 || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                co.a.makeText(this, R.string.h6e, 0).show();
            } else {
                tw4.e1.x(this, str2, getString(R.string.yv), getString(R.string.x1), null);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SayHiEditUI", "exception in onSceneEnd : " + e16.getMessage(), null);
        }
    }
}
