package com.tencent.mm.plugin.facedetect.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.events.RequestStartFaceDetectEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import dl.pr;
import dl.qr;
import nt0.w1;
import rg0.j1;
import tw4.a;

@a(3)
/* loaded from: classes.dex */
public class FaceTransparentStubUI extends MMActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.FaceTransparentStubUI", "hy: on activity result in FaceTransparentStubUI", null);
        setResult(i17, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("KEY_REQUEST_CODE", 1000);
        Bundle bundleExtra = getIntent().getBundleExtra("KEY_EXTRAS");
        if (!bundleExtra.containsKey("k_user_name") && j1.b().n()) {
            bundleExtra.putString("k_user_name", w1.c());
        }
        RequestStartFaceDetectEvent requestStartFaceDetectEvent = new RequestStartFaceDetectEvent();
        pr prVar = requestStartFaceDetectEvent.f52046g;
        prVar.f213868a = this;
        prVar.f213870c = intExtra;
        prVar.f213869b = bundleExtra;
        requestStartFaceDetectEvent.e();
        qr qrVar = requestStartFaceDetectEvent.f52047h;
        m2.j("MicroMsg.FaceTransparentStubUI", "hy: start face detect event result: %b", Boolean.valueOf(qrVar.f213945a));
        if (qrVar.f213945a) {
            return;
        }
        if (qrVar.f213946b != null) {
            Intent intent = new Intent();
            intent.putExtras(qrVar.f213946b);
            setResult(1, intent);
        } else {
            setResult(1);
        }
        finish();
    }
}
