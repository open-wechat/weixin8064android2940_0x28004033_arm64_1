package com.tencent.mm.plugin.choosemsgfile.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import qo4.l1;

/* loaded from: classes13.dex */
public class ChooseMsgFileListUI extends MMActivity implements f0 {

    /* renamed from: r */
    public static final /* synthetic */ int f90185r = 0;

    /* renamed from: e */
    public String f90186e;

    /* renamed from: f */
    public String f90187f;

    /* renamed from: g */
    public int f90188g;

    /* renamed from: h */
    public String f90189h;

    /* renamed from: i */
    public com.tencent.mm.plugin.choosemsgfile.logic.ui.l f90190i;

    /* renamed from: m */
    public final go1.b f90191m = new go1.b();

    /* renamed from: n */
    public TextView f90192n;

    /* renamed from: o */
    public RecyclerView f90193o;

    /* renamed from: p */
    public Button f90194p;

    /* renamed from: q */
    public ProgressDialog f90195q;

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public void A(boolean z16, int i16) {
        K6(false);
        m2.j("MicroMsg.ChooseMsgFileListUI", "[onDataLoaded] isFirst:%s addCount:%s", Boolean.valueOf(z16), Integer.valueOf(i16));
        if (i16 <= 0) {
            this.f90192n.setVisibility(0);
            this.f90193o.setVisibility(8);
            this.f90192n.setText(getString(R.string.b7a));
        } else {
            this.f90192n.setVisibility(8);
            this.f90193o.setVisibility(0);
            this.f90193o.getAdapter().notifyDataSetChanged();
        }
    }

    public final void K6(boolean z16) {
        m2.j("MicroMsg.ChooseMsgFileListUI", "[setProgress] isVisible:%s", Boolean.valueOf(z16));
        if (z16) {
            this.f90195q = r3.g(this, getString(R.string.ggc), true, 0, null);
            return;
        }
        ProgressDialog progressDialog = this.f90195q;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f90195q.dismiss();
        this.f90195q = null;
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public void O(boolean z16) {
        K6(true);
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public go1.b X5() {
        return this.f90191m;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.df, R.anim.dd);
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public View getChildAt(int i16) {
        return this.f90193o.getChildAt(i16);
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.yi;
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public String getUserName() {
        return this.f90186e;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f90192n = (TextView) findViewById(R.id.kfa);
        this.f90193o = (RecyclerView) findViewById(R.id.e2d);
        this.f90194p = (Button) findViewById(R.id.nsj);
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public void m2() {
        x3.h(new e(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        l1.f(this);
        super.onCreate(bundle);
        overridePendingTransition(R.anim.df, R.anim.dd);
        String stringExtra = getIntent().getStringExtra("USERNAME");
        this.f90186e = stringExtra;
        this.f90187f = go1.d.f(stringExtra);
        this.f90188g = getIntent().getIntExtra("COUNT", 9);
        this.f90189h = getIntent().getStringExtra("EXTENSION");
        m2.j("MicroMsg.ChooseMsgFileListUI", "onCreate mCount:%d mExtension:%s", Integer.valueOf(this.f90188g), this.f90189h);
        this.f90190i = new com.tencent.mm.plugin.choosemsgfile.logic.ui.l(this);
        initView();
        findViewById(R.id.ch8).setBackgroundColor(getContext().getResources().getColor(R.color.ie));
        this.f90193o.setBackgroundColor(getContext().getResources().getColor(R.color.ie));
        RecyclerView recyclerView = this.f90193o;
        com.tencent.mm.plugin.choosemsgfile.logic.ui.l lVar = this.f90190i;
        if (lVar.f90165f == null) {
            lVar.f90165f = new LinearLayoutManager(this);
        }
        recyclerView.setLayoutManager(lVar.f90165f);
        RecyclerView recyclerView2 = this.f90193o;
        com.tencent.mm.plugin.choosemsgfile.logic.ui.l lVar2 = this.f90190i;
        lVar2.getClass();
        recyclerView2.N(new com.tencent.mm.plugin.choosemsgfile.logic.ui.k(lVar2));
        RecyclerView recyclerView3 = this.f90193o;
        com.tencent.mm.plugin.choosemsgfile.logic.ui.l lVar3 = this.f90190i;
        com.tencent.mm.plugin.choosemsgfile.logic.ui.d dVar = new com.tencent.mm.plugin.choosemsgfile.logic.ui.d(lVar3.f90147b, lVar3.f90164e);
        lVar3.f90163d = dVar;
        dVar.f90145g = new com.tencent.mm.plugin.choosemsgfile.logic.ui.h(lVar3);
        recyclerView3.setAdapter(dVar);
        this.f90193o.setHasFixedSize(true);
        setMMTitle(this.f90187f);
        setBackBtn(new a(this));
        addTextOptionMenu(0, getString(R.string.sg), new b(this));
        this.f90194p.setOnClickListener(new d(this));
        com.tencent.mm.plugin.choosemsgfile.logic.ui.l lVar4 = this.f90190i;
        String str = this.f90189h;
        lVar4.getClass();
        m2.j("MicroMsg.BaseChooseMsgFileUIController", "onCreate type:%s extension:%s", "file", str);
        lVar4.b(true, "file", str);
        l1.c(this);
        this.f90191m.b(this.f90188g);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f90190i.getClass();
        m2.j("MicroMsg.BaseChooseMsgFileUIController", "onDestroy", null);
        go1.b bVar = this.f90191m;
        synchronized (bVar) {
            m2.j("MicroMsg.ChooseMsgFileHelper", "uninit", null);
            ((ConcurrentHashMap) bVar.f254801b).clear();
            bVar.f254801b = null;
            ((HashSet) bVar.f254803d).clear();
            bVar.f254803d = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f90190i.getClass();
        m2.j("MicroMsg.BaseChooseMsgFileUIController", "onPause", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f90190i.getClass();
        m2.j("MicroMsg.BaseChooseMsgFileUIController", "onResume", null);
    }
}
