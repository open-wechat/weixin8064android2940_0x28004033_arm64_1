package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WebViewCloseWindowEvent;
import com.tencent.mm.autogen.events.WebViewUIDestroyEvent;
import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;
import com.tencent.mm.plugin.wallet_core.ui.x4;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import pb0.a3;
import wq4.ey4;
import wq4.mt6;
import wq4.nt6;
import wq4.qt6;
import wq4.ru4;

/* loaded from: classes10.dex */
public class MallIndexOSUIv2 extends MallIndexBaseUIv2 {
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final IListener f139506J;
    public final IListener K;

    /* renamed from: y, reason: collision with root package name */
    public int f139507y = 1;

    /* renamed from: z, reason: collision with root package name */
    public final t0[] f139508z = new t0[3];
    public rf4.s1 A = new rf4.s1();
    public TextView B = null;
    public View C = null;
    public long D = 0;
    public boolean E = false;
    public long F = 0;
    public boolean G = false;
    public String H = "";

    /* renamed from: com.tencent.mm.plugin.mall.ui.MallIndexOSUIv2$2, reason: invalid class name */
    public class AnonymousClass2 extends IListener<WebViewUIDestroyEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1681666147;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WebViewUIDestroyEvent webViewUIDestroyEvent = (WebViewUIDestroyEvent) iEvent;
            String str = webViewUIDestroyEvent.f52334g.f214141a;
            MallIndexOSUIv2 mallIndexOSUIv2 = MallIndexOSUIv2.this;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "WebViewUIDestroyEvent %s isCloseWindow %s", str, Boolean.valueOf(mallIndexOSUIv2.G));
            String str2 = mallIndexOSUIv2.H;
            if (str2 == null || !str2.equals(webViewUIDestroyEvent.f52334g.f214141a)) {
                return false;
            }
            x3.i(new o0(this), 500L);
            return false;
        }
    }

    public MallIndexOSUIv2() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f139506J = new IListener<WebViewCloseWindowEvent>(b0Var) { // from class: com.tencent.mm.plugin.mall.ui.MallIndexOSUIv2.1
            {
                this.__eventId = -704562821;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WebViewCloseWindowEvent webViewCloseWindowEvent = (WebViewCloseWindowEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "WebViewCloseWindowEventListener %s", webViewCloseWindowEvent.f52329g.f213739a);
                MallIndexOSUIv2 mallIndexOSUIv2 = MallIndexOSUIv2.this;
                String str = mallIndexOSUIv2.H;
                if (str == null || !str.equals(webViewCloseWindowEvent.f52329g.f213739a)) {
                    return false;
                }
                mallIndexOSUIv2.G = true;
                return false;
            }
        };
        this.K = new AnonymousClass2(b0Var);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void N6() {
        removeAllOptionMenu();
        addIconOptionMenu(0, R.raw.icons_outlined_more, new s0(this));
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void O6() {
        View view = this.f139495s;
        if (view == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "header = null", null);
            return;
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.gyc);
        if (linearLayout == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "headerContentLayout = null", null);
            return;
        }
        if (js4.d.b()) {
            linearLayout.setBackgroundResource(R.drawable.ann);
        }
        linearLayout.post(new p0(this, linearLayout));
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void P6() throws Resources.NotFoundException {
        int color = getResources().getColor(R.color.f36204xr);
        setActionbarColor(color);
        hideActionbarLine();
        findViewById(R.id.m7o).setBackgroundColor(color);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public int Q6() {
        return this.I;
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void T6(MallFunction mallFunction, int i16) {
        super.T6(mallFunction, i16);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        String str = mallFunction.f169795m;
        Long lValueOf = Long.valueOf(x8.E1(mallFunction.f169789d));
        rg0.j1.i();
        g0Var.c(13720, str, lValueOf, (Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0));
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void U6() {
        View viewInflate = View.inflate(this, R.layout.bvy, null);
        this.C = viewInflate;
        viewInflate.setClickable(false);
        this.C.setEnabled(false);
        this.B = (TextView) this.C.findViewById(R.id.pew);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public boolean V6() {
        t0[] t0VarArr;
        View view;
        char c16;
        mt6 mt6Var = this.A.f345125q;
        int i16 = 0;
        while (true) {
            t0VarArr = this.f139508z;
            if (i16 >= t0VarArr.length) {
                break;
            }
            View view2 = t0VarArr[i16].f139712a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/mall/ui/MallIndexOSUIv2", "initGreyArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/mall/ui/MallIndexOSUIv2", "initGreyArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t0VarArr[i16].f139713b.setImageBitmap(null);
            i16++;
        }
        for (int i17 = 0; i17 < mt6Var.f405160d.size() && i17 < t0VarArr.length; i17++) {
            nt6 nt6Var = (nt6) mt6Var.f405160d.get(i17);
            View view3 = t0VarArr[i17].f139712a;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/mall/ui/MallIndexOSUIv2", "initGreyArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/mall/ui/MallIndexOSUIv2", "initGreyArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t0VarArr[i17].f139713b.setUrl(yy0.j1.b(nt6Var.f406013e));
            t0VarArr[i17].f139713b.setVisibility(0);
            t0VarArr[i17].f139714c.setText(yy0.j1.b(nt6Var.f406012d));
            String strB = yy0.j1.b(nt6Var.f406015g);
            if (x8.K0(strB)) {
                c16 = '\b';
                t0VarArr[i17].f139715d.setVisibility(8);
            } else {
                t0VarArr[i17].f139715d.setText(strB);
                t0VarArr[i17].f139715d.setVisibility(0);
                c16 = '\b';
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "item %s name: %s,desc:%s,url %s,", Integer.valueOf(i17), nt6Var.f406012d, strB, yy0.j1.b(nt6Var.f406013e));
            t0VarArr[i17].f139712a.setOnClickListener(new q0(this, nt6Var));
        }
        ListView listView = this.f139484e;
        if (listView != null && (view = this.C) != null && !this.E) {
            listView.addFooterView(view);
            this.E = true;
        }
        if (!x8.K0(this.A.f345132x)) {
            this.B.setText(this.A.f345132x);
            this.B.setVisibility(0);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void W6(View view) {
        t0 t0Var = new t0();
        t0[] t0VarArr = this.f139508z;
        t0VarArr[0] = t0Var;
        t0Var.f139712a = view.findViewById(R.id.j9l);
        f7(t0VarArr[0]);
        t0 t0Var2 = new t0();
        t0VarArr[1] = t0Var2;
        t0Var2.f139712a = view.findViewById(R.id.j9m);
        f7(t0VarArr[1]);
        t0 t0Var3 = new t0();
        t0VarArr[2] = t0Var3;
        t0Var3.f139712a = view.findViewById(R.id.j9n);
        f7(t0VarArr[2]);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void X6() {
        View viewInflate = ad.b(this).inflate(R.layout.f45289bw3, (ViewGroup) null);
        this.f139495s = viewInflate;
        this.f139484e.addHeaderView(viewInflate);
        O6();
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void Z6() {
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void a7() {
        String strDa = ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).da();
        if (x8.K0(strDa)) {
            setMMTitle(this.A.f345128t);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "get wechat user wallet entry : %s", strDa);
            setMMTitle(strDa);
        }
        String str = this.A.f345129u;
        if (x8.K0(str)) {
            return;
        }
        setMMSubTitle(str);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void b7() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.kfo);
        TextView textView = this.f139487h;
        rf4.s1 s1Var = this.A;
        com.tencent.mm.wallet_core.ui.r1.u0(viewGroup, textView, "1", s1Var.f345130v, s1Var.f345131w);
        if (x8.K0(this.A.f345130v)) {
            return;
        }
        v0 v0Var = (v0) component(v0.class);
        v0Var.focusOrder().next(R.id.kfo).next(R.id.khd);
        v0Var.findViewById(R.id.kfo).sendAccessibilityEvent(8);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void c7() {
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void d7() {
    }

    public final void f7(t0 t0Var) {
        t0Var.f139713b = (CdnImageView) t0Var.f139712a.findViewById(R.id.hhz);
        t0Var.f139714c = (TextView) t0Var.f139712a.findViewById(R.id.hjn);
        t0Var.f139715d = (TextView) t0Var.f139712a.findViewById(R.id.hhg);
        if (js4.d.b()) {
            t0Var.f139715d.setTextColor(getContext().getResources().getColor(R.color.f36366ab0));
        } else {
            t0Var.f139715d.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        }
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        ListView listView = this.f139484e;
        int i16 = b.f139557a;
        listView.setPadding(i16, 0, i16, 0);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "onActivityResult requestCode %s resultCode %s", Integer.valueOf(i16), Integer.valueOf(i17));
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        LinkedList linkedList;
        m2.f139670a = true;
        b.c(this);
        customfixStatusbar(true);
        super.onCreate(bundle);
        this.A = ((a3) bv4.n0.c(a3.class)).Ra().x0(this.f139494r);
        addSceneEndListener(1577);
        rf4.s1 s1Var = this.A;
        if (s1Var != null) {
            mt6 mt6Var = s1Var.f345125q;
            if (!(mt6Var == null || (linkedList = mt6Var.f405160d) == null || linkedList.size() == 0)) {
                doSceneProgress(new d43.l(), false);
                return;
            }
        }
        doSceneProgress(new d43.l(), true);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1577);
        this.f139506J.dead();
        this.K.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        int i16 = this.f139507y;
        if (i16 == 1 || i16 == 2) {
            this.f139507y = 0;
        } else {
            int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("OverseaPayWalletInfoRefreshInternal", 15) * 1000;
            if (iB > 15000) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "svrTime is : %d, large than 15000, use default time 15000", Integer.valueOf(iB));
                ql3.f.INSTANCE.kvStat(34167, "5");
                iB = 15000;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "checkUpdate svrTime: %d lastUpdateTime : %d  curTime %d", Integer.valueOf(iB), Long.valueOf(this.D), Long.valueOf(jCurrentTimeMillis));
            if (jCurrentTimeMillis - this.D >= iB) {
                this.D = System.currentTimeMillis();
                doSceneProgress(new d43.l(), false);
            }
        }
        a7();
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        ey4 ey4Var;
        super.onSceneEnd(i16, i17, str, n1Var);
        if (n1Var.getType() == 1577) {
            d43.l lVar = (d43.l) n1Var;
            ru4 ru4Var = lVar.f208122g;
            qt6 qt6Var = lVar.f208121f;
            if ((qt6Var == null ? 0 : qt6Var.f408487d) == 1) {
                if (!x8.K0(qt6Var == null ? "" : qt6Var.f408488e)) {
                    if (isFinishing() || isDestroyed()) {
                        return true;
                    }
                    if (System.currentTimeMillis() - this.F > 500) {
                        this.F = System.currentTimeMillis();
                        this.f139506J.alive();
                        this.K.alive();
                        Bundle bundle = new Bundle();
                        qt6 qt6Var2 = lVar.f208121f;
                        this.H = qt6Var2 != null ? qt6Var2.f408488e : "";
                        Intent intent = new Intent();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "startWebViewUI %s", this.H);
                        bundle.putString("KoriginUrl", this.H);
                        bundle.putBoolean("KIsHKAgreeUrl", true);
                        intent.putExtra("rawUrl", this.H);
                        intent.putExtra("jsapiargs", bundle);
                        intent.putExtra("geta8key_username", nt0.w1.s());
                        intent.putExtra("pay_channel", 1);
                        com.tencent.mm.wallet_core.ui.r1.X(getContext(), intent, 4);
                    }
                }
            }
            this.A = ((a3) bv4.n0.c(a3.class)).Ra().x0(this.f139494r);
            b7();
            V6();
            a7();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "showGetNewWalletTip call", null);
            boolean z16 = this.A.f345127s;
            rg0.j1.i();
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_HAD_SHOW_WALLET_MULTI_WALLET_GUIDE_BOOLEAN;
            Object objM = r2VarD.m(y2Var, Boolean.FALSE);
            boolean zBooleanValue = objM != null ? ((Boolean) objM).booleanValue() : false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "showGetNewWalletTip hadShow=" + zBooleanValue + ";isswc=" + z16, null);
            if (!zBooleanValue && z16) {
                rg0.j1.i();
                rg0.j1.u().d().x(y2Var, Boolean.TRUE);
                x4.b(this);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "[checkShowComplianceHalfPage]", null);
            if (isFinishing() || isDestroyed()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "isFinishing() || isDestroyed()", null);
            } else if (ru4Var != null && (ey4Var = ru4Var.f409303r) != null && ey4Var.f398627d) {
                try {
                    String base64Data = Base64.encodeToString(ey4Var.f398628e.toByteArray(), 2);
                    kotlin.jvm.internal.o.g(base64Data, "base64Data");
                    byte[] bArrDecode = Base64.decode(base64Data, 0);
                    kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
                    if (!(bArrDecode.length == 0)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                        iTransmitKvDataCreate.putBinary("half_page_view_data", bArrDecode);
                        iTransmitKvDataCreate.putLong("usecase_platform_session", jCurrentTimeMillis);
                        mq4.p pVar = (mq4.p) bv4.n0.c(mq4.p.class);
                        if (pVar != null) {
                            pVar.startUseCase("complianceHalfPage", iTransmitKvDataCreate, new com.tencent.mm.plugin.wallet_core.utils.y(null));
                        }
                    }
                    this.f139507y = 2;
                } catch (IOException unused) {
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(v0.class);
    }
}
