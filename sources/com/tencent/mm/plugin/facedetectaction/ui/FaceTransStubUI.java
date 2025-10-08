package com.tencent.mm.plugin.facedetectaction.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.events.RequestFaceVerifyForPayEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.kr;
import dl.lr;
import tw4.a;

@a(3)
/* loaded from: classes.dex */
public class FaceTransStubUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public final Context f94673e = this;

    /* renamed from: f, reason: collision with root package name */
    public boolean f94674f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f94675g = false;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.FaceTransStubUI", "[onActivityResult] %s, resultCode: %s , isRestoreCreate: %s , data: %s", Integer.valueOf(hashCode()), Integer.valueOf(i17), Boolean.valueOf(this.f94674f), intent);
        setResult(i17, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            boolean z16 = bundle.getBoolean("hasRestoredState", false);
            this.f94674f = z16;
            m2.j("MicroMsg.FaceTransStubUI", "[onCreate] get restore key: %s", Boolean.valueOf(z16));
        }
        this.f94675g = mq2.a.e();
        m2.j("MicroMsg.FaceTransStubUI", "[onCreate] %s, isRestoreCreate: %s, isOpenFaceRestoreSwitch: %s", Integer.valueOf(hashCode()), Boolean.valueOf(this.f94674f), Boolean.valueOf(this.f94675g));
        if (this.f94674f && this.f94675g) {
            m2.e("MicroMsg.FaceTransStubUI", "[onCreate] isRestoreCreate, return", null);
            return;
        }
        RequestFaceVerifyForPayEvent requestFaceVerifyForPayEvent = new RequestFaceVerifyForPayEvent();
        int intExtra = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        kr krVar = requestFaceVerifyForPayEvent.f52041g;
        krVar.f213434a = intExtra;
        krVar.f213435b = getIntent().getStringExtra("package");
        krVar.f213436c = getIntent().getStringExtra("packageSign");
        krVar.f213437d = getIntent().getStringExtra("otherVerifyTitle");
        krVar.f213438e = getIntent().getStringExtra("otherVerifyTitleFront");
        krVar.f213439f = getIntent().getStringExtra("needFrontPage");
        krVar.f213440g = getIntent().getStringExtra("faceVerifyTitle");
        krVar.f213441h = 63;
        Context context = this.f94673e;
        if (context instanceof Activity) {
            krVar.f213443j = (Activity) context;
        }
        requestFaceVerifyForPayEvent.e();
        lr lrVar = requestFaceVerifyForPayEvent.f52042h;
        m2.j("MicroMsg.FaceTransStubUI", "[onCreate] start face detect event result: %b", Boolean.valueOf(lrVar.f213535a));
        if (lrVar.f213535a) {
            return;
        }
        if (lrVar.f213536b != null) {
            Intent intent = new Intent();
            intent.putExtras(lrVar.f213536b);
            setResult(1, intent);
        } else {
            setResult(1);
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.FaceTransStubUI", "[onDestroy] %s", Integer.valueOf(hashCode()));
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        m2.j("MicroMsg.FaceTransStubUI", "[onRestoreInstanceState] %s", Integer.valueOf(hashCode()));
        this.f94674f = true;
        super.onRestoreInstanceState(bundle);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        m2.j("MicroMsg.FaceTransStubUI", "[onSaveInstanceState] %s", Integer.valueOf(hashCode()));
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            m2.j("MicroMsg.FaceTransStubUI", "[onSaveInstanceState] set restore key", null);
            bundle.putBoolean("hasRestoredState", true);
        }
    }
}
