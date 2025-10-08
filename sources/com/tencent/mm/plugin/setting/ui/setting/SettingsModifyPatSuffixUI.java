package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.emoji.view.EmojiPanelInputComponent;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.widget.MMClearEditText;
import java.util.LinkedList;
import wq4.lq4;
import wq4.nd4;

@p55.d(0)
/* loaded from: classes7.dex */
public class SettingsModifyPatSuffixUI extends MMWizardActivity implements mq.k, s53.v {

    /* renamed from: f, reason: collision with root package name */
    public EmojiPanelInputComponent f151156f;

    /* renamed from: g, reason: collision with root package name */
    public MMClearEditText f151157g;

    /* renamed from: h, reason: collision with root package name */
    public Button f151158h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f151159i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f151160m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.e4 f151161n;

    /* renamed from: o, reason: collision with root package name */
    public int f151162o = 20;

    /* renamed from: p, reason: collision with root package name */
    public int f151163p = 1;

    /* renamed from: q, reason: collision with root package name */
    public final TextWatcher f151164q = new ai(this);

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f151158h.getLayoutParams();
        if (z16) {
            layoutParams.bottomMargin = is4.a.b(this, 16) + i16;
        } else {
            layoutParams.bottomMargin = is4.a.b(this, 96);
        }
        this.f151158h.setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.clt;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        this.f151156f = (EmojiPanelInputComponent) findViewById(R.id.hde);
        this.f151158h = (Button) findViewById(R.id.kao);
        this.f151157g = (MMClearEditText) findViewById(R.id.kpy);
        this.f151159i = (TextView) findViewById(R.id.kpz);
        this.f151158h.setOnClickListener(new yh(this));
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_PAT_SUFFIX_STRING_SYNC, null);
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_PAT_SUFFIX_VERSION_INT_SYNC, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsModifyPatSuffixUI", "curSuffix %s, suffixVersion %d", str, Integer.valueOf(iR));
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            if (iR == 0 && com.tencent.mm.sdk.platformtools.k2.j()) {
                str = "\u7684" + str;
            }
            MMClearEditText mMClearEditText = this.f151157g;
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            mMClearEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, str));
            this.f151157g.setSelection(str.length());
        }
        this.f151157g.requestFocus();
        this.f151157g.addTextChangedListener(this.f151164q);
        ((lv0.f) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Fa()).a(222, this, true);
        setBackBtn(new zh(this));
        this.f151156f.setMMEditText(this.f151157g);
        this.f151156f.setVisibility(4);
        this.f151156f.setInputComponentListener(this);
        if (this.f151157g.getText().length() > 0) {
            this.f151156f.setSmileySendButtonEnable(true);
        } else {
            this.f151156f.setSmileySendButtonEnable(false);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20379, "" + System.currentTimeMillis(), 3, 0, Integer.valueOf(this.f151163p));
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getBooleanExtra("jumptoPat", false)) {
            this.f151163p = 2;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20379, "" + System.currentTimeMillis(), 1, 0, Integer.valueOf(this.f151163p));
        this.f151162o = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("PatSuffixMaxByte", 16);
        initView();
        this.f151161n = new com.tencent.mm.sdk.platformtools.e4(getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new xh(this), false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        EmojiPanelInputComponent emojiPanelInputComponent = this.f151156f;
        if (emojiPanelInputComponent != null) {
            emojiPanelInputComponent.f61841q = null;
            ChatFooterPanel chatFooterPanel = emojiPanelInputComponent.f61834g;
            if (chatFooterPanel != null) {
                chatFooterPanel.l();
                emojiPanelInputComponent.f61834g.a();
            }
        }
        SparseArray sparseArray = ((lv0.f) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Fa()).f300831d;
        if (sparseArray.indexOfKey(222) >= 0) {
            ((LinkedList) sparseArray.get(222)).remove(this);
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f151161n;
        if (e4Var != null) {
            e4Var.d();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        if (!this.f151156f.d()) {
            finish();
            return false;
        }
        EmojiPanelInputComponent emojiPanelInputComponent = this.f151156f;
        emojiPanelInputComponent.c();
        emojiPanelInputComponent.setVisibility(8);
        return true;
    }

    @Override // s53.v
    public void z3(int i16, lq4 lq4Var, s53.i0 i0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsModifyPatSuffixUI", "ret:%d, content:%s, title:%s", Integer.valueOf(i16), lq4Var.f404323d, lq4Var.f404324e);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f151160m;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        try {
            if (i16 != 0) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(lq4Var.f404323d)) {
                    tw4.e1.i(getContext(), R.string.f46362to, R.string.f46450w8);
                } else {
                    tw4.e1.r(this, lq4Var.f404323d, getString(R.string.f46450w8));
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20379, "" + System.currentTimeMillis(), 2, Integer.valueOf(i16), Integer.valueOf(this.f151163p));
                return;
            }
            tw4.e1.S(this, getString(R.string.f46451w9));
            nd4 nd4Var = (nd4) i0Var.f351967j;
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_PAT_SUFFIX_STRING_SYNC;
            String str = (String) r2VarD.m(y2Var, null);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            if (!str.equals(nd4Var.f405597d)) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_PAT_SUFFIX_VERSION_INT_SYNC, 2);
            }
            rg0.j1.u().d().x(y2Var, nd4Var.f405597d);
            N6(1);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20379, "" + System.currentTimeMillis(), 2, 0, Integer.valueOf(this.f151163p));
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_PAT_SUFFIX_MODIFY_TIP_TIMESTAMP_LONG, Long.valueOf(nt0.kc.c()));
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_PAT_SUFFIX_MODIFY_TIP_COUNT_INT, 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SettingsModifyPatSuffixUI", e16, "", new Object[0]);
        }
    }
}
