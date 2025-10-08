package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.oj;
import java.util.regex.Pattern;
import wq4.qd4;

/* loaded from: classes7.dex */
public class WalletDelayTransferSettingUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f168824v = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f168825e;

    /* renamed from: f, reason: collision with root package name */
    public long f168826f;

    /* renamed from: g, reason: collision with root package name */
    public WalletDelayTransferUISelectPreference f168827g;

    /* renamed from: h, reason: collision with root package name */
    public WalletDelayTransferUISelectPreference f168828h;

    /* renamed from: i, reason: collision with root package name */
    public WalletDelayTransferUISelectPreference f168829i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f168830m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f168831n;

    /* renamed from: o, reason: collision with root package name */
    public String f168832o;

    /* renamed from: p, reason: collision with root package name */
    public String f168833p;

    /* renamed from: q, reason: collision with root package name */
    public String f168834q;

    /* renamed from: s, reason: collision with root package name */
    public String f168836s;

    /* renamed from: r, reason: collision with root package name */
    public int f168835r = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f168837t = 1;

    /* renamed from: u, reason: collision with root package name */
    public int f168838u = 0;

    public final boolean M6(int i16) {
        return (this.f168826f & ((long) i16)) != 0;
    }

    public final void N6() {
        if (this.f168835r != 1 || x8.K0(this.f168836s)) {
            removeAllOptionMenu();
        } else {
            addIconOptionMenu(0, R.drawable.chy, new l(this));
        }
    }

    public final void O6(boolean z16) {
        if (M6(16)) {
            this.f168827g.L = false;
            this.f168828h.L = true;
            this.f168829i.L = false;
            if (z16) {
                return;
            }
            this.f168838u = 2;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23319, Integer.valueOf(this.f168837t), Integer.valueOf(this.f168838u), 0);
            return;
        }
        if (M6(32)) {
            this.f168827g.L = false;
            this.f168828h.L = false;
            this.f168829i.L = true;
            if (z16) {
                return;
            }
            this.f168838u = 3;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23319, Integer.valueOf(this.f168837t), Integer.valueOf(this.f168838u), 0);
            return;
        }
        this.f168827g.L = true;
        this.f168828h.L = false;
        this.f168829i.L = false;
        if (z16) {
            return;
        }
        this.f168838u = 1;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23319, Integer.valueOf(this.f168837t), Integer.valueOf(this.f168838u), 0);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public View getBottomView() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(0, 0, 0, is4.a.f(getContext(), R.dimen.f36474bu));
        linearLayout.setOrientation(1);
        Button button = new Button(getContext());
        linearLayout.addView(button);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(button.getLayoutParams());
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.gravity = 17;
        button.setTextColor(getResources().getColor(R.color.f35675io));
        button.setBackground(getDrawable(R.drawable.f37860jk));
        button.setTextSize(1, 17.0f);
        button.setPadding(is4.a.f(getContext(), R.dimen.f36673hb), 0, is4.a.f(getContext(), R.dimen.f36673hb), 0);
        button.setMinHeight(is4.a.f(getContext(), R.dimen.f36692hu));
        button.setMinWidth(is4.a.f(getContext(), R.dimen.f36694hw));
        button.setText(getString(R.string.kfd));
        button.setGravity(17);
        button.setLayoutParams(layoutParams);
        button.setOnClickListener(new n(this));
        return linearLayout;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getHeaderResourceId() {
        return R.layout.d6c;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f168827g = (WalletDelayTransferUISelectPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168825e).h("wallet_transfer_realtime");
        this.f168828h = (WalletDelayTransferUISelectPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168825e).h("wallet_transfer_2h");
        this.f168829i = (WalletDelayTransferUISelectPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168825e).h("wallet_transfer_24h");
        TextView textView = (TextView) findViewById(R.id.csz);
        this.f168830m = textView;
        oj.o0(textView.getPaint(), 0.8f);
        this.f168831n = (TextView) findViewById(R.id.csy);
        this.f168827g.M(8);
        this.f168828h.M(8);
        this.f168829i.M(8);
        O6(false);
        setBackBtn(new m(this));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        boolean zK;
        fixStatusbar(true);
        super.onCreate(bundle);
        setMMTitle("");
        setActionbarColor(getContext().getResources().getColor(R.color.f35332c));
        setBackGroundColorResource(R.color.f35332c);
        hideActionbarLine();
        this.f168825e = getPreferenceScreen();
        this.f168837t = getIntent().getIntExtra("key_scene", 1);
        if (getListView() != null) {
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.f36526d7);
            getListView().setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            getListView().setBackgroundColor(getContext().getResources().getColor(R.color.f35332c));
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.jlw);
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(getContext().getResources().getColor(R.color.f35332c));
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f168825e).g(R.xml.f50490d0);
        rg0.j1.i();
        this.f168826f = ((Long) rg0.j1.u().d().l(147457, 0L)).longValue();
        initView();
        rg0.j1.i();
        rg0.j1.n().f345592b.a(385, this);
        rg0.j1.i();
        this.f168832o = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_REMIND_WORDING_STRING, "");
        rg0.j1.i();
        this.f168833p = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_HALF_PAGE_WORDING_STRING, "");
        rg0.j1.i();
        this.f168834q = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_SWITCH_WORDING_STRING, "");
        rg0.j1.i();
        this.f168836s = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_DESC_URL_STRING, "");
        rg0.j1.i();
        this.f168835r = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_DESC_URL_FLAG_INT, 0)).intValue();
        if (x8.K0(this.f168832o) || x8.K0(this.f168834q) || x8.K0(this.f168836s) || x8.K0(this.f168833p)) {
            zK = jf4.k0.K(true, null, null);
        } else {
            this.f168831n.setText(this.f168832o);
            this.f168830m.setText(this.f168834q);
            N6();
            zK = jf4.k0.K(false, null, null);
        }
        Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
        if (zK) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletDelayTransferSettingUI", "no need do scene, remove listener", null);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(385, this);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletDelayTransferSettingUI", "do oplog, %s", Long.valueOf(this.f168826f));
        int i16 = M6(16) ? 1 : M6(32) ? 2 : 0;
        qd4 qd4Var = new qd4();
        qd4Var.f408213d = i16;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(205, qd4Var));
        rg0.j1.i();
        rg0.j1.n().f345592b.s(385, this);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if ("wallet_transfer_realtime".equals(str)) {
            this.f168826f = (-17) & this.f168826f & (-33);
        } else if ("wallet_transfer_2h".equals(str)) {
            this.f168826f = (this.f168826f & (-33)) | 16;
        } else if ("wallet_transfer_24h".equals(str)) {
            this.f168826f = (this.f168826f & (-17)) | 32;
        }
        O6(true);
        ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof jf4.k0)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletDelayTransferSettingUI", "other scene", null);
            return;
        }
        if (i16 == 0 && i17 == 0) {
            jf4.k0 k0Var = (jf4.k0) n1Var;
            String str2 = k0Var.f279705f;
            this.f168832o = str2;
            this.f168834q = k0Var.f279704e;
            this.f168836s = k0Var.f279708i;
            this.f168835r = k0Var.f279709m;
            this.f168833p = k0Var.f279706g;
            if (x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletDelayTransferSettingUI", "use hardcode wording", null);
                this.f168831n.setText(R.string.f49269kl1);
            } else {
                this.f168831n.setText(this.f168832o);
            }
            if (x8.K0(this.f168834q)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletDelayTransferSettingUI", "use hardcode title wording", null);
                this.f168830m.setText(R.string.ktl);
            } else {
                this.f168830m.setText(this.f168834q);
            }
            N6();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletDelayTransferSettingUI", "net error, use hardcode wording", null);
            this.f168831n.setText(R.string.f49269kl1);
            this.f168830m.setText(R.string.ktl);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f168825e).notifyDataSetChanged();
    }
}
