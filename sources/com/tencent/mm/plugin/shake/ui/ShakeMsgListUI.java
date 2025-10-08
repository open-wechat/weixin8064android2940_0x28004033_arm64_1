package com.tencent.mm.plugin.shake.ui;

import android.content.ContentValues;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.m5;
import tw4.t4;

/* loaded from: classes9.dex */
public class ShakeMsgListUI extends MMActivity {

    /* renamed from: f */
    public a0 f152351f;

    /* renamed from: g */
    public ListView f152352g;

    /* renamed from: h */
    public TextView f152353h;

    /* renamed from: o */
    public int f152357o;

    /* renamed from: p */
    public long f152358p;

    /* renamed from: e */
    public eq3.u f152350e = null;

    /* renamed from: i */
    public int f152354i = 0;

    /* renamed from: m */
    public int f152355m = 0;

    /* renamed from: n */
    public int f152356n = 0;

    /* renamed from: q */
    public final t4 f152359q = new i0(this);

    public final void K6() {
        this.f152353h.setText(R.string.j2y);
        this.f152353h.setVisibility(0);
        enableOptionMenu(false);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cmo;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(getIntent().getStringExtra("shake_msg_list_title"));
        setBackBtn(new b0(this));
        addTextOptionMenu(0, getString(R.string.sl), new e0(this));
        this.f152353h = (TextView) findViewById(R.id.dfo);
        if (this.f152355m == 0) {
            K6();
        }
        this.f152352g = (ListView) findViewById(R.id.mr8);
        View viewInflate = getLayoutInflater().inflate(R.layout.chj, (ViewGroup) null);
        viewInflate.setOnClickListener(new f0(this, viewInflate));
        int i16 = this.f152355m;
        if (i16 > 0 && this.f152354i < i16) {
            this.f152352g.addFooterView(viewInflate);
        }
        a0 a0Var = new a0(this);
        this.f152351f = a0Var;
        a0Var.f152485q = this.f152354i;
        this.f152352g.setAdapter((ListAdapter) a0Var);
        this.f152352g.setOnItemClickListener(new g0(this));
        this.f152352g.setOnItemLongClickListener(new h0(this, new m5(this)));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getIntent().getIntExtra("shake_msg_type", 0);
        eq3.u uVarSa = eq3.h0.sa();
        this.f152350e = uVarSa;
        int iX0 = uVarSa.x0();
        this.f152356n = iX0;
        if (iX0 == 0) {
            iX0 = 8;
        }
        this.f152354i = iX0;
        this.f152355m = this.f152350e.getCount();
        int intExtra = getIntent().getIntExtra("shake_msg_from", 1);
        this.f152357o = intExtra;
        if (intExtra == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11313, Integer.valueOf(this.f152356n), f1.a());
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11315, Integer.valueOf(this.f152356n), f1.a());
        }
        eq3.u uVar = this.f152350e;
        uVar.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 1);
        uVar.f223181d.e(uVar.getTableName(), contentValues, "status!=? ", new String[]{"1"});
        initView();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        this.f152358p = ((eq3.t) this.f152351f.getItem(adapterContextMenuInfo.position)).field_svrid;
        contextMenu.add(adapterContextMenuInfo.position, 0, 0, R.string.t0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f152351f.c();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f152355m != this.f152350e.getCount()) {
            int count = this.f152350e.getCount();
            this.f152355m = count;
            if (count == 0) {
                K6();
            }
            this.f152351f.q();
        }
        this.f152351f.notifyDataSetChanged();
    }
}
