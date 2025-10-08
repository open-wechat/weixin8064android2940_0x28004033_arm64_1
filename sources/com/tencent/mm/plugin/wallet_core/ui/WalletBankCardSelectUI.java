package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.platformtools.SpellMap;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.plugin.wallet_core.ui.view.BankCardSelectSortView;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class WalletBankCardSelectUI extends WalletBaseUI {
    private static final String TAG = "WalletBankCardSelectUI";
    protected List<ElementQuery> bankcardList;
    private List<vw4.n> bankcardQueryList;
    protected List<ElementQuery> bankcardTypeList;
    protected BankCardSelectSortView mBankCardSelectSortView;
    private com.tencent.mm.ui.tools.k7 mSearchViewHelper;
    protected List<ElementQuery> majorBankCardList;
    private List<vw4.n> origBankcardList;
    protected v0 mBankCardComparator = new v0(null);
    private boolean isSearchMode = false;

    public static char getAlpha(String str, char c16, boolean z16) {
        return getFullPY(str, "" + c16, "_", z16).charAt(0);
    }

    public static String getFullPY(String str, String str2, String str3, boolean z16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return str2;
        }
        StringBuilder sb6 = new StringBuilder();
        int length = str.length();
        for (int i16 = 0; i16 < length; i16++) {
            String strA = SpellMap.a(str.charAt(i16));
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
                if (z16) {
                    sb6.append(strA.toUpperCase());
                } else {
                    sb6.append(strA);
                }
                if (i16 != length - 1) {
                    sb6.append(str3);
                }
            }
        }
        String string = sb6.toString();
        return !com.tencent.mm.sdk.platformtools.x8.K0(string) ? string : str2;
    }

    public final boolean L6(ElementQuery elementQuery) {
        Iterator<vw4.n> it = this.origBankcardList.iterator();
        while (it.hasNext()) {
            xf4.n nVar = (xf4.n) it.next().f387048b;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(elementQuery.f169616e) && elementQuery.f169616e.equals(nVar.f423094c)) {
                return true;
            }
        }
        return false;
    }

    public final void M6(Map map) {
        rf4.k kVar;
        rf4.k kVar2;
        this.origBankcardList.clear();
        List<ElementQuery> list = this.majorBankCardList;
        if (list != null) {
            for (ElementQuery elementQuery : list) {
                if (!L6(elementQuery)) {
                    vw4.n nVar = new vw4.n();
                    xf4.n nVar2 = new xf4.n();
                    nVar2.f423094c = elementQuery.f169616e;
                    String str = elementQuery.f169627s;
                    nVar2.f423096e = str;
                    if (map != null && (kVar2 = (rf4.k) map.get(str)) != null) {
                        nVar2.f423092a = kVar2.f345049a;
                        nVar2.f423093b = kVar2.f345052d;
                        nVar2.f423095d = kVar2.f345056h;
                    }
                    if (com.tencent.mm.sdk.platformtools.x8.K0(nVar2.f423095d)) {
                        nVar2.f423095d = getFullPY(nVar2.f423094c, "#", "_", true);
                    }
                    nVar.f387047a = "\u2606";
                    nVar.f387048b = nVar2;
                    this.origBankcardList.add(nVar);
                }
            }
        }
        for (ElementQuery elementQuery2 : this.bankcardList) {
            if (!L6(elementQuery2)) {
                vw4.n nVar3 = new vw4.n();
                xf4.n nVar4 = new xf4.n();
                nVar4.f423094c = elementQuery2.f169616e;
                String str2 = elementQuery2.f169627s;
                nVar4.f423096e = str2;
                if (map != null && (kVar = (rf4.k) map.get(str2)) != null) {
                    nVar4.f423092a = kVar.f345049a;
                    nVar4.f423093b = kVar.f345052d;
                    nVar4.f423095d = kVar.f345056h;
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(nVar4.f423095d)) {
                    nVar4.f423095d = getFullPY(nVar4.f423094c, "#", "_", true);
                }
                nVar3.f387047a = "" + nVar4.f423095d.toUpperCase().charAt(0);
                nVar3.f387048b = nVar4;
                this.origBankcardList.add(nVar3);
            }
        }
        Collections.sort(this.origBankcardList, this.mBankCardComparator);
        runOnUiThread(new u0(this));
    }

    public void fetchData() {
        this.origBankcardList = new ArrayList();
        List<ElementQuery> list = this.bankcardList;
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s(TAG, "bankcardlist is null, start to doScene", null);
            this.mNetSceneMgr.e(new jf4.z("", "", null), true, 1, 0);
            return;
        }
        M6(null);
        com.tencent.mm.plugin.wallet_core.utils.m mVar = new com.tencent.mm.plugin.wallet_core.utils.m();
        LinkedList linkedList = new LinkedList();
        List<ElementQuery> list2 = this.bankcardList;
        if (list2 != null) {
            for (ElementQuery elementQuery : list2) {
                Bankcard bankcard = new Bankcard();
                bankcard.field_bankName = elementQuery.f169616e;
                bankcard.field_bankcardType = elementQuery.f169627s;
                linkedList.add(bankcard);
            }
        }
        List<ElementQuery> list3 = this.majorBankCardList;
        if (list3 != null) {
            for (ElementQuery elementQuery2 : list3) {
                Bankcard bankcard2 = new Bankcard();
                bankcard2.field_bankName = elementQuery2.f169616e;
                bankcard2.field_bankcardType = elementQuery2.f169627s;
                linkedList.add(bankcard2);
            }
        }
        getContext();
        t0 t0Var = new t0(this);
        HashMap map = new HashMap();
        if (linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BankcardLogoHelper", "req is null", null);
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "get logo callback: %s", Integer.valueOf(map.size()));
            M6(map);
        } else {
            ((e65.q) e65.u.e(linkedList)).i(new com.tencent.mm.plugin.wallet_core.utils.h(mVar)).i(new com.tencent.mm.plugin.wallet_core.utils.f(mVar, linkedList, map, t0Var));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5m;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        BankCardSelectSortView bankCardSelectSortView = (BankCardSelectSortView) findViewById(R.id.aes);
        this.mBankCardSelectSortView = bankCardSelectSortView;
        bankCardSelectSortView.setOnItemClickListener(new r0(this));
        com.tencent.mm.ui.tools.k7 k7Var = new com.tencent.mm.ui.tools.k7(true, true);
        this.mSearchViewHelper = k7Var;
        k7Var.f197216i = new s0(this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.aet);
        this.bankcardList = ((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.f344982b;
        initView();
        fetchData();
        addSearchMenu(true, this.mSearchViewHelper);
    }

    public void onItemSelect(Object obj, int i16) {
        xf4.n nVar = (xf4.n) obj;
        if (nVar != null) {
            hideVKB();
            Intent intent = new Intent();
            intent.putExtra("bank_name", nVar.f423094c);
            intent.putExtra("bank_type", nVar.f423096e);
            intent.putExtra("bank_icon", nVar.f423092a);
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "item bank: %s", nVar.f423094c);
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0 || !(n1Var instanceof jf4.z)) {
            return false;
        }
        this.bankcardList = ((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.f344982b;
        fetchData();
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet<Class<? extends UIComponent>> hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.wallet_core.utils.a.class);
    }
}
