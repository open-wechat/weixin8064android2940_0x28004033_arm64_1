package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class AAQueryListUI extends BaseAAPresenterActivity implements com.tencent.mm.sdk.platformtools.i7 {

    /* renamed from: i */
    public ListView f68264i;

    /* renamed from: m */
    public w f68265m;

    /* renamed from: n */
    public Dialog f68266n;

    /* renamed from: q */
    public View f68269q;

    /* renamed from: r */
    public AAQueryListH5UrlFooterView f68270r;

    /* renamed from: s */
    public String f68271s;

    /* renamed from: h */
    public final lz0.d f68263h = (lz0.d) this.f68293f.a(this, lz0.d.class);

    /* renamed from: o */
    public boolean f68267o = false;

    /* renamed from: p */
    public boolean f68268p = false;

    /* renamed from: t */
    public int f68272t = 1;

    public final void W6(boolean z16, int i16) {
        if (this.f68267o) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AAQueryListUI", "getNextPage, loading", null);
            return;
        }
        if (z16) {
            this.f68268p = false;
            this.f68264i.removeFooterView(this.f68270r);
        }
        this.f68267o = true;
        lz0.c cVar = this.f68263h.f301435b;
        cVar.getClass();
        ((e65.q) ((e65.q) e65.u.f(Boolean.valueOf(z16), Integer.valueOf(i16))).u(cVar).s(new e0(this, z16))).p(new d0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a8;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 && i17 == -1) {
            boolean booleanExtra = intent.getBooleanExtra("close_aa", false);
            int intExtra = intent.getIntExtra("item_position", 0);
            int intExtra2 = intent.getIntExtra("item_offset", 0);
            if (booleanExtra) {
                this.f68264i.setSelectionFromTop(intExtra, intExtra2);
                W6(true, this.f68272t);
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new x(this));
        setMMTitle(R.string.ar);
        addIconOptionMenu(0, R.raw.icons_outlined_more, new c0(this));
        ListView listView = (ListView) findViewById(R.id.ay);
        this.f68264i = listView;
        listView.setOnScrollListener(new y(this));
        this.f68264i.setOnItemClickListener(new z(this));
        this.f68269q = new AAQueryListLoadingMoreView(this);
        this.f68270r = new AAQueryListH5UrlFooterView(this);
        this.f68266n = com.tencent.mm.wallet_core.ui.b2.e(this, false, false, null);
        w wVar = new w(this, this.f68272t);
        this.f68265m = wVar;
        this.f68264i.setAdapter((ListAdapter) wVar);
        this.f68264i.setVisibility(4);
        W6(false, this.f68272t);
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(getContext(), this);
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).aa(getContext(), this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(iz0.b.class);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        w wVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AAQueryListUI", "onScreenShot", null);
        if (((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).Ia() || (wVar = this.f68265m) == null || ((ArrayList) wVar.f68637d).size() <= 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = ((ArrayList) this.f68265m.f68637d).iterator();
        while (it.hasNext()) {
            wq4.p pVar = (wq4.p) it.next();
            if (pVar != null && !x8.K0(pVar.f406922d)) {
                linkedList.add(pVar.f406922d);
            }
        }
        if (linkedList.size() > 0) {
            int i16 = this.f68272t;
            if (i16 == 1) {
                ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).aa("client_aa_pay_record_launch_page", linkedList, 0);
            } else if (i16 == 2) {
                ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).aa("client_aa_pay_record_participate_page", linkedList, 0);
            }
        }
    }
}
