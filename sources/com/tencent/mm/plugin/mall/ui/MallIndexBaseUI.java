package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RequestEnterWalletEvent;
import com.tencent.mm.plugin.appbrand.service.c5;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;
import com.tencent.mm.plugin.wallet_core.model.mall.MallNews;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import pb0.a3;
import tw4.u7;

/* loaded from: classes10.dex */
public abstract class MallIndexBaseUI extends WalletBaseUI implements s20.e, rf4.i0 {

    /* renamed from: v */
    public static final /* synthetic */ int f139468v = 0;

    /* renamed from: h */
    public TextView f139472h;

    /* renamed from: i */
    public String f139473i;

    /* renamed from: q */
    public int f139478q;

    /* renamed from: r */
    public int f139479r;

    /* renamed from: s */
    public View f139480s;

    /* renamed from: t */
    public View f139481t;

    /* renamed from: e */
    public ListView f139469e = null;

    /* renamed from: f */
    public i f139470f = null;

    /* renamed from: g */
    public TextView f139471g = null;

    /* renamed from: m */
    public ArrayList f139474m = null;

    /* renamed from: n */
    public String f139475n = null;

    /* renamed from: o */
    public String f139476o = null;

    /* renamed from: p */
    public boolean f139477p = true;

    /* renamed from: u */
    public boolean f139482u = false;

    static {
        w9.a(R.string.fy2);
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
    }

    public abstract void L6();

    public abstract void M6();

    public final MallFunction N6(List list) {
        if (list != null && list.size() != 0 && !TextUtils.isEmpty(this.f139475n)) {
            for (int i16 = 0; i16 < list.size(); i16++) {
                MallFunction mallFunction = (MallFunction) list.get(i16);
                if (mallFunction != null && this.f139475n.equals(mallFunction.f169789d)) {
                    return mallFunction;
                }
            }
        }
        return null;
    }

    public final MallFunction O6(List list) {
        if (list != null && list.size() != 0 && !TextUtils.isEmpty(this.f139476o)) {
            for (int i16 = 0; i16 < list.size(); i16++) {
                MallFunction mallFunction = (MallFunction) list.get(i16);
                if (mallFunction != null && this.f139476o.equals(mallFunction.f169794i)) {
                    return mallFunction;
                }
            }
        }
        return null;
    }

    public void P6(MallFunction mallFunction, int i16) {
        int i17;
        if (mallFunction != null && i16 >= 0) {
            MallNews mallNews = mallFunction.f169797o;
            String str = (mallNews == null || x8.K0(mallNews.f169804g)) ? "" : mallFunction.f169797o.f169804g;
            ArrayList arrayList = this.f139474m;
            int size = arrayList == null ? 0 : arrayList.size();
            boolean zD = i.d(mallFunction);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[10];
            objArr[0] = mallFunction.f169789d;
            objArr[1] = Integer.valueOf(size);
            objArr[2] = 0;
            objArr[3] = Integer.valueOf(i16);
            objArr[4] = str;
            objArr[5] = Integer.valueOf(zD ? 2 : 1);
            objArr[6] = 1;
            objArr[7] = 0;
            objArr[8] = 0;
            objArr[9] = 0;
            g0Var.c(10881, objArr);
        }
        if (mallFunction != null && !x8.K0(mallFunction.f169794i)) {
            if (((h91.n) ((c5) bv4.n0.c(c5.class))).aa(mallFunction.f169794i, null)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "handleFunction, intercept by AppBrandNativeLink, nativeUrl = %s", mallFunction.f169794i);
                sf4.f.b().f(mallFunction.f169789d);
                sf4.g.b().d(mallFunction.f169789d);
                if (mallFunction.f169797o != null) {
                    sf4.f.b().d(mallFunction);
                }
                return;
            }
        }
        int iA = n1.a(mallFunction);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "functionType : " + iA, null);
        switch (iA) {
            case 0:
                Intent intent = new Intent();
                if (isTransparent()) {
                    intent.putExtra("key_is_hide_progress", true);
                }
                intent.putExtra("key_func_info", mallFunction);
                oq4.l.j(this, "recharge", ".ui.PhoneRechargeUI", intent, null);
                com.tencent.mm.wallet_core.model.n1.d(15, 0);
                break;
            case 1:
                rg0.j1.i();
                this.f139478q = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
                Intent intent2 = new Intent();
                intent2.putExtra("rawUrl", mallFunction.f169795m);
                intent2.putExtra("geta8key_username", nt0.w1.s());
                intent2.putExtra("pay_channel", 1);
                intent2.putExtra("KPublisherId", "pay_wallet");
                intent2.putExtra("key_download_restrict", mallFunction.f169800r);
                intent2.putExtra("key_wallet_region", this.f139478q);
                intent2.putExtra("key_function_id", mallFunction.f169789d);
                intent2.putExtra(com.tencent.mm.ui.x2.f199149r, true);
                intent2.putExtra("geta8key_scene", 46);
                com.tencent.mm.wallet_core.ui.r1.W(getContext(), intent2);
                break;
            case 2:
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MallIndexBaseUI", "doSelectFunction no jump", null);
                break;
            case 3:
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MallIndexBaseUI", "doSelectFunction do nothing", null);
                u7.makeText(this, "fuction list error", 1).show();
                break;
            case 4:
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var2.c(11701, 0, 0, 0, 0, 1);
                Intent intent3 = new Intent();
                intent3.putExtra("pay_channel", 1);
                oq4.l.j(this, "luckymoney", ".ui.LuckyMoneyIndexUI", intent3, null);
                com.tencent.mm.wallet_core.model.n1.d(13, 0);
                g0Var2.c(11850, 4, 0);
                break;
            case 5:
                com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var3.c(11458, 1);
                if (nt0.w1.J()) {
                    LinkedList linkedList = new LinkedList();
                    LinkedList linkedList2 = new LinkedList();
                    linkedList.add(getString(R.string.i1h));
                    linkedList2.add(0);
                    linkedList.add(getString(R.string.b_x));
                    linkedList2.add(1);
                    i17 = 11850;
                    tw4.e1.d(this, getString(R.string.hz3), linkedList, linkedList2, null, true, new z(this));
                } else {
                    i17 = 11850;
                    rg0.j1.i();
                    com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                    com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_MALL_INDEX_HAS_SHOWN_FTF_NOTICE_BOOLEAN;
                    if (((Boolean) r2VarD.m(y2Var, Boolean.FALSE)).booleanValue()) {
                        U6();
                    } else {
                        rg0.j1.i();
                        rg0.j1.u().d().x(y2Var, Boolean.TRUE);
                        tw4.e1.s(this, getString(R.string.kmt), "", new a0(this));
                    }
                }
                com.tencent.mm.wallet_core.model.n1.d(14, 0);
                g0Var3.c(i17, 3, 0);
                break;
            case 6:
                Intent intent4 = new Intent();
                intent4.putExtra("key_from_scene", 1);
                oq4.l.j(getContext(), "offline", ".ui.WalletOfflineEntranceUI", intent4, null);
                com.tencent.mm.wallet_core.model.n1.d(9, 0);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11850, 5, 0);
                break;
            case 7:
                Intent intent5 = new Intent();
                if (isTransparent()) {
                    intent5.putExtra("key_is_hide_progress", true);
                }
                intent5.putExtra("key_func_info", mallFunction);
                oq4.l.j(this, "recharge", ".ui.RechargeUI", intent5, null);
                break;
            case 8:
                Intent intent6 = new Intent();
                intent6.putExtra("BaseScanUI_select_scan_mode", 1);
                intent6.putExtra("key_scan_report_enter_scene", 3);
                oq4.l.j(getContext(), "scanner", ".ui.BaseScanUI", intent6, null);
                break;
            case 9:
                oq4.l.h(getContext(), "luckymoney", ".f2f.ui.LuckyMoneyF2FQRCodeUI");
                break;
        }
    }

    public abstract void Q6();

    public abstract boolean R6();

    public abstract void S6(View view);

    public abstract void T6();

    @Override // rf4.i0
    public void U5(int i16, Map map, Object[] objArr) {
        if (i16 != 12 || this.f139471g == null) {
            return;
        }
        a7();
    }

    public final void U6() {
        if (nt0.w1.J()) {
            com.tencent.mm.wallet_core.a.k(getContext(), "wallet_payu", "PayURemittanceProcess", null, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("pay_channel", 1);
        com.tencent.mm.wallet_core.a.k(getContext(), "remittance", "RemittanceProcess", bundle, null);
    }

    public abstract void V6();

    public abstract void W6();

    public abstract void X6();

    public abstract void Y6();

    public abstract void Z6();

    public abstract void a7();

    public void b7() {
        ArrayList arrayList;
        int i16;
        boolean z16 = true;
        showOptionMenu(true);
        i iVar = this.f139470f;
        ArrayList arrayList2 = this.f139474m;
        ArrayList arrayList3 = (ArrayList) iVar.f139616d;
        arrayList3.clear();
        if (arrayList2 != null) {
            int i17 = 0;
            while (i17 < arrayList2.size()) {
                ArrayList arrayList4 = new ArrayList();
                int i18 = 0;
                while (i18 < 3) {
                    int i19 = i17 + i18;
                    if (i19 >= arrayList2.size() || (i18 > 0 && i19 - 1 >= 0 && ((MallFunction) arrayList2.get(i16)).f169798p != ((MallFunction) arrayList2.get(i19)).f169798p)) {
                        break;
                    }
                    g gVar = new g(iVar);
                    gVar.f139606b = i19;
                    gVar.f139605a = (MallFunction) arrayList2.get(i19);
                    arrayList4.add(gVar);
                    i18++;
                }
                if (arrayList4.size() > 0) {
                    arrayList3.add(arrayList4);
                }
                i17 += i18;
            }
            iVar.f139623n = 0;
            iVar.f139624o = 0;
            Iterator it = arrayList3.iterator();
            int i26 = -1;
            while (it.hasNext()) {
                ArrayList arrayList5 = (ArrayList) it.next();
                if (arrayList5.size() > 0) {
                    if (i26 != -1 && i26 != ((g) arrayList5.get(0)).f139605a.f169798p) {
                        break;
                    }
                    iVar.f139623n += arrayList5.size();
                    iVar.f139624o++;
                    i26 = ((g) arrayList5.get(0)).f139605a.f169798p;
                }
            }
            iVar.f139624o--;
        }
        iVar.f139617e = d43.r.aa().fa(iVar.f139621i).f344995y;
        if (arrayList3.size() <= 3 || (arrayList = (ArrayList) arrayList3.get(3)) == null || arrayList.size() <= 0) {
            z16 = false;
        } else {
            int i27 = ((g) arrayList.get(0)).f139605a.f169798p;
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                MallFunction mallFunction = ((g) it5.next()).f139605a;
                if (mallFunction.f169798p != i27) {
                    break;
                } else if (i.d(mallFunction)) {
                    break;
                }
            }
            z16 = false;
        }
        iVar.f139625p = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FunctionListAdapter", "hasMoreNewAtFirstSectionBottom: %s", Boolean.valueOf(z16));
        iVar.notifyDataSetChanged();
        L6();
        Z6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean checkProcLife() {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bw8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new v(this));
        this.f139469e = (ListView) findViewById(R.id.j9u);
        T6();
        Q6();
        i iVar = new i(this, this.f139478q);
        this.f139470f = iVar;
        this.f139469e.setAdapter((ListAdapter) iVar);
        this.f139470f.f139618f = new y(this);
        S6(this.f139480s);
        this.f139472h = (TextView) findViewById(R.id.af7);
        Y6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isTransparent() {
        return (x8.K0(this.f139475n) && x8.K0(this.f139476o)) ? false : true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1) {
            rg0.j1.i();
            this.f139478q = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
            if (i17 == -1) {
                if (nt0.w1.A()) {
                    finish();
                    return;
                }
                finish();
                RequestEnterWalletEvent requestEnterWalletEvent = new RequestEnterWalletEvent();
                requestEnterWalletEvent.f52040g.f213304a = getContext();
                requestEnterWalletEvent.e();
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "onCreate", null);
        super.onCreate(bundle);
        if (!rg0.j1.a()) {
            finish();
        }
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        this.f139478q = getIntent().getIntExtra("key_wallet_region", iIntValue);
        String stringExtra = getIntent().getStringExtra("key_uuid");
        this.f139473i = stringExtra;
        if (x8.K0(stringExtra)) {
            this.f139473i = UUID.randomUUID().toString();
        }
        addSceneEndListener(com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX);
        ((a3) bv4.n0.c(a3.class)).Fa().a(this);
        this.f139475n = getIntent().getStringExtra("key_func_id");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "mFuncId:" + this.f139475n + " wallet_region: " + this.f139478q + " walletType: " + nt0.w1.n() + " default_region: " + iIntValue, null);
        this.f139476o = getIntent().getStringExtra("key_native_url");
        StringBuilder sb6 = new StringBuilder("mNativeUrl:");
        sb6.append(this.f139476o);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", sb6.toString(), null);
        if (isTransparent()) {
            return;
        }
        M6();
        setContentViewVisibility(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "index Oncreate", null);
        W6();
        initView();
        sf4.f.a();
        V6();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "hy: use default controller for MallIndexUI", null);
        X6();
        if (nt0.w1.J()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MallIndexBaseUI", "it is payu account ,not initFingerPrint", null);
        } else {
            fq2.a aVar = (fq2.a) rg0.j1.s(fq2.a.class);
            if (aVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "IFingerPrintMgr is not null, do showFingerPrintEntrance()", null);
                ((cq2.a) aVar).f(this);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MallIndexBaseUI", "IFingerPrintMgr is not null", null);
            }
        }
        com.tencent.mm.wallet_core.model.n1.d(1, 0);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11850, 1, 0);
        Looper.myQueue().addIdleHandler(new MallIndexBaseUI$$a());
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        removeSceneEndListener(com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX);
        ((a3) bv4.n0.c(a3.class)).Fa().b(this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onProgressFinish() {
        if (isTransparent()) {
            return true;
        }
        b7();
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        boolean z16 = true;
        mq4.f0.f306261a = 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "index onResume", null);
        if (!rg0.j1.a()) {
            finish();
        }
        if (!isTransparent()) {
            R6();
            if (d43.r.aa().da(this.f139478q) == null) {
                doSceneProgress(new d43.j(this.f139478q, sf4.d.a(), 0), true);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MallIndexBaseUI", "funcitonlist invalid", null);
                z16 = false;
            } else {
                doSceneProgress(new d43.j(this.f139478q, sf4.d.a(), 1), false);
                this.f139474m = d43.r.aa().da(this.f139478q);
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "has data", null);
                b7();
                return;
            }
            return;
        }
        ArrayList arrayListDa = d43.r.aa().da(this.f139478q);
        this.f139474m = arrayListDa;
        if (arrayListDa != null && arrayListDa.size() > 0) {
            MallFunction mallFunctionN6 = N6(this.f139474m);
            if (mallFunctionN6 == null) {
                mallFunctionN6 = O6(this.f139474m);
            }
            P6(mallFunctionN6, -1);
            finish();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "mFunctionList == null", null);
        try {
            if (getIntent().getIntExtra("key_scene", 0) == 1 || !x8.K0(this.f139476o)) {
                doSceneForceProgress(new d43.j(this.f139478q, sf4.d.a(), 0));
            } else {
                String stringExtra = getIntent().getStringExtra("key_url");
                doSceneForceProgress(new d43.j(this.f139478q, sf4.d.a(), getIntent().getStringExtra("key_app_id"), this.f139475n, stringExtra == null ? "" : stringExtra, 0));
            }
        } catch (UnsupportedEncodingException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MallIndexBaseUI", e16, "", new Object[0]);
            setResult(0);
            finish();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        MallFunction mallFunction;
        m5 m5Var;
        if (n1Var instanceof lf4.a) {
            if (i16 != 0 || i17 != 0) {
                finish();
                return true;
            }
            if (this.f139477p) {
                this.f139477p = false;
                if (((a3) bv4.n0.c(a3.class)).Ka().x0().field_is_reg == 0) {
                    com.tencent.mm.wallet_core.a.k(this, "wallet_payu", "PayUOpenProcess", null, null);
                    return true;
                }
            }
        }
        if (n1Var.getType() != 495) {
            return false;
        }
        d43.j jVar = (d43.j) n1Var;
        int i18 = this.f139478q;
        if (jVar.f208114g != i18) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "pass wallet local: %d cgi: %d", Integer.valueOf(i18), Integer.valueOf(jVar.f208114g));
        }
        if (!isTransparent()) {
            if (i16 == 0 && i17 == 0 && d43.r.aa().da(this.f139478q) != null && jVar.f208111d != null) {
                this.f139474m = d43.r.aa().da(this.f139478q);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "get from server now! " + this.f139478q + " " + this.f139474m.size(), null);
                sf4.f fVarB = sf4.f.b();
                ArrayList arrayList = this.f139474m;
                fVarB.getClass();
                if (arrayList != null) {
                    HashMap map = (HashMap) fVarB.f355721a;
                    HashSet hashSet = new HashSet(map.keySet());
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        hashSet.remove(((MallFunction) it.next()).f169789d);
                    }
                    Iterator it5 = hashSet.iterator();
                    while (it5.hasNext()) {
                        map.remove((String) it5.next());
                    }
                    fVarB.g();
                }
                if (!x8.L0(this.f139474m)) {
                    LinkedList linkedList = new LinkedList();
                    Iterator it6 = this.f139474m.iterator();
                    while (it6.hasNext()) {
                        MallFunction mallFunction2 = (MallFunction) it6.next();
                        if (!x8.K0(mallFunction2.f169794i)) {
                            linkedList.add(mallFunction2.f169794i);
                        }
                    }
                    if (!x8.L0(linkedList) && (m5Var = (m5) bv4.n0.c(m5.class)) != null) {
                        m5Var.Nb(linkedList);
                    }
                }
            }
            b7();
            boolean booleanExtra = getIntent().getBooleanExtra("key_wallet_has_red", false);
            if (this.f139469e.getChildCount() != 0) {
                int firstVisiblePosition = this.f139469e.getFirstVisiblePosition();
                int top = this.f139469e.getChildAt(0).getTop();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "initCheckNew %s fpos %s top %s", Boolean.valueOf(booleanExtra), Integer.valueOf(firstVisiblePosition), Integer.valueOf(top));
                if (firstVisiblePosition == 0 && top == 0 && booleanExtra && !this.f139482u && this.f139474m != null) {
                    this.f139482u = true;
                    int headerViewsCount = this.f139469e.getHeaderViewsCount() + this.f139470f.getCount();
                    List list = this.f139470f.f139616d;
                    if (list != null) {
                        ArrayList arrayList2 = (ArrayList) list;
                        int size = arrayList2.size() - 1;
                        while (true) {
                            if (size <= 0) {
                                break;
                            }
                            Iterator it7 = ((ArrayList) arrayList2.get(size)).iterator();
                            while (it7.hasNext()) {
                                g gVar = (g) it7.next();
                                if (gVar != null && (mallFunction = gVar.f139605a) != null && i.d(mallFunction)) {
                                    int firstVisiblePosition2 = this.f139469e.getFirstVisiblePosition();
                                    int lastVisiblePosition = this.f139469e.getLastVisiblePosition();
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "get listview show top %s bottom %s redPos: %d", Integer.valueOf(firstVisiblePosition2), Integer.valueOf(lastVisiblePosition), Integer.valueOf(headerViewsCount));
                                    if (headerViewsCount < firstVisiblePosition2 || headerViewsCount > lastVisiblePosition) {
                                        int i19 = b.f139559c;
                                        int i26 = b.f139562f;
                                        int i27 = b.f139560d;
                                        int i28 = i26 + ((headerViewsCount + 1) * i27) + i19;
                                        if (headerViewsCount > 2) {
                                            i28 += i19;
                                        }
                                        if (headerViewsCount > 3) {
                                            i28 += i19;
                                        }
                                        int scrollY = (i28 + (i27 / 3)) - this.f139469e.getScrollY();
                                        int iL = oj.h(this).y;
                                        if (oj.k(this)) {
                                            iL -= oj.j(this);
                                        }
                                        if (getSupportActionBar() != null) {
                                            iL -= getSupportActionBar().l();
                                        }
                                        this.f139469e.smoothScrollBy(scrollY - iL, 1000);
                                    }
                                }
                            }
                            headerViewsCount--;
                            size--;
                        }
                    }
                }
            }
            Q6();
        } else if (i16 == 0 && i17 == 0 && jVar.f208111d != null) {
            if (getIntent().getIntExtra("key_scene", 0) == 1) {
                MallFunction mallFunctionN6 = N6(jVar.f208111d);
                if (mallFunctionN6 != null) {
                    P6(mallFunctionN6, -1);
                }
            } else if (x8.K0(this.f139476o)) {
                ArrayList arrayList3 = jVar.f208111d;
                if (arrayList3 != null && arrayList3.size() > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "functionScene.mFunctionList != null", null);
                    P6(N6(jVar.f208111d), -1);
                } else if (d43.r.aa().da(this.f139478q) == null || d43.r.aa().da(this.f139478q).size() <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MallIndexBaseUI", "SubCoreMall.getCore().getFunctionList() == null", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "SubCoreMall.getCore().getFunctionList() != null", null);
                    P6(N6(d43.r.aa().da(this.f139478q)), -1);
                }
            } else {
                MallFunction mallFunctionO6 = O6(jVar.f208111d);
                if (mallFunctionO6 == null) {
                    setResult(0);
                    finish();
                    return true;
                }
                P6(mallFunctionO6, -1);
            }
            setResult(-1);
            finish();
        } else {
            setResult(0);
            finish();
        }
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void setStatusColor() {
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void shouldFixStatusBar() {
    }
}
