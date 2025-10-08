package com.tencent.mm.plugin.shake.ui;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.m5;
import tw4.t4;

/* loaded from: classes9.dex */
public class ShakeTvHistoryListUI extends MMActivity {

    /* renamed from: e */
    public e1 f152467e;

    /* renamed from: f */
    public ListView f152468f;

    /* renamed from: g */
    public String f152469g;

    /* renamed from: h */
    public final t4 f152470h = new c1(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cmv;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.j3m);
        setBackBtn(new w0(this));
        addTextOptionMenu(0, getString(R.string.sl), new z0(this));
        this.f152468f = (ListView) findViewById(R.id.ms9);
        e1 e1Var = new e1(this, this);
        this.f152467e = e1Var;
        this.f152468f.setAdapter((ListAdapter) e1Var);
        this.f152468f.setOnItemClickListener(new a1(this));
        this.f152468f.setOnItemLongClickListener(new b1(this, new m5(this)));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        this.f152469g = ((jq3.h0) this.f152467e.getItem(adapterContextMenuInfo.position)).field_username;
        contextMenu.add(adapterContextMenuInfo.position, 0, 0, R.string.t0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f152467e.c();
        super.onDestroy();
    }
}
