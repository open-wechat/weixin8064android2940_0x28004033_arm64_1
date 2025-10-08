package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes.dex */
public class SettingsModifyNameUI extends MMSecDataActivity implements a45.e {

    /* renamed from: e, reason: collision with root package name */
    public MMEditText f151151e;

    /* renamed from: f, reason: collision with root package name */
    public s53.i0 f151152f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f151153g = false;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f151154h = null;

    /* renamed from: i, reason: collision with root package name */
    public final s53.f0 f151155i = new th(this);

    @Override // a45.e
    public void K5(String str) {
        tw4.e1.i(this, R.string.it9, R.string.itb);
    }

    @Override // a45.e
    public void f1(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.SettingsModifyNameUI", "Set New NickName : " + str, null);
        this.f151153g = true;
        this.f151154h = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.bcr), false, false, null);
        this.f151152f = nt0.w1.O(2, str);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cls;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.it8);
        MMEditText mMEditText = (MMEditText) findViewById(R.id.f43118mq1);
        this.f151151e = mMEditText;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = (String) rg0.j1.u().d().l(4, null);
        float textSize = this.f151151e.getTextSize();
        ((w90.e) xVar).getClass();
        mMEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str, textSize));
        MMEditText mMEditText2 = this.f151151e;
        mMEditText2.setSelection(mMEditText2.getText().length());
        this.f151151e.addTextChangedListener(new uh(this));
        a45.f fVarB = a45.f.b(this.f151151e);
        fVarB.f1004f = 1;
        fVarB.f1003e = 32;
        fVarB.f999a = false;
        fVarB.d(null);
        addTextOptionMenu(0, getString(R.string.f46519y6), new vh(this), null, com.tencent.mm.ui.xa.GREEN);
        enableOptionMenu(false);
        setBackBtn(new wh(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).b(64, this.f151155i);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).o(64, this.f151155i);
        super.onDestroy();
    }

    @Override // a45.e
    public void z0(String str) {
        tw4.e1.i(this, R.string.it_, R.string.itb);
    }
}
