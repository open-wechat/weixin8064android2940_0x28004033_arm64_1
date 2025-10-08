package com.tencent.mm.ui.chatting.gallery;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes7.dex */
public class AppBrandHistoryListUI extends MMActivity implements ox4.f {

    /* renamed from: e, reason: collision with root package name */
    public ox4.e f188584e;

    /* renamed from: f, reason: collision with root package name */
    public RecyclerView f188585f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f188586g;

    /* renamed from: h, reason: collision with root package name */
    public ProgressDialog f188587h;

    /* renamed from: i, reason: collision with root package name */
    public String f188588i;

    @Override // ox4.f
    public void A(boolean z16, int i16) {
        K6(false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryListUI", "[onDataLoaded] isFirst:%s addCount:%s", Boolean.valueOf(z16), Integer.valueOf(i16));
        if (i16 <= 0) {
            this.f188586g.setVisibility(0);
            this.f188585f.setVisibility(8);
            this.f188586g.setText(getString(R.string.b5e));
        } else {
            this.f188586g.setVisibility(8);
            this.f188585f.setVisibility(0);
            this.f188585f.getAdapter().notifyItemRangeChanged(0, i16);
        }
    }

    public final void K6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryListUI", "[setProgress] isVisible:%s", Boolean.valueOf(z16));
        if (z16) {
            this.f188587h = com.tencent.mm.ui.widget.dialog.r3.g(this, getString(R.string.ggc), true, 0, null);
            return;
        }
        ProgressDialog progressDialog = this.f188587h;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f188587h.dismiss();
        this.f188587h = null;
    }

    @Override // ox4.f
    public void O(boolean z16) {
        K6(true);
    }

    @Override // com.tencent.mm.ui.chatting.view.a
    public void f2(com.tencent.mm.ui.chatting.presenter.t tVar) {
        this.f188584e = (ox4.e) tVar;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44234i8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(getString(R.string.ax9));
        this.f188586g = (TextView) findViewById(R.id.mf6);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.h0u);
        this.f188585f = recyclerView;
        recyclerView.setBackgroundColor(-1);
        RecyclerView recyclerView2 = this.f188585f;
        com.tencent.mm.ui.chatting.presenter.s sVar = (com.tencent.mm.ui.chatting.presenter.s) this.f188584e;
        if (sVar.f189999h == null) {
            sVar.f189999h = new LinearLayoutManager(this);
        }
        recyclerView2.setLayoutManager(sVar.f189999h);
        RecyclerView recyclerView3 = this.f188585f;
        com.tencent.mm.ui.chatting.presenter.s sVar2 = (com.tencent.mm.ui.chatting.presenter.s) this.f188584e;
        sVar2.f189996e = this.f188588i;
        sVar2.f189998g = new com.tencent.mm.ui.chatting.adapter.l0(sVar2.f189995d, sVar2);
        com.tencent.mm.ui.chatting.adapter.l0.f186795f = sVar2.h();
        recyclerView3.setAdapter(sVar2.f189998g);
        this.f188585f.setHasFixedSize(true);
        setBackBtn(new d(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f188588i = getIntent().getStringExtra("Chat_User");
        com.tencent.mm.ui.chatting.presenter.i iVar = new com.tencent.mm.ui.chatting.presenter.i(this);
        iVar.f189997f = this;
        f2(iVar);
        initView();
        this.f188584e.a(true);
        if (com.tencent.mm.storage.d3.E4(this.f188588i)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14562, this.f188588i, 0);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14562, this.f188588i, 1);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.chatting.presenter.s sVar = (com.tencent.mm.ui.chatting.presenter.s) this.f188584e;
        sVar.f189997f.f2(null);
        sVar.f189997f = null;
        if (sVar.f189998g != null) {
            com.tencent.mm.ui.chatting.adapter.l0.f186795f = null;
            com.tencent.mm.ui.chatting.adapter.l0.f186796g = null;
        }
    }

    @Override // ox4.f
    public void onFinish() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryListUI", "[onRefreshed]", null);
        finish();
    }

    @Override // ox4.f
    public void v3(String str, boolean z16) {
    }
}
