package com.tencent.mm.plugin.soter.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import k14.f;
import k14.g;
import k14.h;
import k14.i;
import k14.j;
import k14.k;
import k14.l;
import k14.n;

/* loaded from: classes15.dex */
public class SoterTestUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public Button f161870e = null;

    /* renamed from: f, reason: collision with root package name */
    public Button f161871f = null;

    /* renamed from: g, reason: collision with root package name */
    public Button f161872g = null;

    /* renamed from: h, reason: collision with root package name */
    public Button f161873h = null;

    /* renamed from: i, reason: collision with root package name */
    public Button f161874i = null;

    /* renamed from: m, reason: collision with root package name */
    public Button f161875m = null;

    /* renamed from: n, reason: collision with root package name */
    public Button f161876n = null;

    /* renamed from: o, reason: collision with root package name */
    public Button f161877o = null;

    /* renamed from: p, reason: collision with root package name */
    public TextView f161878p = null;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cva;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f161870e = (Button) findViewById(R.id.f43284ne5);
        this.f161871f = (Button) findViewById(R.id.f43279ne0);
        this.f161872g = (Button) findViewById(R.id.f43283ne4);
        this.f161873h = (Button) findViewById(R.id.f43281ne2);
        this.f161874i = (Button) findViewById(R.id.ndz);
        this.f161875m = (Button) findViewById(R.id.f43282ne3);
        this.f161876n = (Button) findViewById(R.id.f43280ne1);
        this.f161877o = (Button) findViewById(R.id.ndy);
        this.f161878p = (TextView) findViewById(R.id.m1x);
        this.f161870e.setOnClickListener(new f(this));
        this.f161871f.setOnClickListener(new g(this));
        this.f161872g.setOnClickListener(new h(this));
        this.f161873h.setOnClickListener(new i(this));
        this.f161874i.setOnClickListener(new j(this));
        this.f161875m.setOnClickListener(new k(this));
        this.f161876n.setOnClickListener(new l(this));
        this.f161877o.setOnClickListener(new n(this));
    }
}
