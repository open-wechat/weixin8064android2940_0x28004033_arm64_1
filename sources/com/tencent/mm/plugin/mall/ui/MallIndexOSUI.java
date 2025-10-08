package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WebViewCloseWindowEvent;
import com.tencent.mm.autogen.events.WebViewUIDestroyEvent;
import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import pb0.a3;
import wq4.mt6;
import wq4.nt6;
import wq4.qt6;

/* loaded from: classes10.dex */
public class MallIndexOSUI extends MallIndexBaseUI {
    public final IListener H;
    public final IListener I;

    /* renamed from: w, reason: collision with root package name */
    public final l0[] f139500w = new l0[4];

    /* renamed from: x, reason: collision with root package name */
    public rf4.s1 f139501x = new rf4.s1();

    /* renamed from: y, reason: collision with root package name */
    public TextView f139502y = null;

    /* renamed from: z, reason: collision with root package name */
    public long f139503z = 0;
    public View A = null;
    public boolean B = false;
    public boolean C = false;
    public long D = 0;
    public boolean E = false;
    public String F = "";
    public boolean G = true;

    /* renamed from: com.tencent.mm.plugin.mall.ui.MallIndexOSUI$2, reason: invalid class name */
    public class AnonymousClass2 extends IListener<WebViewUIDestroyEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1681666147;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WebViewUIDestroyEvent webViewUIDestroyEvent = (WebViewUIDestroyEvent) iEvent;
            String str = webViewUIDestroyEvent.f52334g.f214141a;
            MallIndexOSUI mallIndexOSUI = MallIndexOSUI.this;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUI", "WebViewUIDestroyEvent %s isCloseWindow %s", str, Boolean.valueOf(mallIndexOSUI.E));
            String str2 = mallIndexOSUI.F;
            if (str2 == null || !str2.equals(webViewUIDestroyEvent.f52334g.f214141a)) {
                return false;
            }
            x3.i(new h0(this), 500L);
            return false;
        }
    }

    public MallIndexOSUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.H = new IListener<WebViewCloseWindowEvent>(b0Var) { // from class: com.tencent.mm.plugin.mall.ui.MallIndexOSUI.1
            {
                this.__eventId = -704562821;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WebViewCloseWindowEvent webViewCloseWindowEvent = (WebViewCloseWindowEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUI", "WebViewCloseWindowEventListener %s", webViewCloseWindowEvent.f52329g.f213739a);
                MallIndexOSUI mallIndexOSUI = MallIndexOSUI.this;
                String str = mallIndexOSUI.F;
                if (str == null || !str.equals(webViewCloseWindowEvent.f52329g.f213739a)) {
                    return false;
                }
                mallIndexOSUI.E = true;
                return false;
            }
        };
        this.I = new AnonymousClass2(b0Var);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void L6() {
        removeAllOptionMenu();
        addIconOptionMenu(0, R.raw.icons_outlined_more, new k0(this));
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void M6() throws Resources.NotFoundException {
        int color = getResources().getColor(R.color.f36204xr);
        setActionbarColor(color);
        hideActionbarLine();
        findViewById(R.id.m7o).setBackgroundColor(color);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void P6(MallFunction mallFunction, int i16) {
        super.P6(mallFunction, i16);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        String str = mallFunction.f169795m;
        Long lValueOf = Long.valueOf(x8.E1(mallFunction.f169789d));
        rg0.j1.i();
        g0Var.c(13720, str, lValueOf, (Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0));
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void Q6() {
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public boolean R6() {
        l0[] l0VarArr;
        View view;
        mt6 mt6Var = this.f139501x.f345125q;
        int i16 = 0;
        while (true) {
            l0VarArr = this.f139500w;
            if (i16 >= l0VarArr.length) {
                break;
            }
            View view2 = l0VarArr[i16].f139658a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/mall/ui/MallIndexOSUI", "initGreyArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/mall/ui/MallIndexOSUI", "initGreyArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            l0VarArr[i16].f139659b.setImageBitmap(null);
            i16++;
        }
        for (int i17 = 0; i17 < mt6Var.f405160d.size() && i17 < l0VarArr.length; i17++) {
            nt6 nt6Var = (nt6) mt6Var.f405160d.get(i17);
            View view3 = l0VarArr[i17].f139658a;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/mall/ui/MallIndexOSUI", "initGreyArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/mall/ui/MallIndexOSUI", "initGreyArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            l0VarArr[i17].f139659b.setUrl(yy0.j1.b(nt6Var.f406013e));
            l0VarArr[i17].f139659b.setVisibility(0);
            l0VarArr[i17].f139660c.setText(yy0.j1.b(nt6Var.f406012d));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUI", "item %d url %s", Integer.valueOf(i17), yy0.j1.b(nt6Var.f406013e));
            l0VarArr[i17].f139661d.setVisibility(8);
            String strB = yy0.j1.b(nt6Var.f406015g);
            if (!x8.K0(strB)) {
                l0VarArr[i17].f139661d.setText(strB);
                l0VarArr[i17].f139661d.setVisibility(0);
            }
            l0VarArr[i17].f139658a.setOnClickListener(new i0(this, nt6Var));
        }
        ListView listView = this.f139469e;
        if (listView != null && (view = this.A) != null && !this.B) {
            listView.addFooterView(view);
            this.B = true;
        }
        if (!x8.K0(this.f139501x.f345132x)) {
            this.f139502y.setText(this.f139501x.f345132x);
            this.f139502y.setVisibility(0);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void S6(View view) {
        l0 l0Var = new l0(this);
        l0[] l0VarArr = this.f139500w;
        l0VarArr[0] = l0Var;
        l0Var.f139658a = view.findViewById(R.id.khd);
        l0VarArr[0].f139659b = (CdnImageView) view.findViewById(R.id.khg);
        l0VarArr[0].f139659b.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
        l0VarArr[0].f139660c = (TextView) view.findViewById(R.id.kho);
        l0VarArr[0].f139661d = (TextView) view.findViewById(R.id.dlp);
        l0VarArr[0].f139659b.setVisibility(4);
        l0 l0Var2 = new l0(this);
        l0VarArr[1] = l0Var2;
        l0Var2.f139658a = view.findViewById(R.id.acb);
        l0VarArr[1].f139659b = (CdnImageView) view.findViewById(R.id.acp);
        l0VarArr[1].f139659b.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
        l0VarArr[1].f139660c = (TextView) view.findViewById(R.id.acw);
        l0VarArr[1].f139661d = (TextView) view.findViewById(R.id.aco);
        l0VarArr[1].f139659b.setVisibility(4);
        l0 l0Var3 = new l0(this);
        l0VarArr[2] = l0Var3;
        l0Var3.f139658a = view.findViewById(R.id.adv);
        l0VarArr[2].f139659b = (CdnImageView) view.findViewById(R.id.aeq);
        l0VarArr[2].f139659b.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
        l0VarArr[2].f139660c = (TextView) view.findViewById(R.id.aew);
        l0VarArr[2].f139661d = (TextView) view.findViewById(R.id.dlq);
        l0VarArr[2].f139659b.setVisibility(4);
        l0 l0Var4 = new l0(this);
        l0VarArr[3] = l0Var4;
        l0Var4.f139658a = view.findViewById(R.id.iu8);
        l0VarArr[3].f139659b = (CdnImageView) view.findViewById(R.id.ixc);
        l0VarArr[3].f139660c = (TextView) view.findViewById(R.id.ixv);
        l0VarArr[3].f139659b.setVisibility(4);
        View view2 = l0VarArr[3].f139658a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/mall/ui/MallIndexOSUI", "initGreyAreaView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/mall/ui/MallIndexOSUI", "initGreyAreaView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void T6() {
        View viewInflate = ad.b(this).inflate(R.layout.bw7, (ViewGroup) null);
        this.f139480s = viewInflate;
        this.f139469e.addHeaderView(viewInflate);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void V6() {
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void W6() {
        String strDa = ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).da();
        if (x8.K0(strDa)) {
            setMMTitle(this.f139501x.f345128t);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUI", "get wechat user wallet entry : %s", strDa);
            setMMTitle(strDa);
        }
        String str = this.f139501x.f345129u;
        if (x8.K0(str)) {
            return;
        }
        setMMSubTitle(str);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void X6() {
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void Y6() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.kfo);
        TextView textView = this.f139472h;
        rf4.s1 s1Var = this.f139501x;
        com.tencent.mm.wallet_core.ui.r1.u0(viewGroup, textView, "1", s1Var.f345130v, s1Var.f345131w);
        if (x8.K0(this.f139501x.f345130v)) {
            return;
        }
        n0 n0Var = (n0) component(n0.class);
        n0Var.focusOrder().next(R.id.kfo).next(R.id.khd);
        n0Var.findViewById(R.id.kfo).sendAccessibilityEvent(8);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void Z6() {
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void a7() {
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        this.C = true;
        super.finish();
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        ListView listView = this.f139469e;
        int i16 = b.f139557a;
        listView.setPadding(i16, 0, i16, 0);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUI", "onActivityResult requestCode %s resultCode %s", Integer.valueOf(i16), Integer.valueOf(i17));
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        LinkedList linkedList;
        boolean z16 = true;
        m2.f139670a = true;
        b.b(this, false, false);
        customfixStatusbar(true);
        super.onCreate(bundle);
        View viewInflate = View.inflate(this, R.layout.bvy, null);
        this.A = viewInflate;
        viewInflate.setClickable(false);
        this.A.setEnabled(false);
        this.f139502y = (TextView) this.A.findViewById(R.id.pew);
        this.f139501x = ((a3) bv4.n0.c(a3.class)).Ra().x0(this.f139478q);
        addSceneEndListener(1577);
        d43.l lVar = new d43.l();
        rf4.s1 s1Var = this.f139501x;
        if (s1Var != null) {
            mt6 mt6Var = s1Var.f345125q;
            if (mt6Var != null && (linkedList = mt6Var.f405160d) != null && linkedList.size() != 0) {
                z16 = false;
            }
            if (!z16) {
                doSceneProgress(lVar, false);
                return;
            }
        }
        doSceneForceProgress(lVar);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1577);
        this.H.dead();
        this.I.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.G) {
            this.G = false;
        } else {
            if (System.currentTimeMillis() - this.f139503z >= ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("OverseaPayWalletInfoRefreshInternal", 15) * 1000) {
                this.f139503z = System.currentTimeMillis();
                doSceneProgress(new d43.l(), false);
            }
        }
        W6();
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        super.onSceneEnd(i16, i17, str, n1Var);
        if (n1Var.getType() == 1577) {
            d43.l lVar = (d43.l) n1Var;
            qt6 qt6Var = lVar.f208121f;
            if ((qt6Var == null ? 0 : qt6Var.f408487d) == 1) {
                if (!x8.K0(qt6Var == null ? "" : qt6Var.f408488e)) {
                    if (this.C) {
                        return true;
                    }
                    if (System.currentTimeMillis() - this.D > 500) {
                        this.D = System.currentTimeMillis();
                        this.H.alive();
                        this.I.alive();
                        Bundle bundle = new Bundle();
                        qt6 qt6Var2 = lVar.f208121f;
                        this.F = qt6Var2 != null ? qt6Var2.f408488e : "";
                        Intent intent = new Intent();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUI", "startWebViewUI %s", this.F);
                        bundle.putString("KoriginUrl", this.F);
                        bundle.putBoolean("KIsHKAgreeUrl", true);
                        intent.putExtra("rawUrl", this.F);
                        intent.putExtra("jsapiargs", bundle);
                        intent.putExtra("geta8key_username", nt0.w1.s());
                        intent.putExtra("pay_channel", 1);
                        com.tencent.mm.wallet_core.ui.r1.X(getContext(), intent, 4);
                    }
                }
            }
            this.f139501x = ((a3) bv4.n0.c(a3.class)).Ra().x0(this.f139478q);
            Y6();
            R6();
            W6();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUI", "showGetNewWalletTip call", null);
            boolean z16 = this.f139501x.f345127s;
            rg0.j1.i();
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_HAD_SHOW_WALLET_MULTI_WALLET_GUIDE_BOOLEAN;
            Object objM = r2VarD.m(y2Var, Boolean.FALSE);
            boolean zBooleanValue = objM != null ? ((Boolean) objM).booleanValue() : false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUI", "showGetNewWalletTip hadShow=" + zBooleanValue + ";isswc=" + z16, null);
            if (!zBooleanValue && z16) {
                rg0.j1.i();
                rg0.j1.u().d().x(y2Var, Boolean.TRUE);
                tw4.e1.F(this, getString(R.string.gr8), null, true, null);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(n0.class);
    }
}
