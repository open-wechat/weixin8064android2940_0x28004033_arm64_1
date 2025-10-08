package com.tencent.mm.plugin.fts.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class FTSConvMessageUI extends FTSBaseUI {

    /* renamed from: p, reason: collision with root package name */
    public String f129646p;

    /* renamed from: q, reason: collision with root package name */
    public String f129647q;

    /* renamed from: r, reason: collision with root package name */
    public int f129648r;

    /* renamed from: s, reason: collision with root package name */
    public t1 f129649s;

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, q35.m
    public boolean G0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public c0 L6(t0 t0Var) {
        if (this.f129649s == null) {
            this.f129649s = new t1(t0Var, this.f129646p, this.f129648r);
        }
        return this.f129649s;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public String N6() {
        return getString(R.string.f48741ie2);
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void O6() {
        this.f129646p = getIntent().getStringExtra("key_conv");
        this.f129647q = getIntent().getStringExtra("key_query");
        this.f129648r = getIntent().getIntExtra("Search_Scene", 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bbx;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v1 v1Var = new v1(this, null);
        v1Var.f129864d = es2.n.d(this.f129646p);
        ArrayList arrayList = new ArrayList();
        arrayList.add(v1Var);
        String str = this.f129647q;
        this.f129597n = str;
        this.f129595i.getFtsEditText().n(str, arrayList);
        U6();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f129649s.g();
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        super.p2(str2, str2, list, nVar);
    }
}
