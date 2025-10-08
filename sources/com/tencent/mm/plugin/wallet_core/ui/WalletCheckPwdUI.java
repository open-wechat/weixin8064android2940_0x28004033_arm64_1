package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OpenFingerPrintAuthEvent;
import com.tencent.mm.autogen.events.ReleaseFingerPrintAuthEvent;
import com.tencent.mm.autogen.events.WalletEndResultEvent;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import dl.qn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import wq4.a00;
import wq4.dz;
import wq4.ra6;
import wq4.yu4;

@tw4.a(1)
/* loaded from: classes10.dex */
public class WalletCheckPwdUI extends WalletBaseUI {
    public static final /* synthetic */ int C = 0;
    public int A;

    /* renamed from: e */
    public EditHintPasswdView f169947e;

    /* renamed from: f */
    public LinearLayout f169948f;

    /* renamed from: g */
    public TextView f169949g;

    /* renamed from: h */
    public TextView f169950h;

    /* renamed from: i */
    public TextView f169951i;

    /* renamed from: m */
    public TextView f169952m;

    /* renamed from: n */
    public ScrollView f169953n;

    /* renamed from: q */
    public String f169956q;

    /* renamed from: r */
    public String f169957r;

    /* renamed from: u */
    public int f169960u;

    /* renamed from: v */
    public boolean f169961v;

    /* renamed from: w */
    public String f169962w;

    /* renamed from: x */
    public String f169963x;

    /* renamed from: y */
    public String f169964y;

    /* renamed from: z */
    public Animation f169965z;

    /* renamed from: o */
    public boolean f169954o = false;

    /* renamed from: p */
    public boolean f169955p = false;

    /* renamed from: s */
    public int f169958s = 0;

    /* renamed from: t */
    public int f169959t = 0;
    public String B = "";

    public final void L6() {
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "hy: send release FPManager", null);
        new ReleaseFingerPrintAuthEvent().e();
    }

    public final void M6() {
        this.f169961v = true;
        i14.n.b();
        OpenFingerPrintAuthEvent openFingerPrintAuthEvent = new OpenFingerPrintAuthEvent();
        String str = this.f169962w;
        qn qnVar = openFingerPrintAuthEvent.f51943g;
        qnVar.f213932a = str;
        qnVar.f213933b = 1;
        qnVar.f213934c = new z3(this, openFingerPrintAuthEvent);
        openFingerPrintAuthEvent.b(Looper.getMainLooper());
    }

    public final void N6(int i16) {
        if (getIntent().getBooleanExtra("from_kinda", false)) {
            WalletEndResultEvent walletEndResultEvent = new WalletEndResultEvent();
            walletEndResultEvent.f52294g.f212776a = i16;
            walletEndResultEvent.e();
        }
    }

    public final void O6(yu4 yu4Var) {
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(yu4Var != null);
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "[setTitleByScene] has info\uff1a %s", objArr);
        com.tencent.mm.wallet_core.h process = getProcess();
        if (process != null) {
            this.f169963x = getString(R.string.kk5);
            if (!"UnbindProcess".equals(process.e())) {
                if (process instanceof hf4.j) {
                    this.f169950h.setText(R.string.kmo);
                    this.f169951i.setText(this.f169963x);
                    return;
                } else if ("ModifyPwdProcess".equals(process.e())) {
                    this.f169950h.setText(R.string.krk);
                    this.f169951i.setText(this.f169963x);
                    return;
                } else {
                    if ("OfflineProcess".equals(process.e())) {
                        this.f169950h.setText(R.string.kk4);
                        this.f169951i.setText(this.f169963x);
                        return;
                    }
                    return;
                }
            }
            String string = process.f200444c.getString("key_check_pwd_title");
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                this.f169950h.setText(R.string.kn3);
            } else {
                this.f169950h.setText(string);
            }
            this.f169951i.setText(this.f169963x);
            if (yu4Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(yu4Var.f415540d)) {
                com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "[setTitleByScene] title : %s", yu4Var.f415540d);
                this.f169950h.setText(yu4Var.f415540d);
            }
            if (yu4Var == null || com.tencent.mm.sdk.platformtools.x8.K0(yu4Var.f415541e)) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "[setTitleByScene] paypwd_desc : %s", yu4Var.f415541e);
            this.f169951i.setText(yu4Var.f415541e);
        }
    }

    public final void P6(yu4 yu4Var) {
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(yu4Var != null);
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "[updateByJsApiPageMsgInfo] has info\uff1a %s", objArr);
        if (yu4Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(yu4Var.f415540d)) {
            this.f169950h.setText(yu4Var.f415540d);
        }
        if (yu4Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(yu4Var.f415541e)) {
            this.f169951i.setText(yu4Var.f415541e);
        }
        O6(yu4Var);
    }

    public final void Q6() {
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "change mode: %s", Integer.valueOf(this.f169958s));
        if (this.f169958s == 1) {
            this.f169948f.setVisibility(0);
            this.f169947e.setVisibility(8);
            this.f169952m.setText(R.string.kjz);
            this.f169948f.postDelayed(new x3(this), 300L);
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f169964y)) {
                this.f169951i.setText(R.string.kk1);
                return;
            } else {
                this.f169951i.setText(this.f169964y);
                return;
            }
        }
        this.f169948f.setVisibility(8);
        this.f169947e.a();
        this.f169947e.setVisibility(0);
        this.f169952m.setText(R.string.kjy);
        showTenpayKB();
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f169963x)) {
            this.f169951i.setText(R.string.kk5);
        } else {
            this.f169951i.setText(this.f169963x);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void cleanUiData(int i16) {
        EditHintPasswdView editHintPasswdView = this.f169947e;
        if (editHintPasswdView != null) {
            editHintPasswdView.a();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.A == 0) {
            overridePendingTransition(0, R.anim.e1);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void forceCancel() {
        cleanScenes();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5z;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        EditHintPasswdView editHintPasswdView = (EditHintPasswdView) findViewById(R.id.hdh);
        this.f169947e = editHintPasswdView;
        z95.p.b(editHintPasswdView);
        this.f169947e.setOnInputValidListener(new t3(this));
        this.f169953n = (ScrollView) findViewById(R.id.pgr);
        this.f169948f = (LinearLayout) findViewById(R.id.g5t);
        this.f169950h = (TextView) findViewById(R.id.pes);
        this.f169951i = (TextView) findViewById(R.id.pen);
        this.f169949g = (TextView) findViewById(R.id.g5w);
        TextView textView = (TextView) findViewById(R.id.pgo);
        this.f169952m = textView;
        textView.setOnClickListener(new u3(this));
        com.tencent.mm.wallet_core.ui.r1.d(this.f169950h);
        setTenpayKBStateListener(new w3(this));
        hideKeyboardPushDownBtn();
        setEditFocusListener(this.f169947e, 0, false);
        showTenpayKB();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isTransparent() {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return getInput().getInt("key_pay_flag", 0) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0114  */
    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.WalletCheckPwdUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f169961v) {
            L6();
        }
        removeSceneEndListener(580);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        View view = this.mKBLayout;
        if (view == null || !view.isShown()) {
            return super.onKeyUp(i16, keyEvent);
        }
        View view2 = this.mKBLayout;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletCheckPwdUI", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletCheckPwdUI", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f169958s = 0;
        Q6();
        L6();
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_checkpwd_remove_listener_on_destroy, 1) != 0) {
            removeSceneEndListener(580);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        EditHintPasswdView editHintPasswdView = this.f169947e;
        if (editHintPasswdView != null) {
            editHintPasswdView.a();
        }
        super.onResume();
        addSceneEndListener(580);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            EditHintPasswdView editHintPasswdView = this.f169947e;
            if (editHintPasswdView != null) {
                editHintPasswdView.a();
            }
            if (!(n1Var instanceof jf4.d) && !(n1Var instanceof jf4.e)) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "check jsapi fail", null);
            com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(this);
            if (hVarG == null || !hVarG.e().equals("UnbindProcess")) {
                setResult(0);
                N6(0);
                finish();
            } else {
                setResult(1);
                hVarG.f200444c.putInt("key_process_result_code", 1);
                com.tencent.mm.wallet_core.a.d(this, hVarG.f200444c);
            }
            return true;
        }
        if (n1Var instanceof jf4.x) {
            Bundle input = getInput();
            input.putString("key_pwd1", this.f169947e.getText());
            input.putString("key_bind_card_user_token", ((jf4.x) n1Var).f279756e);
            com.tencent.mm.wallet_core.a.d(this, input);
            EditHintPasswdView editHintPasswdView2 = this.f169947e;
            if (editHintPasswdView2 != null) {
                editHintPasswdView2.a();
            }
            finish();
        } else if (n1Var instanceof jf4.e0) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.B) || !"1".equals(this.B)) {
                tw4.e1.S(this, getString(R.string.kk9));
            }
            com.tencent.mm.wallet_core.h hVarG2 = com.tencent.mm.wallet_core.a.g(this);
            if (hVarG2 != null) {
                hVarG2.f200444c.putInt("key_process_result_code", -1);
            }
            com.tencent.mm.wallet_core.a.d(this, hVarG2.f200444c);
            EditHintPasswdView editHintPasswdView3 = this.f169947e;
            if (editHintPasswdView3 != null) {
                editHintPasswdView3.a();
            }
            finish();
        } else if (n1Var instanceof jf4.d) {
            jf4.d dVar = (jf4.d) n1Var;
            mq4.x.f306284a = dVar.K();
            com.tencent.mm.modelbase.o oVar = dVar.f279658e;
            this.f169956q = ((dz) oVar.f66621b.f66604a).f397777f;
            setResult(-1);
            P6(((dz) oVar.f66621b.f66604a).f397778g);
            setContentViewVisibility(0);
        } else if (n1Var instanceof jf4.e) {
            jf4.e eVar = (jf4.e) n1Var;
            a00 a00Var = eVar.f279663f;
            this.f169956q = a00Var.f394335f;
            String str2 = a00Var.f394337h;
            this.f169962w = str2;
            mq4.x.f306284a = str2;
            yu4 yu4Var = a00Var.f394336g;
            if (yu4Var != null) {
                this.f169963x = yu4Var.f415541e;
                this.f169964y = yu4Var.f415542f;
            }
            setResult(-1);
            P6(eVar.f279663f.f394336g);
            ra6 ra6Var = eVar.f279663f.f394338i;
            if (ra6Var != null && ra6Var.f408927e != null) {
                fq2.a aVar = (fq2.a) rg0.j1.s(fq2.a.class);
                if (ra6Var.f408926d == 1 && ra6Var.f408929g == 1 && aVar.r9() && aVar.H6() && !aVar.w2()) {
                    com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "can use touch pay", null);
                    this.f169958s = 1;
                    com.tencent.mm.protobuf.g gVar = ra6Var.f408927e;
                    cq2.d2 d2Var = cq2.d2.IML;
                    if (gVar != null) {
                        d2Var.f205292d = gVar.i();
                    }
                    d2Var.f205294f = ra6Var.f408928f == 1;
                    M6();
                    this.f169952m.setVisibility(0);
                }
            }
            Q6();
            setContentViewVisibility(0);
            ((TextView) ((com.tencent.mm.plugin.wallet_core.utils.v) component(com.tencent.mm.plugin.wallet_core.utils.v.class)).getContext().findViewById(R.id.pen)).sendAccessibilityEvent(128);
        } else if (n1Var instanceof jf4.y) {
            jf4.y yVar = (jf4.y) n1Var;
            if (yVar.f279759e == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "need free sms", null);
                Bundle bundle = new Bundle();
                bundle.putString("key_pwd1", this.f169957r);
                bundle.putString("key_jsapi_token", this.f169956q);
                bundle.putString("key_relation_key", yVar.f279761g);
                bundle.putString("key_mobile", yVar.f279760f);
                com.tencent.mm.wallet_core.a.j(this, z4.class, bundle, new y3(this));
            } else {
                Intent intent = new Intent();
                intent.putExtra("token", yVar.f279758d);
                setResult(-1, intent);
                N6(-1);
                finish();
            }
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity
    public void setContentViewVisibility(int i16) {
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletCheckPwdUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/wallet_core/ui/WalletCheckPwdUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.wallet_core.utils.v.class);
    }
}
