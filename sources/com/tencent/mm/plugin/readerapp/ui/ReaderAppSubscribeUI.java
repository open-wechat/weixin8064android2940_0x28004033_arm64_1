package com.tencent.mm.plugin.readerapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import gh3.i;
import gh3.j;
import gh3.k;
import gh3.m;
import lv0.b0;
import r53.i3;
import rg0.j1;
import s53.h0;
import ur.d;
import vr.v1;
import wq4.zd4;

/* loaded from: classes4.dex */
public class ReaderAppSubscribeUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public ListView f145837e;

    /* renamed from: f, reason: collision with root package name */
    public m f145838f;

    public final void K6(int i16) {
        j1.u().d().w(868518889, Integer.valueOf(i16));
        zd4 zd4Var = new zd4();
        zd4Var.f415948d = i16;
        ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(43, zd4Var));
        Intent intent = new Intent();
        intent.putExtra("Contact_User", "newsapp");
        intent.addFlags(67108864);
        ((d) ((v1) n0.c(v1.class))).f375172d.i(intent, this);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cc9;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f145838f = new m(this, x8.q1((Integer) j1.u().d().l(868518889, null)));
        ListView listView = (ListView) findViewById(R.id.ljr);
        this.f145837e = listView;
        listView.setAdapter((ListAdapter) this.f145838f);
        this.f145837e.setOnItemClickListener(new i(this));
        this.f145838f.notifyDataSetChanged();
        setBackBtn(new j(this));
        setToTop(new k(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.u().d().w(868518890, "in");
        setMMTitle(R.string.bga);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        m mVar = this.f145838f;
        if (mVar == null) {
            return true;
        }
        K6(mVar.f247181f);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f145838f.notifyDataSetChanged();
    }
}
