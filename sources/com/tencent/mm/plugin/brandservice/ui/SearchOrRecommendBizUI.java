package com.tencent.mm.plugin.brandservice.ui;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Looper;
import bk1.c0;
import bu0.x2;
import ck1.d2;
import ck1.f2;
import ck1.g2;
import ck1.h2;
import ck1.i2;
import ck1.j2;
import ck1.m;
import ck1.q;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.SearchViewNotRealTimeHelper;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes12.dex */
public class SearchOrRecommendBizUI extends MMActivity implements q {

    /* renamed from: e */
    public ProgressDialog f88607e = null;

    /* renamed from: f */
    public int f88608f = 0;

    /* renamed from: g */
    public SearchViewNotRealTimeHelper f88609g;

    /* renamed from: h */
    public BizSearchResultItemContainer f88610h;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a2r;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.bke);
        setBackBtn(new h2(this));
        SearchViewNotRealTimeHelper searchViewNotRealTimeHelper = (SearchViewNotRealTimeHelper) findViewById(R.id.mfo);
        this.f88609g = searchViewNotRealTimeHelper;
        searchViewNotRealTimeHelper.setSearchColor(getResources().getColor(R.color.a0c));
        this.f88609g.setSearchHint(getString(R.string.bke));
        this.f88609g.setSearchHintColor(getResources().getColor(R.color.tj));
        this.f88609g.setSearchIcon(0);
        this.f88609g.setShowBackIcon(false);
        this.f88609g.setCallBack(new j2(this));
        BizSearchResultItemContainer bizSearchResultItemContainer = (BizSearchResultItemContainer) findViewById(R.id.md_);
        this.f88610h = bizSearchResultItemContainer;
        bizSearchResultItemContainer.setOnTouchListener(new i2(this));
        d2 d2Var = new d2(this);
        d2Var.f24449t = c0.K();
        this.f88610h.setAdapter(d2Var);
        this.f88610h.setBusinessTypes(1);
        BizSearchResultItemContainer bizSearchResultItemContainer2 = this.f88610h;
        m mVar = bizSearchResultItemContainer2.f88547e;
        mVar.f24509p = false;
        mVar.f24508o = false;
        bizSearchResultItemContainer2.setMode(1);
        this.f88610h.setScene(this.f88608f);
        this.f88610h.setIOnSearchStateChangedListener(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getIntent().getIntExtra("intent_extra_entry_flag", 0);
        this.f88608f = getIntent().getIntExtra("fromScene", 0);
        initView();
        if (System.currentTimeMillis() - c0.f16595f > 3600000) {
            j1.d().a(456, new f2(this));
            j1.d().g(new c0());
        }
        String stringExtra = getIntent().getStringExtra("Search_Str");
        if (x8.K0(stringExtra)) {
            return;
        }
        new q3(Looper.getMainLooper()).post(new g2(this, stringExtra));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((ArrayList) x2.Ta().f17852a).clear();
    }
}
