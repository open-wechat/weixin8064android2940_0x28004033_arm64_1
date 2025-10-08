package com.tencent.mm.plugin.fts.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class FTSConvTalkerMessageUI extends FTSBaseUI {

    /* renamed from: p, reason: collision with root package name */
    public String f129650p;

    /* renamed from: q, reason: collision with root package name */
    public String f129651q;

    /* renamed from: r, reason: collision with root package name */
    public String f129652r;

    /* renamed from: s, reason: collision with root package name */
    public String f129653s;

    /* renamed from: t, reason: collision with root package name */
    public int f129654t;

    /* renamed from: u, reason: collision with root package name */
    public int f129655u;

    /* renamed from: v, reason: collision with root package name */
    public w1 f129656v;

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public c0 L6(t0 t0Var) {
        if (this.f129656v == null) {
            this.f129656v = new w1(this, this.f129652r, this.f129650p, this.f129651q, this.f129655u, this.f129654t);
        }
        return this.f129656v;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void O6() {
        this.f129651q = getIntent().getStringExtra("key_conv");
        this.f129652r = getIntent().getStringExtra("key_talker");
        this.f129653s = getIntent().getStringExtra("key_query");
        this.f129650p = getIntent().getStringExtra("key_talker_query");
        this.f129654t = getIntent().getIntExtra("detail_type", 1);
        this.f129655u = getIntent().getIntExtra("Search_Scene", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSConvTalkerMessageUI", "initSearchData query=%s talker=%s conversation=%s showType=%d", this.f129653s, this.f129652r, this.f129651q, Integer.valueOf(this.f129654t));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bd6;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).f129535c = true;
        y1 y1Var = new y1(this, null);
        y1Var.f130003d = this.f129650p;
        y1 y1Var2 = new y1(this, null);
        y1Var2.f130003d = ">";
        y1 y1Var3 = new y1(this, null);
        y1Var3.f130003d = es2.n.d(this.f129651q);
        ArrayList arrayList = new ArrayList();
        if (this.f129654t == 2) {
            arrayList.add(y1Var);
            arrayList.add(y1Var2);
            arrayList.add(y1Var3);
        } else {
            arrayList.add(y1Var3);
            arrayList.add(y1Var2);
            arrayList.add(y1Var);
        }
        String str = this.f129653s;
        this.f129597n = str;
        this.f129595i.getFtsEditText().n(str, arrayList);
        U6();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        super.p2(str2, str2, list, nVar);
    }
}
