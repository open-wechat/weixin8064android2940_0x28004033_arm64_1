package com.tencent.mm.plugin.order.ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.ArrayList;
import java.util.List;
import sd3.e;
import tw4.a;
import wd3.k;
import wd3.l;

@a(3)
/* loaded from: classes10.dex */
public class MallOrderProductListUI extends WalletBaseUI {

    /* renamed from: e */
    public ListView f144045e;

    /* renamed from: f */
    public BaseAdapter f144046f;

    /* renamed from: g */
    public final List f144047g = new ArrayList();

    /* renamed from: h */
    public String f144048h = "";

    /* renamed from: i */
    public String f144049i = "";

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bwr;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.grj);
        Bundle input = getInput();
        ArrayList parcelableArrayList = input.getParcelableArrayList("order_product_list");
        if (parcelableArrayList != null && parcelableArrayList.size() > 0) {
            ArrayList arrayList = (ArrayList) this.f144047g;
            arrayList.clear();
            arrayList.addAll(parcelableArrayList);
        }
        this.f144048h = input.getString("key_trans_id");
        this.f144049i = input.getString("appname");
        this.f144045e = (ListView) findViewById(R.id.kle);
        l lVar = new l(this, null);
        this.f144046f = lVar;
        this.f144045e.setAdapter((ListAdapter) lVar);
        this.f144046f.notifyDataSetChanged();
        this.f144045e.setOnItemClickListener(new k(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentViewVisibility(0);
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        if (!(com.tencent.mm.wallet_core.a.g(this) instanceof e)) {
            return true;
        }
        com.tencent.mm.wallet_core.a.a(this);
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
