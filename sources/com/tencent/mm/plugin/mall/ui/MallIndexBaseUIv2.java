package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RequestEnterWalletEvent;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import io.flutter.embedding.android.KeyboardMap;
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
import wq4.kt6;
import wq4.m6;
import wq4.nw2;
import wq4.o03;
import wq4.ot6;
import wq4.ow2;
import wq4.zt6;

/* loaded from: classes10.dex */
public abstract class MallIndexBaseUIv2 extends WalletBaseUI implements s20.e, rf4.i0 {

    /* renamed from: x */
    public static final String[] f139483x = {"moneydata.hk", "wechatpay.com.hk"};

    /* renamed from: h */
    public TextView f139487h;

    /* renamed from: i */
    public WcPayBannerView f139488i;

    /* renamed from: m */
    public String f139489m;

    /* renamed from: r */
    public int f139494r;

    /* renamed from: s */
    public View f139495s;

    /* renamed from: t */
    public View f139496t;

    /* renamed from: u */
    public RelativeLayout f139497u;

    /* renamed from: e */
    public ListView f139484e = null;

    /* renamed from: f */
    public o f139485f = null;

    /* renamed from: g */
    public TextView f139486g = null;

    /* renamed from: n */
    public ArrayList f139490n = null;

    /* renamed from: o */
    public ArrayList f139491o = null;

    /* renamed from: p */
    public String f139492p = null;

    /* renamed from: q */
    public String f139493q = null;

    /* renamed from: v */
    public boolean f139498v = false;

    /* renamed from: w */
    public boolean f139499w = false;

    /* JADX WARN: Code restructure failed: missing block: B:185:0x02a1, code lost:
    
        r0 = r0.buildUpon();
        r0.appendQueryParameter("wx_client_click_time", java.lang.String.valueOf(java.lang.System.currentTimeMillis()));
        r0.appendQueryParameter("wx_client_render_opt", java.lang.String.valueOf(r9));
        r0 = r0.build().toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "wrapUrlWithWebViewRenderOptParams src:%s", r6);
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "wrapUrlWithWebViewRenderOptParams wrapUrl:%s", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x02d9, code lost:
    
        r6 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void M6(com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2 r17, wq4.nw2 r18, int r19) {
        /*
            Method dump skipped, instructions count: 912
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2.M6(com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, wq4.nw2, int):void");
    }

    private MallFunction R6(List list) {
        if (list != null && list.size() != 0 && !TextUtils.isEmpty(this.f139492p)) {
            for (int i16 = 0; i16 < list.size(); i16++) {
                MallFunction mallFunction = (MallFunction) list.get(i16);
                if (mallFunction != null && this.f139492p.equals(mallFunction.f169789d)) {
                    return mallFunction;
                }
            }
        }
        return null;
    }

    private MallFunction S6(List list) {
        if (list != null && list.size() != 0 && !TextUtils.isEmpty(this.f139493q)) {
            for (int i16 = 0; i16 < list.size(); i16++) {
                MallFunction mallFunction = (MallFunction) list.get(i16);
                if (mallFunction != null && this.f139493q.equals(mallFunction.f169794i)) {
                    return mallFunction;
                }
            }
        }
        return null;
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
    }

    public final void L6() {
        ot6 ot6Var;
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        int lastVisiblePosition = this.f139484e.getLastVisiblePosition();
        if (lastVisiblePosition <= this.f139484e.getHeaderViewsCount()) {
            return;
        }
        int headerViewsCount = lastVisiblePosition <= this.f139484e.getHeaderViewsCount() + this.f139485f.getCount() ? lastVisiblePosition - this.f139484e.getHeaderViewsCount() : this.f139485f.getCount();
        List list = this.f139485f.f139672d;
        for (int i16 = 0; i16 < headerViewsCount; i16++) {
            Iterator it = ((ArrayList) ((ArrayList) list).get(i16)).iterator();
            while (it.hasNext()) {
                if (((m) it.next()) != null) {
                    sb6.append(Long.toString(r8.f139666a.f406084d.f404401d & KeyboardMap.kValueMask));
                    sb6.append(";");
                }
            }
        }
        int i17 = headerViewsCount - 1;
        if (i17 < 0) {
            return;
        }
        int iIntValue = ((Integer) sf4.d.e(this.f139494r).get(((m) ((ArrayList) ((ArrayList) list).get(i17)).get(0)).f139666a.f406091n)).intValue();
        int i18 = this.f139494r;
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = sf4.d.d(i18).f406173d;
        if (linkedList != null) {
            for (int i19 = 0; i19 < linkedList.size(); i19++) {
                ow2 ow2Var = (ow2) linkedList.get(i19);
                if (ow2Var != null && (ot6Var = ow2Var.f406852d) != null) {
                    arrayList.add(Integer.valueOf(ot6Var.f406792d));
                }
            }
        }
        for (int i26 = 0; i26 < iIntValue; i26++) {
            sb7.append(arrayList.get(i26));
            sb7.append(";");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "exposure report productID\uff1a%s\u3001groupId\uff1a%s", sb6, sb7);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20548, sb6, sb7);
    }

    public abstract void N6();

    public abstract void O6();

    public abstract void P6();

    public abstract int Q6();

    /* JADX WARN: Removed duplicated region for block: B:105:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void T6(com.tencent.mm.plugin.wallet_core.model.mall.MallFunction r12, int r13) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2.T6(com.tencent.mm.plugin.wallet_core.model.mall.MallFunction, int):void");
    }

    @Override // rf4.i0
    public void U5(int i16, Map map, Object[] objArr) {
        if (i16 != 12 || this.f139486g == null) {
            return;
        }
        d7();
    }

    public abstract void U6();

    public abstract boolean V6();

    public abstract void W6(View view);

    public abstract void X6();

    public void Y6() {
    }

    public abstract void Z6();

    public abstract void a7();

    public abstract void b7();

    public abstract void c7();

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean checkProcLife() {
        return false;
    }

    public abstract void d7();

    public void e7() {
        ot6 ot6Var;
        int i16;
        int i17;
        int i18;
        showOptionMenu(true);
        o oVar = this.f139485f;
        if (oVar != null) {
            ArrayList arrayList = this.f139491o;
            ArrayList arrayList2 = (ArrayList) oVar.f139672d;
            arrayList2.clear();
            if (arrayList != null) {
                for (int i19 = 0; i19 < arrayList.size(); i19 += i16) {
                    ArrayList arrayList3 = new ArrayList();
                    i16 = 0;
                    while (i16 < 4 && (i17 = i19 + i16) < arrayList.size() && (i16 <= 0 || i17 - 1 < 0 || ((nw2) arrayList.get(i18)).f406091n == ((nw2) arrayList.get(i17)).f406091n)) {
                        m mVar = new m(oVar);
                        mVar.f139667b = i17;
                        mVar.f139666a = (nw2) arrayList.get(i17);
                        arrayList3.add(mVar);
                        i16++;
                    }
                    if (arrayList3.size() > 0) {
                        arrayList2.add(arrayList3);
                    }
                }
            }
            SparseArray sparseArray = new SparseArray();
            LinkedList linkedList = sf4.d.d(oVar.f139677i).f406173d;
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    ow2 ow2Var = (ow2) it.next();
                    if (ow2Var != null && (ot6Var = ow2Var.f406852d) != null) {
                        sparseArray.put(ot6Var.f406792d, ot6Var.f406793e);
                    }
                }
            }
            oVar.f139673e = sparseArray;
            oVar.notifyDataSetChanged();
        }
        N6();
        O6();
        c7();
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
        setBackBtn(new c0(this));
        this.f139497u = (RelativeLayout) findViewById(R.id.m7o);
        this.f139484e = (ListView) findViewById(R.id.j9u);
        X6();
        U6();
        o oVar = new o(this, this.f139494r);
        this.f139485f = oVar;
        this.f139484e.setAdapter((ListAdapter) oVar);
        this.f139485f.f139674f = new f0(this);
        W6(this.f139495s);
        this.f139487h = (TextView) findViewById(R.id.af7);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.f139488i = wcPayBannerView;
        wcPayBannerView.a();
        b7();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isTransparent() {
        return (x8.K0(this.f139492p) && x8.K0(this.f139493q)) ? false : true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1) {
            rg0.j1.i();
            this.f139494r = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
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
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "onCreate", null);
        super.onCreate(bundle);
        if (!rg0.j1.a()) {
            finish();
        }
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        this.f139494r = getIntent().getIntExtra("key_wallet_region", iIntValue);
        String stringExtra = getIntent().getStringExtra("key_uuid");
        this.f139489m = stringExtra;
        if (x8.K0(stringExtra)) {
            this.f139489m = UUID.randomUUID().toString();
        }
        addSceneEndListener(com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX);
        addSceneEndListener(4362);
        ((a3) bv4.n0.c(a3.class)).Fa().a(this);
        this.f139492p = getIntent().getStringExtra("key_func_id");
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "mFuncId:" + this.f139492p + " wallet_region: " + this.f139494r + " walletType: " + nt0.w1.n() + " default_region: " + iIntValue, null);
        this.f139493q = getIntent().getStringExtra("key_native_url");
        StringBuilder sb6 = new StringBuilder("mNativeUrl:");
        sb6.append(this.f139493q);
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", sb6.toString(), null);
        if (isTransparent()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "Oncreate\uff1aisTransparent()", null);
            return;
        }
        P6();
        setContentViewVisibility(0);
        a7();
        initView();
        sf4.f.a();
        Z6();
        if (nt0.w1.J()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicorMsg.MallIndexBaseUIv2", "it is payu account ,not initFingerPrint", null);
        } else {
            fq2.a aVar = (fq2.a) rg0.j1.s(fq2.a.class);
            if (aVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "IFingerPrintMgr is not null, do showFingerPrintEntrance()", null);
                ((cq2.a) aVar).f(this);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicorMsg.MallIndexBaseUIv2", "IFingerPrintMgr is not null", null);
            }
        }
        com.tencent.mm.wallet_core.model.n1.d(1, 0);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11850, 1, 0);
        Looper.myQueue().addIdleHandler(new MallIndexBaseUIv2$$a());
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        removeSceneEndListener(com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX);
        removeSceneEndListener(4362);
        ((a3) bv4.n0.c(a3.class)).Fa().b(this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onProgressFinish() {
        if (isTransparent()) {
            return true;
        }
        e7();
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        RelativeLayout relativeLayout;
        super.onResume();
        boolean z16 = true;
        mq4.f0.f306261a = 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "onResume", null);
        if (!rg0.j1.a()) {
            finish();
        }
        if (!isTransparent() && (relativeLayout = this.f139497u) != null) {
            relativeLayout.post(new b0(this));
        }
        if (!isTransparent()) {
            V6();
            if (sf4.d.b(this.f139494r).size() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicorMsg.MallIndexBaseUIv2", "funcitonlist invalid", null);
                doSceneProgress(new d43.k(this.f139494r, false), true);
                z16 = false;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "funcitonlist has cache", null);
                doSceneProgress(new d43.k(this.f139494r, true), false);
                this.f139491o = sf4.d.b(this.f139494r);
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "has data", null);
                e7();
                L6();
                return;
            }
            return;
        }
        ArrayList arrayListDa = d43.r.aa().da(this.f139494r);
        this.f139490n = arrayListDa;
        if (arrayListDa != null && arrayListDa.size() > 0) {
            MallFunction mallFunctionR6 = R6(this.f139490n);
            if (mallFunctionR6 == null) {
                mallFunctionR6 = S6(this.f139490n);
            }
            T6(mallFunctionR6, -1);
            finish();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "mFunctionList == null", null);
        try {
            if (getIntent().getIntExtra("key_scene", 0) == 1 || !x8.K0(this.f139493q)) {
                doSceneForceProgress(new d43.j(this.f139494r, sf4.d.a(), 0));
            } else {
                String stringExtra = getIntent().getStringExtra("key_url");
                doSceneForceProgress(new d43.j(this.f139494r, sf4.d.a(), getIntent().getStringExtra("key_app_id"), this.f139492p, stringExtra == null ? "" : stringExtra, 0));
            }
        } catch (UnsupportedEncodingException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicorMsg.MallIndexBaseUIv2", e16, "", new Object[0]);
            setResult(0);
            finish();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        zt6 zt6Var;
        nw2 nw2Var;
        n1Var.getType();
        if (n1Var.getType() != 4362) {
            if (n1Var.getType() != 495) {
                return false;
            }
            d43.j jVar = (d43.j) n1Var;
            int i18 = this.f139494r;
            if (jVar.f208114g != i18) {
                com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "pass wallet local: %d cgi: %d", Integer.valueOf(i18), Integer.valueOf(jVar.f208114g));
            }
            if (isTransparent()) {
                if (i16 == 0 && i17 == 0 && jVar.f208111d != null) {
                    if (getIntent().getIntExtra("key_scene", 0) == 1) {
                        MallFunction mallFunctionR6 = R6(jVar.f208111d);
                        if (mallFunctionR6 != null) {
                            T6(mallFunctionR6, -1);
                        }
                    } else if (x8.K0(this.f139493q)) {
                        ArrayList arrayList = jVar.f208111d;
                        if (arrayList != null && arrayList.size() > 0) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "functionScene.mFunctionList != null", null);
                            T6(R6(jVar.f208111d), -1);
                        } else if (d43.r.aa().da(this.f139494r) == null || d43.r.aa().da(this.f139494r).size() <= 0) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicorMsg.MallIndexBaseUIv2", "SubCoreMall.getCore().getFunctionList() == null", null);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "SubCoreMall.getCore().getFunctionList() != null", null);
                            T6(R6(d43.r.aa().da(this.f139494r)), -1);
                        }
                    } else {
                        MallFunction mallFunctionS6 = S6(jVar.f208111d);
                        if (mallFunctionS6 == null) {
                            setResult(0);
                            finish();
                            return true;
                        }
                        T6(mallFunctionS6, -1);
                    }
                    setResult(-1);
                    finish();
                } else {
                    setResult(0);
                    finish();
                }
            }
            return true;
        }
        d43.k kVar = (d43.k) n1Var;
        int i19 = this.f139494r;
        if (kVar.f208118g != i19) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "pass wallet local: %d cgi: %d", Integer.valueOf(i19), Integer.valueOf(kVar.f208118g));
        }
        if (i16 == 0 && i17 == 0) {
            this.f139491o = sf4.d.b(this.f139494r);
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "get from server now! " + this.f139494r + " " + this.f139491o.size(), null);
            sf4.f fVarB = sf4.f.b();
            ArrayList arrayList2 = this.f139491o;
            fVarB.getClass();
            if (arrayList2 != null) {
                HashMap map = (HashMap) fVarB.f355721a;
                HashSet hashSet = new HashSet(map.keySet());
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    hashSet.remove(((nw2) it.next()).f406084d.f404401d + "");
                }
                Iterator it5 = hashSet.iterator();
                while (it5.hasNext()) {
                    map.remove((String) it5.next());
                }
                fVarB.g();
            }
        }
        e7();
        boolean booleanExtra = getIntent().getBooleanExtra("key_wallet_has_red", false);
        if (this.f139484e.getChildCount() != 0) {
            int firstVisiblePosition = this.f139484e.getFirstVisiblePosition();
            int top = this.f139484e.getChildAt(0).getTop();
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "initCheckNew %s fpos %s top %s", Boolean.valueOf(booleanExtra), Integer.valueOf(firstVisiblePosition), Integer.valueOf(top));
            if (firstVisiblePosition == 0 && top == 0 && booleanExtra && !this.f139498v && this.f139491o != null) {
                this.f139498v = true;
                int headerViewsCount = this.f139484e.getHeaderViewsCount() + this.f139485f.getCount();
                com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "mFunctionsGv.getHeaderViewsCount()\uff1a %s mFunctionAdapter.getCount(): %s", Integer.valueOf(this.f139484e.getHeaderViewsCount()), Integer.valueOf(this.f139485f.getCount()));
                List list = this.f139485f.f139672d;
                if (list != null) {
                    ArrayList arrayList3 = (ArrayList) list;
                    int size = arrayList3.size() - 1;
                    while (true) {
                        if (size <= 0) {
                            break;
                        }
                        Iterator it6 = ((ArrayList) arrayList3.get(size)).iterator();
                        while (it6.hasNext()) {
                            m mVar = (m) it6.next();
                            if (mVar != null && (nw2Var = mVar.f139666a) != null && o.c(nw2Var)) {
                                int firstVisiblePosition2 = this.f139484e.getFirstVisiblePosition();
                                int lastVisiblePosition = this.f139484e.getLastVisiblePosition();
                                com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "get listview show top %s bottom %s redPos: %d", Integer.valueOf(firstVisiblePosition2), Integer.valueOf(lastVisiblePosition), Integer.valueOf(headerViewsCount));
                                if (headerViewsCount < firstVisiblePosition2 || headerViewsCount > lastVisiblePosition) {
                                    int iQ6 = Q6() + (b.f139560d * (headerViewsCount + 1)) + ((is4.a.b(getContext(), 48) + is4.a.b(getContext(), 8)) * ((Integer) sf4.d.e(this.f139494r).get(mVar.f139666a.f406091n)).intValue());
                                    int iL = oj.h(this).y;
                                    if (oj.k(this)) {
                                        iL -= oj.j(this);
                                    }
                                    if (getSupportActionBar() != null) {
                                        iL -= getSupportActionBar().l();
                                    }
                                    this.f139484e.smoothScrollBy(((iQ6 - iL) - this.f139484e.getScrollY()) + (b.f139560d / 3), 1000);
                                    nw2 nw2Var2 = mVar.f139666a;
                                    com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "offset function is %s, groupName is %s", nw2Var2.f406084d.f404402e, Integer.valueOf(nw2Var2.f406091n));
                                } else {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "the last redDot item is visible", null);
                                }
                            }
                        }
                        headerViewsCount--;
                        size--;
                    }
                }
            }
        }
        U6();
        L6();
        ArrayList arrayList4 = this.f139491o;
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            LinkedList linkedList = new LinkedList();
            Iterator it7 = arrayList4.iterator();
            while (it7.hasNext()) {
                nw2 nw2Var3 = (nw2) it7.next();
                kt6 kt6Var = nw2Var3.f406086f;
                if (kt6Var != null && kt6Var.f403447g == 2 && (zt6Var = kt6Var.f403446f) != null && !TextUtils.isEmpty(zt6Var.f416381d)) {
                    linkedList.add(nw2Var3.f406086f.f403446f.f416381d);
                }
            }
            if (!linkedList.isEmpty()) {
                ((m5) bv4.n0.c(m5.class)).u4(linkedList);
            }
        }
        ArrayList arrayList5 = this.f139491o;
        if (arrayList5 != null && arrayList5.size() > 0) {
            Iterator it8 = this.f139491o.iterator();
            while (true) {
                if (!it8.hasNext()) {
                    break;
                }
                kt6 kt6Var2 = ((nw2) it8.next()).f406086f;
                if (kt6Var2 != null && kt6Var2.f403447g == 2) {
                    ((h4) bv4.n0.c(h4.class)).ng(r5.G);
                    break;
                }
            }
        }
        if (kVar.f208117f == null) {
            new o03();
        }
        o03 o03Var = kVar.f208117f;
        if (o03Var == null) {
            o03Var = new o03();
        }
        m6 m6Var = o03Var.f406175f;
        if (m6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "alert info is null", null);
        } else if (!m6Var.f404686d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "need alert is false", null);
        } else if (this.f139499w) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "has show tips halfpage, ignore show", null);
        } else {
            o3 o3Var = new o3(getContext(), 2, 3, false);
            View viewInflate = View.inflate(getContext(), R.layout.dv7, null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.obc);
            if (x8.K0(m6Var.f404687e)) {
                textView.setText("");
            } else {
                textView.setText(m6Var.f404687e);
            }
            oj.p0(textView.getPaint());
            o3Var.s(viewInflate);
            View viewInflate2 = View.inflate(getContext(), R.layout.dv6, null);
            TextView textView2 = (TextView) viewInflate2.findViewById(R.id.cgi);
            if (x8.K0(m6Var.f404688f)) {
                textView2.setText("");
            } else {
                textView2.setText(m6Var.f404688f);
            }
            o3Var.j(viewInflate2);
            if (x8.K0(m6Var.f404689g)) {
                o3Var.w(getResources().getString(R.string.vi));
            } else {
                o3Var.w(m6Var.f404689g);
            }
            o3Var.v(1);
            o3Var.x(getResources().getColor(R.color.fa));
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "show alert dialog, title is : %s, desc is : %s", textView.getText(), textView2.getText());
            o3Var.F = new g0(this, o3Var);
            this.f139499w = true;
            Y6();
            o3Var.A();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14419, this.f139489m, 7);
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

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(g43.c.class);
        hashSet.add(g43.e.class);
    }
}
