package com.tencent.mm.plugin.remittance.bankcard.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.finder.d0;
import com.tencent.mm.plugin.remittance.bankcard.model.TransferRecordParcel;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.m5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tw4.t4;
import vk3.e;
import vk3.h;
import xf4.l;
import xk3.l1;
import xk3.m1;
import xk3.n1;
import xk3.o1;
import xk3.q1;
import xk3.r1;
import xk3.t1;

/* loaded from: classes8.dex */
public class BankRemitSelectPayeeUI extends BankRemitBaseUI implements t4 {

    /* renamed from: r */
    public static final /* synthetic */ int f147230r = 0;

    /* renamed from: f */
    public ListView f147231f;

    /* renamed from: g */
    public m5 f147232g;

    /* renamed from: h */
    public t1 f147233h;

    /* renamed from: i */
    public List f147234i;

    /* renamed from: m */
    public ArrayList f147235m;

    /* renamed from: n */
    public ArrayList f147236n;

    /* renamed from: o */
    public int f147237o = -1;

    /* renamed from: p */
    public int f147238p = -1;

    /* renamed from: q */
    public Intent f147239q;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.k0;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f147231f = (ListView) findViewById(R.id.azc);
        this.f147232g = new m5(this);
        t1 t1Var = new t1(this, null);
        this.f147233h = t1Var;
        this.f147231f.setAdapter((ListAdapter) t1Var);
        this.f147231f.setOnItemClickListener(new m1(this));
        this.f147231f.setOnItemLongClickListener(new n1(this));
    }

    @Override // com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_self_transfer_record_list");
        ArrayList parcelableArrayListExtra2 = getIntent().getParcelableArrayListExtra("key_freq_transfer_record_list");
        this.f147234i = new ArrayList();
        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
            this.f147237o = 0;
            ((ArrayList) this.f147234i).addAll(parcelableArrayListExtra);
        }
        if (parcelableArrayListExtra2 != null && !parcelableArrayListExtra2.isEmpty()) {
            this.f147238p = ((ArrayList) this.f147234i).size() + this.f147237o + 1;
            ((ArrayList) this.f147234i).addAll(parcelableArrayListExtra2);
        }
        m2.j("MicroMsg.BankRemitSelectPayeeUI", "selfHeaderPos: %s, otherHeaderPos: %s", Integer.valueOf(this.f147237o), Integer.valueOf(this.f147238p));
        Iterator it = ((ArrayList) this.f147234i).iterator();
        while (it.hasNext()) {
            String str = ((TransferRecordParcel) it.next()).f147164d;
        }
        this.f147239q = new Intent();
        initView();
        setMMTitle(R.string.aez);
        addSceneEndListener(1590);
        addSceneEndListener(d0.CTRL_INDEX);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 1, 0, R.string.aex);
        contextMenu.add(0, 0, 0, R.string.aeu);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1590);
        removeSceneEndListener(d0.CTRL_INDEX);
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        TransferRecordParcel transferRecordParcel = (TransferRecordParcel) this.f147231f.getItemAtPosition(((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position);
        if (transferRecordParcel == null) {
            m2.j("MicroMsg.BankRemitSelectPayeeUI", "select record is null", null);
            return;
        }
        if (itemId == 1) {
            l.b(this, getString(R.string.b9y), transferRecordParcel.f147170m, "", false, 32, new o1(this, transferRecordParcel), new q1(this));
        } else {
            if (itemId != 0) {
                m2.j("MicroMsg.BankRemitSelectPayeeUI", "unknown itemId: %s", Integer.valueOf(itemId));
                return;
            }
            m2.j("MicroMsg.BankRemitSelectPayeeUI", "do delete record", null);
            doSceneProgress(new e(transferRecordParcel.f147164d), true);
            g0.INSTANCE.c(14673, 7);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof h) {
            h hVar = (h) n1Var;
            hVar.R(new r1(this, hVar));
            if (hVar.f200675m) {
                m2.e("MicroMsg.BankRemitSelectPayeeUI", "reponse error: %s, msg: %s", Integer.valueOf(hVar.f383952s.f404010d), hVar.f383952s.f404011e);
                if (!x8.K0(hVar.f383952s.f404011e)) {
                    a.makeText(this, hVar.f383952s.f404011e, 1).show();
                }
            }
            if (!hVar.f200674i) {
                return false;
            }
            m2.e("MicroMsg.BankRemitSelectPayeeUI", "net error: %s", hVar);
            return false;
        }
        if (!(n1Var instanceof e)) {
            return false;
        }
        e eVar = (e) n1Var;
        eVar.R(new l1(this, eVar));
        if (eVar.f200675m) {
            m2.e("MicroMsg.BankRemitSelectPayeeUI", "reponse error: %s, msg: %s", Integer.valueOf(eVar.f383941s.f413212d), eVar.f383941s.f413213e);
            if (!x8.K0(eVar.f383941s.f413213e)) {
                a.makeText(this, eVar.f383941s.f413213e, 1).show();
            }
        }
        if (!eVar.f200674i) {
            return false;
        }
        m2.e("MicroMsg.BankRemitSelectPayeeUI", "net error: %s", eVar);
        return false;
    }
}
