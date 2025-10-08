package com.tencent.mm.plugin.shake.ui;

import android.content.ContentValues;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.m9;
import com.tencent.mm.storage.n9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.m5;
import tw4.c6;
import tw4.t4;

/* loaded from: classes7.dex */
public class ShakeSayHiListUI extends MMActivity {

    /* renamed from: f */
    public g f152461f;

    /* renamed from: g */
    public ListView f152462g;

    /* renamed from: m */
    public long f152465m;

    /* renamed from: e */
    public n9 f152460e = null;

    /* renamed from: h */
    public int f152463h = 0;

    /* renamed from: i */
    public int f152464i = 0;

    /* renamed from: n */
    public final t4 f152466n = new k0(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bps;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewInflate = getLayoutInflater().inflate(R.layout.chj, (ViewGroup) null);
        this.f152462g = (ListView) findViewById(R.id.m_0);
        viewInflate.setOnClickListener(new l0(this, viewInflate));
        addTextOptionMenu(0, getString(R.string.sl), new o0(this));
        if (this.f152464i == 0) {
            TextView textView = (TextView) findViewById(R.id.dfo);
            textView.setText(R.string.i8k);
            textView.setVisibility(0);
            enableOptionMenu(false);
        }
        int i16 = this.f152464i;
        if (i16 > 0 && this.f152463h < i16) {
            this.f152462g.addFooterView(viewInflate);
        }
        g gVar = new g(this, this.f152460e, this.f152463h);
        this.f152461f = gVar;
        gVar.f152516s = new p0(this);
        gVar.f152515r = new q0(this);
        gVar.f152517t = new r0(this);
        this.f152462g.setAdapter((ListAdapter) gVar);
        this.f152462g.setOnItemClickListener(new s0(this));
        this.f152462g.setOnItemLongClickListener(new t0(this, new m5(this)));
        setBackBtn(new u0(this));
        setToTop(new v0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getIntExtra("IntentSayHiType", 1) == 1) {
            this.f152460e = yv0.w.ga();
            setMMTitle(R.string.i8j);
        } else {
            setMMTitle(R.string.i8h);
        }
        int iS0 = this.f152460e.S0();
        if (iS0 == 0) {
            iS0 = 8;
        }
        this.f152463h = iS0;
        this.f152464i = this.f152460e.getCount();
        n9 n9Var = this.f152460e;
        n9Var.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 4);
        if (n9Var.f183653d.e(n9Var.getTableName(), contentValues, "status!=? ", new String[]{"4"}) != 0) {
            n9Var.doNotify();
        }
        initView();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        this.f152465m = ((m9) this.f152461f.getItem(adapterContextMenuInfo.position)).field_svrid;
        contextMenu.add(adapterContextMenuInfo.position, 0, 0, R.string.t0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f152461f.c();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        c6 c6Var = this.f152461f.f152518u;
        if (c6Var != null) {
            c6Var.c();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f152464i != this.f152460e.getCount()) {
            int count = this.f152460e.getCount();
            this.f152464i = count;
            if (count == 0) {
                TextView textView = (TextView) findViewById(R.id.dfo);
                textView.setText(R.string.i8k);
                textView.setVisibility(0);
                enableOptionMenu(false);
            }
            this.f152461f.q();
        }
        this.f152461f.notifyDataSetChanged();
    }
}
