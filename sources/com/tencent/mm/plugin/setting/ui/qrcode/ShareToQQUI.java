package com.tencent.mm.plugin.setting.ui.qrcode;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import co.a;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ic;
import com.tencent.mm.ui.mmfb.sdk.l;
import hp3.g;
import nt0.w1;
import qo4.q1;
import qp3.f;
import qp3.i;
import qp3.j;
import qp3.k;
import rg0.j1;
import tw4.e1;
import vz0.i0;
import y45.h1;

/* loaded from: classes7.dex */
public class ShareToQQUI extends MMActivity implements u0 {

    /* renamed from: m */
    public static final /* synthetic */ int f150726m = 0;

    /* renamed from: f */
    public EditText f150728f;

    /* renamed from: g */
    public int f150729g;

    /* renamed from: h */
    public l f150730h;

    /* renamed from: e */
    public ProgressDialog f150727e = null;

    /* renamed from: i */
    public boolean f150731i = false;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a55;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.iic);
        this.f150728f = (EditText) findViewById(R.id.cgi);
        TextView textView = (TextView) findViewById(R.id.po1);
        EditText editText = this.f150728f;
        editText.addTextChangedListener(new h1(editText, textView, CdnLogic.kAppTypeNewLife));
        int intExtra = getIntent().getIntExtra("show_to", 2);
        this.f150729g = intExtra;
        if (intExtra == 4) {
            this.f150728f.setText(R.string.ihc);
        } else {
            this.f150728f.setText(R.string.ihe);
        }
        setBackBtn(new f(this));
        addTextOptionMenu(0, getString(R.string.yg), new i(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.d().a(26, this);
        initView();
        if (w1.v()) {
            l lVar = new l();
            String str = (String) j1.u().d().l(65830, null);
            if (str == null) {
                str = "";
            }
            lVar.g(str);
            new i0(lVar, new k(this)).c();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.d().s(26, this);
        l lVar = this.f150730h;
        if (lVar != null) {
            lVar.c(this);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.ShareToQQUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        if (n1Var.getType() != 26) {
            return;
        }
        ProgressDialog progressDialog = this.f150727e;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f150727e = null;
        }
        if (i16 == 4 && i17 == -68) {
            if (x8.K0(str)) {
                str = "error";
            }
            e1.t(this, str, getString(R.string.yv), new j(this), null);
            return;
        }
        if (i16 == 0 && i17 == 0) {
            hideVKB();
            String string = getString(R.string.j3v);
            if (isFinishing()) {
                return;
            }
            a.makeText(this, string, 0).show();
            return;
        }
        this.f150731i = false;
        q1 q1VarA = g.a();
        AppCompatActivity context = getContext();
        ((f7) q1VarA).getClass();
        if (ic.a(context, i16, i17, str, 4)) {
            return;
        }
        a.makeText(this, getString(R.string.j3u, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
    }
}
