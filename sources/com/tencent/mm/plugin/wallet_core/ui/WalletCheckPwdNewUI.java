package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WalletCheckPwdNewUI extends WalletBaseUI {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f169942i = 0;

    /* renamed from: e, reason: collision with root package name */
    public r3 f169943e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f169944f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f169945g;

    /* renamed from: h, reason: collision with root package name */
    public EditHintPasswdView f169946h;

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void cleanUiData(int i16) {
        this.f169946h.a();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34723e0, R.anim.f34724e1);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5z;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f169944f = (TextView) findViewById(R.id.pes);
        this.f169945g = (TextView) findViewById(R.id.pen);
        this.f169946h = (EditHintPasswdView) findViewById(R.id.hdh);
        com.tencent.mm.wallet_core.ui.r1.d(this.f169944f);
        hideKeyboardPushDownBtn();
        z95.p.b(this.f169946h);
        this.f169946h.setOnInputValidListener(new q3(this));
        setEditFocusListener(this.f169946h, 0, false);
        showTenpayKB();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCheckPwdNewUI", "scene: %s", Integer.valueOf(intExtra));
        if (intExtra == 3) {
            this.f169943e = new l0(this);
        } else if (intExtra == 4) {
            this.f169943e = new com.tencent.mm.plugin.offline.ui.t3(this);
        } else {
            this.f169943e = new e0(this);
        }
        setActionbarColor(getResources().getColor(R.color.aaw));
        setMMTitle("");
        overridePendingTransition(R.anim.f34723e0, R.anim.f34724e1);
        initView();
        this.f169943e.onCreate();
        setBackBtn(new p3(this));
        if (com.tencent.mm.wallet_core.ui.r1.S()) {
            getWindow().addFlags(8192);
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_revert_overlay_hidden, false) || Build.VERSION.SDK_INT < 31) {
                return;
            }
            try {
                if (u3.j.a(getContext(), "android.permission.HIDE_OVERLAY_WINDOWS") == 0) {
                    getWindow().setHideOverlayWindows(true);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCheckPwdNewUI", "no permission", null);
                    ql3.f.INSTANCE.kvStat(28867, "100");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletCheckPwdNewUI", e16, "", new Object[0]);
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f169943e.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean zOnSceneEnd = this.f169943e.onSceneEnd(i16, i17, str, n1Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCheckPwdNewUI", "controller ret: %s", Boolean.valueOf(zOnSceneEnd));
        return zOnSceneEnd;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity
    public void setContentViewVisibility(int i16) {
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletCheckPwdNewUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/wallet_core/ui/WalletCheckPwdNewUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.wallet_core.utils.v.class);
    }
}
