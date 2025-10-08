package com.tencent.mm.plugin.setting.ui.qrcode;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ic;
import hp3.g;
import nt0.w1;
import nv0.a;
import qo4.q1;
import qp3.m;
import qp3.n;
import qp3.o;
import qp3.s;
import rg0.j1;
import tw4.e1;
import v80.q2;
import w80.a2;
import w80.n2;
import x61.r0;

/* loaded from: classes6.dex */
public class ShowQRCodeStep1UI extends MMActivity implements u0 {

    /* renamed from: e, reason: collision with root package name */
    public ProgressDialog f150732e = null;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f150733f = null;

    /* renamed from: g, reason: collision with root package name */
    public int f150734g = 1;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f150735h = null;

    public void K6() {
        ((q2) ((n2) n0.c(n2.class))).getClass();
        a aVar = new a(w1.s(), x8.q1((Integer) j1.u().d().l(66561, null)), 0);
        j1.d().g(aVar);
        this.f150732e = e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.f48759ih3), true, true, new s(this, aVar));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cne;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.iic);
        this.f150733f = (ImageView) findViewById(R.id.f43092ml4);
        this.f150734g = getIntent().getIntExtra("show_to", 1);
        TextView textView = (TextView) findViewById(R.id.mvq);
        int i16 = this.f150734g;
        if (i16 == 3) {
            textView.setText(getString(R.string.ih8, getString(R.string.ihb)));
        } else if (i16 == 4) {
            textView.setText(getString(R.string.ih8, getString(R.string.ih9)));
        } else if (i16 == 2) {
            textView.setText(getString(R.string.ih8, getString(R.string.iha)));
        } else {
            textView.setText(getString(R.string.ih8, getString(R.string.ih_)));
        }
        K6();
        setBackBtn(new m(this));
        addIconOptionMenu(0, R.raw.icons_outlined_more, new n(this));
        ((Button) findViewById(R.id.f43093ml5)).setOnClickListener(new o(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        j1.d().a(r0.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.d().s(r0.CTRL_INDEX, this);
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.ShowQRCodeStep1UI", "onSceneEnd: errType = %d errCode = %d errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        ProgressDialog progressDialog = this.f150732e;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f150732e = null;
        }
        q1 q1VarA = g.a();
        AppCompatActivity context = getContext();
        ((f7) q1VarA).getClass();
        if (ic.a(context, i16, i17, str, 7)) {
            return;
        }
        if (i16 != 0 || i17 != 0) {
            co.a.makeText(this, getString(R.string.fds, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
            return;
        }
        byte[] bArr = ((a) ((a2) n1Var)).f314791h;
        this.f150735h = bArr;
        this.f150733f.setImageBitmap(x.C(bArr));
    }
}
