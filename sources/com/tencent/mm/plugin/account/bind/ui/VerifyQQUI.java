package com.tencent.mm.plugin.account.bind.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetSafeDeviceNameEvent;
import com.tencent.mm.autogen.events.GetSafeDeviceTypeEvent;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.applet.SecurityImage;
import com.tencent.mm.ui.widget.dialog.r3;
import qz0.l5;
import qz0.s5;
import rg0.j1;

/* loaded from: classes13.dex */
public class VerifyQQUI extends MMWizardActivity implements u0 {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f68865r = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f68872o;

    /* renamed from: p, reason: collision with root package name */
    public String f68873p;

    /* renamed from: f, reason: collision with root package name */
    public r3 f68866f = null;

    /* renamed from: g, reason: collision with root package name */
    public long f68867g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f68868h = "";

    /* renamed from: i, reason: collision with root package name */
    public byte[] f68869i = null;

    /* renamed from: m, reason: collision with root package name */
    public String f68870m = "";

    /* renamed from: n, reason: collision with root package name */
    public SecurityImage f68871n = null;

    /* renamed from: q, reason: collision with root package name */
    public final s5 f68874q = new s5(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44310ki;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        GetSafeDeviceNameEvent getSafeDeviceNameEvent = new GetSafeDeviceNameEvent();
        getSafeDeviceNameEvent.f51754g.f213278a = this;
        getSafeDeviceNameEvent.e();
        this.f68872o = getSafeDeviceNameEvent.f51755h.f213417a;
        GetSafeDeviceTypeEvent getSafeDeviceTypeEvent = new GetSafeDeviceTypeEvent();
        getSafeDeviceTypeEvent.e();
        this.f68873p = getSafeDeviceTypeEvent.f51756g.f213509a;
        setMMTitle(R.string.aik);
        setBackBtn(new l5(this));
        addTextOptionMenu(0, getString(R.string.f46412v5), this.f68874q);
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.d().a(144, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.d().s(144, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initView();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r21, int r22, java.lang.String r23, com.tencent.mm.modelbase.n1 r24) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.bind.ui.VerifyQQUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean onSwipeBackFinish() {
        hideVKB();
        finish();
        return true;
    }
}
