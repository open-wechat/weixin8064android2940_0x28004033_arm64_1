package com.tencent.mm.plugin.mall.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes4.dex */
public class MallFunctionSettingsUI extends WalletBaseUI {

    /* renamed from: p */
    public static final /* synthetic */ int f139459p = 0;

    /* renamed from: e */
    public ListView f139460e;

    /* renamed from: g */
    public TextView f139462g;

    /* renamed from: h */
    public TextView f139463h;

    /* renamed from: i */
    public r f139464i;

    /* renamed from: m */
    public int f139465m;

    /* renamed from: o */
    public d43.b f139467o;

    /* renamed from: f */
    public final int f139461f = is4.a.b(a3.f181960a, 40);

    /* renamed from: n */
    public final List f139466n = new ArrayList();

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bvx;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f139460e = (ListView) findViewById(R.id.jip);
        this.f139464i = new r(this, null);
        ViewGroup viewGroup = (ViewGroup) View.inflate(this, R.layout.bvu, null);
        this.f139460e.addHeaderView(viewGroup, null, false);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setMinimumHeight(is4.a.b(getContext(), 80));
        this.f139460e.addFooterView(linearLayout, null, false);
        this.f139460e.setAdapter((ListAdapter) this.f139464i);
        this.f139462g = (TextView) viewGroup.findViewById(R.id.jih);
        this.f139463h = (TextView) viewGroup.findViewById(R.id.jig);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        this.f139465m = iIntValue;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallFunctionSettingsUI", "wallet region: %s", Integer.valueOf(iIntValue));
        initView();
        setMMTitle("");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallFunctionSettingsUI", "do get function list", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallFunctionSettingsUI", " walletMallV2 is \uff1a%s", Boolean.TRUE);
        d43.b bVar = new d43.b(this.f139465m, 0, 1, 1);
        this.f139467o = bVar;
        bVar.j().s(new p(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f139467o.e();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(f43.c.class);
    }
}
