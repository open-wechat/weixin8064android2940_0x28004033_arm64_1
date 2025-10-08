package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.JsapiResultEvent;
import com.tencent.mm.autogen.events.WalletOfflineRealNameNotifyEvent;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.BindCardOrder;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import dl.o10;
import dl.zh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WalletBindCardResultUI extends WalletBaseUI {
    public static final /* synthetic */ int H = 0;
    public Button A;
    public ViewGroup B;
    public com.tencent.mm.wallet_core.h F;

    /* renamed from: e, reason: collision with root package name */
    public BindCardOrder f169842e;

    /* renamed from: g, reason: collision with root package name */
    public PayInfo f169844g;

    /* renamed from: h, reason: collision with root package name */
    public String f169845h;

    /* renamed from: i, reason: collision with root package name */
    public String f169846i;

    /* renamed from: m, reason: collision with root package name */
    public int f169847m;

    /* renamed from: n, reason: collision with root package name */
    public rf4.t0 f169848n;

    /* renamed from: o, reason: collision with root package name */
    public i6 f169849o;

    /* renamed from: s, reason: collision with root package name */
    public TextView f169853s;

    /* renamed from: t, reason: collision with root package name */
    public Button f169854t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f169855u;

    /* renamed from: v, reason: collision with root package name */
    public ViewGroup f169856v;

    /* renamed from: w, reason: collision with root package name */
    public CdnImageView f169857w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f169858x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f169859y;

    /* renamed from: z, reason: collision with root package name */
    public View f169860z;

    /* renamed from: f, reason: collision with root package name */
    public boolean f169843f = false;

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f169850p = new HashMap();

    /* renamed from: q, reason: collision with root package name */
    public BindCardOrder f169851q = null;

    /* renamed from: r, reason: collision with root package name */
    public String f169852r = "-1";
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;
    public final IListener G = new IListener<WalletOfflineRealNameNotifyEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet_core.ui.WalletBindCardResultUI.1
        {
            this.__eventId = 201806318;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletOfflineRealNameNotifyEvent walletOfflineRealNameNotifyEvent = (WalletOfflineRealNameNotifyEvent) iEvent;
            if (!(walletOfflineRealNameNotifyEvent instanceof WalletOfflineRealNameNotifyEvent)) {
                return false;
            }
            nd3.a0 a0Var = walletOfflineRealNameNotifyEvent.f52303g.f213736a;
            if (!a0Var.f310272f) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBindCardResultUI", "block pass", null);
                return true;
            }
            boolean zEquals = "1".equals(a0Var.f310267a);
            o10 o10Var = walletOfflineRealNameNotifyEvent.f52303g;
            if (!zEquals && !"2".equals(o10Var.f213736a.f310267a)) {
                return false;
            }
            RealnameGuideHelper realnameGuideHelper = new RealnameGuideHelper();
            nd3.a0 a0Var2 = o10Var.f213736a;
            String str = a0Var2.f310267a;
            String str2 = a0Var2.f310268b;
            String str3 = a0Var2.f310269c;
            String str4 = a0Var2.f310270d;
            String str5 = a0Var2.f310271e;
            WalletBindCardResultUI walletBindCardResultUI = WalletBindCardResultUI.this;
            PayInfo payInfo = walletBindCardResultUI.f169844g;
            realnameGuideHelper.d(str, str2, str3, str4, str5, payInfo == null ? 0 : payInfo.f181649e);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBindCardResultUI", "receive guide", null);
            walletBindCardResultUI.getInput().putParcelable("key_realname_guide_helper", realnameGuideHelper);
            return false;
        }
    };

    public static void L6(WalletBindCardResultUI walletBindCardResultUI) {
        Object[] objArr = new Object[1];
        BindCardOrder bindCardOrder = walletBindCardResultUI.f169851q;
        objArr[0] = Long.valueOf(bindCardOrder != null ? bindCardOrder.f169588q.f345146a : 0L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBindCardResultUI", "onClickActivity, activityId: %s", objArr);
        BindCardOrder bindCardOrder2 = walletBindCardResultUI.f169851q;
        if (bindCardOrder2 == null || bindCardOrder2.f169588q.f345146a <= 0) {
            return;
        }
        walletBindCardResultUI.M6(2);
        walletBindCardResultUI.D = true;
        if (walletBindCardResultUI.f169852r.equals("-1") || walletBindCardResultUI.f169852r.equals("3")) {
            BindCardOrder bindCardOrder3 = walletBindCardResultUI.f169842e;
            int i16 = bindCardOrder3.f169581g;
            if (i16 == 6 && bindCardOrder3.f169589r != null) {
                BindCardOrder bindCardOrder4 = walletBindCardResultUI.f169851q;
                String str = bindCardOrder4.f169588q.f345146a + "";
                String str2 = bindCardOrder4.f169588q.f345148c + "";
                String str3 = bindCardOrder4.f169588q.f345149d + "";
                String str4 = bindCardOrder4.f169588q.f345150e + "";
                rf4.u0 u0Var = bindCardOrder4.f169588q;
                long j16 = u0Var.f345151f;
                long j17 = u0Var.f345147b;
                BindCardOrder bindCardOrder5 = walletBindCardResultUI.f169842e;
                walletBindCardResultUI.doSceneForceProgress(new jf4.s(bindCardOrder4, str, str2, str3, str4, j16, j17, bindCardOrder5.f169582h, bindCardOrder5.f169585n, bindCardOrder5.f169586o, bindCardOrder5.f169587p));
                return;
            }
            if (!(i16 == 1 && bindCardOrder3.f169589r != null) || com.tencent.mm.sdk.platformtools.x8.K0(walletBindCardResultUI.f169851q.f169589r.f345118a)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletBindCardResultUI", "promotion's activityActionType != ACTION_TYPE_NORMAL and url is null,unknow option", null);
                return;
            }
            HashMap map = walletBindCardResultUI.f169850p;
            if (map.containsKey(walletBindCardResultUI.f169851q.f169588q.f345146a + "")) {
                h6 h6Var = (h6) map.get(walletBindCardResultUI.f169851q.f169588q.f345146a + "");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBindCardResultUI", "go to new url %s", h6Var.f170275a);
                String str5 = h6Var.f170275a;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                    walletBindCardResultUI.N6();
                    com.tencent.mm.wallet_core.ui.r1.Y(walletBindCardResultUI, str5, false);
                    return;
                } else {
                    String str6 = walletBindCardResultUI.f169851q.f169589r.f345118a;
                    walletBindCardResultUI.N6();
                    com.tencent.mm.wallet_core.ui.r1.Y(walletBindCardResultUI, str6, false);
                    return;
                }
            }
            String str7 = walletBindCardResultUI.f169851q.f169589r.f345118a;
            String str8 = walletBindCardResultUI.f169851q.f169588q.f345146a + "";
            String str9 = walletBindCardResultUI.f169851q.f169588q.f345148c + "";
            String str10 = walletBindCardResultUI.f169851q.f169588q.f345149d + "";
            String str11 = walletBindCardResultUI.f169851q.f169588q.f345150e + "";
            String payReqKey = walletBindCardResultUI.getPayReqKey();
            rf4.u0 u0Var2 = walletBindCardResultUI.f169851q.f169588q;
            i6 i6Var = new i6(str8, str9, str10, str11, payReqKey, null, u0Var2.f345151f, u0Var2.f345147b, null);
            walletBindCardResultUI.N6();
            walletBindCardResultUI.f169849o = i6Var;
            com.tencent.mm.wallet_core.ui.r1.Z(walletBindCardResultUI, str7, false, 1);
        }
    }

    public void M6(int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        String str = "";
        if (this.f169842e.f169588q != null) {
            String str2 = this.f169842e.f169588q.f345146a + "";
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str2 != null) {
                str = str2;
            }
        }
        objArr[0] = str;
        objArr[1] = this.f169842e.f169585n;
        objArr[2] = Integer.valueOf(i16);
        objArr[3] = this.f169842e.f169582h;
        g0Var.c(14877, objArr);
    }

    public void N6() {
        if (this.f169843f) {
            return;
        }
        JsapiResultEvent jsapiResultEvent = new JsapiResultEvent();
        zh zhVar = jsapiResultEvent.f51796g;
        zhVar.f214742a = 4;
        zhVar.f214743b = getInput().getBoolean("intent_pay_end", false) ? -1 : 0;
        jsapiResultEvent.e();
        this.f169843f = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x022a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O6(boolean r26) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.WalletBindCardResultUI.O6(boolean):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5r;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
        }
        this.f169855u = (ImageView) findViewById(R.id.f43893ps2);
        this.f169853s = (TextView) findViewById(R.id.kr9);
        this.f169854t = (Button) findViewById(R.id.kqp);
        showHomeBtn(false);
        enableBackMenu(false);
        String string = getString(R.string.f46412v5);
        BindCardOrder bindCardOrder = this.f169842e;
        if (bindCardOrder == null || com.tencent.mm.sdk.platformtools.x8.K0(bindCardOrder.f169579e)) {
            this.f169854t.setText(string);
        } else {
            this.f169854t.setText(this.f169842e.f169579e);
        }
        this.f169854t.setOnClickListener(new n1(this));
        this.B = (ViewGroup) findViewById(R.id.pdc);
        this.f169856v = (ViewGroup) findViewById(R.id.o9w);
        CdnImageView cdnImageView = (CdnImageView) findViewById(R.id.o9y);
        this.f169857w = cdnImageView;
        cdnImageView.setUseSdcardCache(true);
        this.f169858x = (TextView) findViewById(R.id.o9v);
        this.f169859y = (TextView) findViewById(R.id.o_0);
        this.A = (Button) findViewById(R.id.o9t);
        this.f169860z = findViewById(R.id.o9x);
        this.B.setVisibility(4);
        this.f169853s.setText(this.f169842e.f169580f);
        O6(true);
        this.B.setVisibility(0);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f169842e.f169583i) || com.tencent.mm.sdk.platformtools.x8.K0(this.f169842e.f169584m)) {
            return;
        }
        TextView textView = (TextView) findViewById(R.id.kr_);
        BindCardOrder bindCardOrder2 = this.f169842e;
        textView.setText(getString(R.string.kgk, bindCardOrder2.f169583i, bindCardOrder2.f169584m));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBindCardResultUI", "onActivityResult %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBindCardResultUI", "do query pay arawrd", null);
            i6 i6Var = this.f169849o;
            String str = i6Var.f170297a;
            String str2 = i6Var.f170298b;
            String str3 = i6Var.f170299c;
            String str4 = i6Var.f170300d;
            long j16 = i6Var.f170303g;
            long j17 = i6Var.f170304h;
            BindCardOrder bindCardOrder = this.f169842e;
            String str5 = bindCardOrder.f169582h;
            String str6 = bindCardOrder.f169585n;
            int i18 = bindCardOrder.f169586o;
            doSceneProgress(new jf4.d0(str, str2, str3, str4, j16, j17, str5, str6, i18, i18));
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (eo.h.c(21)) {
            if (eo.h.c(23)) {
                getWindow().setStatusBarColor(getResources().getColor(R.color.aaw));
            } else {
                getWindow().setStatusBarColor(getResources().getColor(R.color.BW_90));
            }
        }
        setContentViewVisibility(4);
        com.tencent.mm.wallet_core.a.g(this);
        this.f169844g = (PayInfo) getInput().getParcelable("key_pay_info");
        getInput().getInt("key_pay_type", -1);
        BindCardOrder bindCardOrder = (BindCardOrder) getInput().getParcelable("key_bindcard_value_result");
        if (bindCardOrder == null) {
            bindCardOrder = new BindCardOrder();
        }
        this.f169842e = bindCardOrder;
        setContentViewVisibility(0);
        initView();
        this.F = getProcess();
        this.f169853s.setText(this.f169842e.f169580f);
        M6(1);
        addSceneEndListener(1979);
        this.G.alive();
        this.E = true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, android.app.Activity
    public Dialog onCreateDialog(int i16) {
        tw4.e1.g(getContext(), getString(R.string.ksp), getResources().getStringArray(R.array.f34881am), "", new s1(this));
        return null;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.G.dead();
        removeSceneEndListener(1979);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        Bundle bundle = new Bundle();
        com.tencent.mm.wallet_core.h hVar = this.F;
        if (hVar != null) {
            hVar.o(this, 0, bundle);
            return true;
        }
        finish();
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBindCardResultUI", "onResume, isFirstInit: %s activityPromotions: %s, isClickTinyappActivity: %s, isClickActivity: %s, recommendTinyAppInfo: %s", Boolean.valueOf(this.E), this.f169851q, Boolean.valueOf(this.C), Boolean.valueOf(this.D), this.f169848n);
        if (this.E) {
            this.E = false;
            return;
        }
        if (this.f169851q != null && this.D) {
            String str = this.f169851q.f169588q.f345146a + "";
            String str2 = this.f169851q.f169588q.f345148c + "";
            String str3 = this.f169851q.f169588q.f345149d + "";
            String str4 = this.f169851q.f169588q.f345150e + "";
            rf4.u0 u0Var = this.f169851q.f169588q;
            long j16 = u0Var.f345147b;
            long j17 = u0Var.f345151f;
            BindCardOrder bindCardOrder = this.f169842e;
            String str5 = bindCardOrder.f169582h;
            String str6 = bindCardOrder.f169585n;
            int i16 = bindCardOrder.f169586o;
            doSceneProgress(new jf4.d0(str, str2, str3, str4, j16, j17, str5, str6, i16, i16));
            return;
        }
        if (!this.C || this.f169848n == null) {
            return;
        }
        String str7 = this.f169842e.f169588q.f345146a + "";
        String str8 = this.f169842e.f169588q.f345148c + "";
        String str9 = this.f169842e.f169588q.f345149d + "";
        String str10 = this.f169842e.f169588q.f345150e + "";
        BindCardOrder bindCardOrder2 = this.f169842e;
        rf4.u0 u0Var2 = bindCardOrder2.f169588q;
        long j18 = u0Var2.f345151f;
        long j19 = u0Var2.f345147b;
        String str11 = bindCardOrder2.f169582h;
        String str12 = bindCardOrder2.f169585n;
        int i17 = bindCardOrder2.f169586o;
        doSceneProgress(new jf4.d0(str7, str8, str9, str10, j18, j19, str11, str12, i17, i17));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof jf4.d0) {
            if (i16 == 0 && i17 == 0) {
                jf4.d0 d0Var = (jf4.d0) n1Var;
                h6 h6Var = new h6(d0Var.f279660e);
                i6 i6Var = this.f169849o;
                HashMap map = this.f169850p;
                String str2 = d0Var.f279659d;
                if (i6Var != null || this.C) {
                    map.put(str2, h6Var);
                    O6(false);
                    this.B.setVisibility(0);
                }
            }
        } else if (n1Var instanceof jf4.s) {
            if (i16 != 0 || i17 != 0) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    str = getString(R.string.l0g);
                }
                tw4.e1.F(this, str, null, false, new t1(this));
                return true;
            }
            jf4.s sVar = (jf4.s) n1Var;
            String str3 = sVar.f279745d;
            BindCardOrder bindCardOrder = this.f169851q;
            if (bindCardOrder != null && bindCardOrder.f169588q.f345146a == sVar.f279748g.f169588q.f345146a) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBindCardResultUI", "activityAwardState: %s", bindCardOrder);
                this.f169852r = str3;
                O6(false);
                this.B.setVisibility(0);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(sVar.f279746e) && !"3".equals(str3)) {
                    this.A.setText(sVar.f279746e);
                }
            }
            if (!"-1".equals(str3) && !"0".equals(str3) && !com.tencent.mm.sdk.platformtools.x8.K0(sVar.f279747f)) {
                tw4.e1.E(this, sVar.f279747f, "", true);
            } else if ("0".equals(str3)) {
                co.a.makeText(this, !com.tencent.mm.sdk.platformtools.x8.K0(sVar.f279747f) ? sVar.f279747f : getString(R.string.kuz), 0).show();
            }
            return true;
        }
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity
    public void setContentViewVisibility(int i16) {
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletBindCardResultUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/wallet_core/ui/WalletBindCardResultUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
