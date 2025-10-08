package com.tencent.mm.plugin.fts.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class FTSTalkerMessageUI extends FTSBaseUI {

    /* renamed from: p, reason: collision with root package name */
    public String f129676p;

    /* renamed from: q, reason: collision with root package name */
    public String f129677q;

    /* renamed from: r, reason: collision with root package name */
    public int f129678r;

    /* renamed from: s, reason: collision with root package name */
    public y2 f129679s;

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public c0 L6(t0 t0Var) {
        if (this.f129679s == null) {
            this.f129679s = new y2(this, this.f129676p, this.f129678r);
        }
        return this.f129679s;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void O6() {
        this.f129676p = getIntent().getStringExtra("key_talker_query");
        this.f129677q = getIntent().getStringExtra("key_query");
        this.f129678r = getIntent().getIntExtra("Search_Scene", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSTalkerMessageUI", "initSearchData query=%s talkerQuery=%s", this.f129677q, this.f129676p);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bd6;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).f129535c = true;
        a3 a3Var = new a3(this, null);
        a3Var.f129703d = this.f129676p;
        ArrayList arrayList = new ArrayList();
        arrayList.add(a3Var);
        String str = this.f129677q;
        this.f129597n = str;
        this.f129595i.getFtsEditText().n(str, arrayList);
        U6();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f129679s.g();
        ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).g();
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        super.p2(str2, str2, list, nVar);
    }
}
