package com.tencent.mm.plugin.ipcall.ui;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;
import wq4.ms6;
import wq4.os6;
import wq4.yh3;

/* loaded from: classes7.dex */
public class IPCallPackageUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public ListView f134171e = null;

    /* renamed from: f, reason: collision with root package name */
    public TextView f134172f = null;

    /* renamed from: g, reason: collision with root package name */
    public ProgressDialog f134173g = null;

    /* renamed from: h, reason: collision with root package name */
    public ProgressDialog f134174h = null;

    /* renamed from: i, reason: collision with root package name */
    public f3 f134175i = null;

    /* renamed from: m, reason: collision with root package name */
    public yy2.e f134176m = null;

    /* renamed from: n, reason: collision with root package name */
    public yy2.j f134177n = null;

    /* renamed from: o, reason: collision with root package name */
    public final zy2.e f134178o = new zy2.e();

    public final void K6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallPackageUI", "startGetPackageProductList", null);
        f3 f3Var = this.f134175i;
        if (f3Var != null) {
            f3Var.f134350d = null;
            f3Var.notifyDataSetChanged();
        }
        ListView listView = this.f134171e;
        if (listView != null) {
            listView.setVisibility(8);
        }
        TextView textView = this.f134172f;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ProgressDialog progressDialog = this.f134173g;
        if (progressDialog == null) {
            this.f134173g = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.g3z), true, true, new x2(this));
        } else {
            progressDialog.show();
        }
        this.f134176m = new yy2.e();
        n8.e().g(this.f134176m);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45235bm5;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n8.e().a(831, this);
        n8.e().a(com.tencent.mm.plugin.appbrand.jsapi.bio.soter.k.CTRL_INDEX, this);
        zy2.e eVar = this.f134178o;
        eVar.d();
        eVar.f448206b++;
        eVar.b();
        setMMTitle(R.string.g5v);
        setBackBtn(new w2(this));
        this.f134171e = (ListView) findViewById(R.id.kns);
        f3 f3Var = new f3(this);
        this.f134175i = f3Var;
        this.f134171e.setAdapter((ListAdapter) f3Var);
        this.f134172f = (TextView) findViewById(R.id.kca);
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        n8.e().s(831, this);
        n8.e().s(com.tencent.mm.plugin.appbrand.jsapi.bio.soter.k.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        List<ms6> list;
        LinkedList linkedList;
        ProgressDialog progressDialog = this.f134173g;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f134173g.dismiss();
        }
        ProgressDialog progressDialog2 = this.f134174h;
        if (progressDialog2 != null && progressDialog2.isShowing()) {
            this.f134174h.dismiss();
        }
        if (n1Var instanceof yy2.e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallPackageUI", "onSceneEnd NetSceneIPCallGetPackageProductList errCode:%d, errMsg:%s", Integer.valueOf(i17), str);
            if (i16 != 0 || i17 != 0) {
                co.a.makeText(getContext(), getString(R.string.g3w), 0).show();
                finish();
                return;
            }
            yh3 yh3Var = ((yy2.e) n1Var).f440540e;
            if (yh3Var == null || (linkedList = yh3Var.f415195e) == null || linkedList.size() <= 0) {
                f3 f3Var = this.f134175i;
                f3Var.f134350d = null;
                f3Var.notifyDataSetChanged();
                this.f134172f.setVisibility(0);
                return;
            }
            f3 f3Var2 = this.f134175i;
            f3Var2.f134350d = linkedList;
            f3Var2.notifyDataSetChanged();
            this.f134171e.setVisibility(0);
            return;
        }
        if (!(n1Var instanceof yy2.j)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallPackageUI", "onSceneEnd errCode:%d, errMsg:%s", Integer.valueOf(i17), str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallPackageUI", "onSceneEnd NetSceneIPCallPurchasePackage errCode:%d, errMsg:%s", Integer.valueOf(i17), str);
        zy2.e eVar = this.f134178o;
        eVar.f448210f = i17;
        if (i16 == 0 && i17 == 0) {
            eVar.b();
            co.a.makeText(getContext(), getString(R.string.g5x), 0).show();
            K6();
            return;
        }
        if (i17 != 101) {
            eVar.b();
            co.a.makeText(getContext(), getString(R.string.g5r), 0).show();
            K6();
            return;
        }
        f3 f3Var3 = this.f134175i;
        os6 os6Var = ((yy2.j) n1Var).f440557e;
        String str2 = os6Var != null ? os6Var.f406779d : "";
        f3Var3.getClass();
        if (x8.K0(str2) || (list = f3Var3.f134350d) == null) {
            ms6Var = null;
        } else {
            for (ms6 ms6Var : list) {
                if (ms6Var != null && ms6Var.f405134m.equals(str2)) {
                    break;
                }
            }
            ms6Var = null;
        }
        if (ms6Var != null) {
            tw4.e1.B(getContext(), getContext().getString(R.string.g5t, ms6Var.f405129e, ms6Var.f405128d), getContext().getString(R.string.g5u), getContext().getString(R.string.g4b), getContext().getString(R.string.g5o), false, new z2(this), new a3(this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallPackageUI", "onSceneEnd: proToBuy is null", null);
        eVar.b();
        co.a.makeText(getContext(), getString(R.string.g5r), 0).show();
    }
}
