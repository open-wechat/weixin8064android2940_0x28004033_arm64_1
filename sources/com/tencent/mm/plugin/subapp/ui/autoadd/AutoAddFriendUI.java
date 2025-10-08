package com.tencent.mm.plugin.subapp.ui.autoadd;

import android.os.Bundle;
import android.util.SparseIntArray;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.zero.a;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import eo4.e;
import lv0.b0;
import nt0.n8;
import nt0.w1;
import rg0.j1;
import s53.h0;
import u24.b;
import u24.c;
import wq4.pw2;

/* loaded from: classes9.dex */
public class AutoAddFriendUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public MMSwitchBtn f162262e = null;

    /* renamed from: f, reason: collision with root package name */
    public TextView f162263f = null;

    /* renamed from: g, reason: collision with root package name */
    public MMSwitchBtn f162264g = null;

    /* renamed from: h, reason: collision with root package name */
    public final SparseIntArray f162265h = new SparseIntArray();

    /* renamed from: i, reason: collision with root package name */
    public int f162266i;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44256iw;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        int iO;
        this.f162262e = (MMSwitchBtn) findViewById(R.id.k6k);
        this.f162263f = (TextView) findViewById(R.id.a9a);
        this.f162264g = (MMSwitchBtn) findViewById(R.id.a9_);
        this.f162262e.setCheck((this.f162266i & 32) != 0);
        String strD = ((a) ((e) j1.s(e.class))).b().d("AutoAddFriendShow");
        if (x8.K0(strD)) {
            strD = "0";
        }
        try {
            iO = x8.O(strD, 0);
        } catch (Exception unused) {
            iO = 0;
        }
        if (iO == 1) {
            this.f162264g.setCheck((this.f162266i & 2097152) != 0);
            this.f162264g.setSwitchListener(new u24.a(this));
        } else {
            this.f162263f.setVisibility(8);
            this.f162264g.setVisibility(8);
        }
        this.f162262e.setSwitchListener(new b(this));
        setBackBtn(new c(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.a6t);
        this.f162266i = w1.q();
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        n8.b().q().w(7, Integer.valueOf(this.f162266i));
        int i16 = 0;
        while (true) {
            SparseIntArray sparseIntArray = this.f162265h;
            if (i16 >= sparseIntArray.size()) {
                sparseIntArray.clear();
                return;
            }
            int iKeyAt = sparseIntArray.keyAt(i16);
            int iValueAt = sparseIntArray.valueAt(i16);
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = iKeyAt;
            pw2Var.f407715e = iValueAt;
            ((b0) n8.b().x()).f(new h0(23, pw2Var));
            i16++;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
