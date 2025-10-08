package com.tencent.kinda.framework.widget.base;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.autogen.events.BankEditSelectedEvent;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.plugin.wallet_core.ui.WalletBankCardSelectUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletBankCardTypeSelectUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import dl.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import vw4.n;
import wq4.oc;
import wq4.pc;

/* loaded from: classes10.dex */
public class KindaWrapBankEditActivity extends WalletBankCardSelectUI {
    public static final String FLAG_ACTIVITY_BACK = "flag_activity_back_KindaWrapBankEditActivity";
    public static final String FLAG_ACTIVITY_CLOSE = "flag_activity_close_KindaWrapBankEditActivity";
    public static final int REQ_SELECT_BANKCARD_TYPE = 1;
    public static final String TAG = "KindaBank.KindaWrapBankEditActivity";
    private String mSelectBankName;
    private List<n> mSortEntities = new ArrayList();

    private void sendDatatoKinda(String str, String str2, String str3) {
        String str4 = "";
        for (ElementQuery elementQuery : this.bankcardTypeList) {
            if (elementQuery.f169616e.equals(str) && elementQuery.f169628t.equals(str2)) {
                str4 = elementQuery.f169627s;
                m2.j(TAG, "Ktemp.bank_type\uff1a" + elementQuery.f169627s, null);
            }
        }
        if (!str4.isEmpty()) {
            str3 = str4;
        }
        BankEditSelectedEvent bankEditSelectedEvent = new BankEditSelectedEvent();
        n0 n0Var = bankEditSelectedEvent.f51343g;
        n0Var.f213635a = str;
        n0Var.f213637c = str2;
        n0Var.f213636b = str3;
        bankEditSelectedEvent.e();
        m2.j(TAG, "sendDataToKinda\uff1abankName\uff1a" + str + "  bankAccName\uff1a" + str2 + "  BankType\uff1a" + str3, null);
        StringBuilder sb6 = new StringBuilder("KindaWrapBankEditActivity.onItemSelect\uff0c\u53d1\u9001\u4e8b\u4ef6\uff0c\u5f53\u524d\u7ebf\u7a0b\uff1a");
        sb6.append(Thread.currentThread().getId());
        m2.j(TAG, sb6.toString(), null);
        finish();
        if (isFinishing()) {
            BankEditSelectedEvent bankEditSelectedEvent2 = new BankEditSelectedEvent();
            bankEditSelectedEvent2.f51343g.f213635a = FLAG_ACTIVITY_CLOSE;
            bankEditSelectedEvent2.e();
        }
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletBankCardSelectUI
    public void fetchData() {
        pc pcVar = new pc();
        try {
            pcVar.parseFrom(getIntent().getByteArrayExtra("major_bank_list"));
        } catch (Exception unused) {
            m2.e(TAG, "bank list parse failed", null);
        }
        this.majorBankCardList = new ArrayList();
        Iterator it = pcVar.f407277d.iterator();
        while (it.hasNext()) {
            oc ocVar = (oc) it.next();
            ElementQuery elementQuery = new ElementQuery();
            elementQuery.f169616e = ocVar.f406437d;
            elementQuery.f169627s = ocVar.f406439f;
            this.majorBankCardList.add(elementQuery);
        }
        pc pcVar2 = new pc();
        try {
            pcVar2.parseFrom(getIntent().getByteArrayExtra("bank_list"));
        } catch (Exception unused2) {
            m2.e(TAG, "bank list parse failed", null);
        }
        this.bankcardList = new ArrayList();
        Iterator it5 = pcVar2.f407277d.iterator();
        while (it5.hasNext()) {
            oc ocVar2 = (oc) it5.next();
            ElementQuery elementQuery2 = new ElementQuery();
            elementQuery2.f169616e = ocVar2.f406437d;
            elementQuery2.f169627s = ocVar2.f406439f;
            this.bankcardList.add(elementQuery2);
        }
        pc pcVar3 = new pc();
        try {
            pcVar3.parseFrom(getIntent().getByteArrayExtra("bank_type_list"));
        } catch (Exception unused3) {
            m2.e(TAG, "bank type list parse failed", null);
        }
        this.bankcardTypeList = new ArrayList();
        Iterator it6 = pcVar3.f407277d.iterator();
        while (it6.hasNext()) {
            oc ocVar3 = (oc) it6.next();
            ElementQuery elementQuery3 = new ElementQuery();
            elementQuery3.f169616e = ocVar3.f406437d;
            elementQuery3.f169627s = ocVar3.f406439f;
            elementQuery3.f169628t = ocVar3.f406441h;
            this.bankcardTypeList.add(elementQuery3);
        }
        runOnUiThread(new Runnable() { // from class: com.tencent.kinda.framework.widget.base.KindaWrapBankEditActivity.1
            @Override // java.lang.Runnable
            public void run() {
                KindaWrapBankEditActivity.super.fetchData();
            }
        });
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.kinda.framework.widget.base.KindaWrapBankEditActivity.2
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                ((WalletBaseUI) KindaWrapBankEditActivity.this).mPayResultType = 4;
                if (KindaWrapBankEditActivity.this.needConfirmFinish()) {
                    KindaWrapBankEditActivity.this.hideVKB();
                    KindaWrapBankEditActivity.this.showDialog(1000);
                    return true;
                }
                if (!x8.L0(((WalletBankCardSelectUI) KindaWrapBankEditActivity.this).bankcardTypeList)) {
                    BankEditSelectedEvent bankEditSelectedEvent = new BankEditSelectedEvent();
                    bankEditSelectedEvent.f51343g.f213635a = KindaWrapBankEditActivity.FLAG_ACTIVITY_BACK;
                    bankEditSelectedEvent.e();
                }
                KindaWrapBankEditActivity.this.finish();
                return true;
            }
        });
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 != 1 || intent == null) {
            return;
        }
        sendDatatoKinda(this.mSelectBankName, intent.getStringExtra("bank_card_acc_name"), "");
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletBankCardSelectUI
    public void onItemSelect(Object obj, int i16) throws ClassNotFoundException {
        xf4.n nVar = (xf4.n) obj;
        ArrayList<String> arrayList = new ArrayList<>();
        if (nVar == null) {
            return;
        }
        hideVKB();
        this.mSelectBankName = nVar.f423094c;
        if (this.bankcardTypeList.size() == 0) {
            sendDatatoKinda(this.mSelectBankName, "", nVar.f423096e);
            return;
        }
        for (ElementQuery elementQuery : this.bankcardTypeList) {
            if (elementQuery.f169616e.equals(this.mSelectBankName)) {
                arrayList.add(elementQuery.f169628t);
            }
        }
        if (arrayList.size() == 1) {
            sendDatatoKinda(this.mSelectBankName, arrayList.get(0), "");
            return;
        }
        Intent intent = new Intent(this, (Class<?>) WalletBankCardTypeSelectUI.class);
        intent.putStringArrayListExtra("bank_type_show_list", arrayList);
        startActivityForResult(intent, 1);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            BankEditSelectedEvent bankEditSelectedEvent = new BankEditSelectedEvent();
            bankEditSelectedEvent.f51343g.f213635a = FLAG_ACTIVITY_CLOSE;
            bankEditSelectedEvent.e();
        }
    }
}
