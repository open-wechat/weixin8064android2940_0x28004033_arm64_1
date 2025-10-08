package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.y9;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

/* loaded from: classes13.dex */
public class VoiceLoginUI extends BaseVoicePrintUI implements xc4.v {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f166140z = 0;

    /* renamed from: x, reason: collision with root package name */
    public String f166141x = null;

    /* renamed from: y, reason: collision with root package name */
    public xc4.w f166142y = null;

    @Override // com.tencent.mm.plugin.voiceprint.ui.BaseVoicePrintUI
    public void M6() {
        View viewFindViewById = findViewById(R.id.m3m);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceLoginUI", "initCustomView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/voiceprint/ui/VoiceLoginUI", "initCustomView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        O6();
        this.f166110i.setTitleText(R.string.k9m);
        this.f166110i.f166169f.setVisibility(8);
        this.f166107f.setEnabled(false);
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.BaseVoicePrintUI
    public void N6() {
        if (x8.K0(this.f166113o) || x8.K0(this.f166114p)) {
            return;
        }
        xc4.w wVar = this.f166142y;
        xc4.o oVar = new xc4.o(this.f166113o, wVar.f422459f, 0, wVar.f422457d);
        oVar.f422435h = true;
        n8.e().g(oVar);
        this.f166107f.setEnabled(false);
        O6();
    }

    public void Q6(boolean z16) {
        K6();
        this.f166107f.setEnabled(true);
        if (!z16) {
            m2.j("MicroMsg.VoiceLoginUI", "login failed", null);
            this.f166110i.setErr(R.string.k9l);
            this.f166110i.c();
        } else {
            m2.j("MicroMsg.VoiceLoginUI", "login success[%s]", x8.G1(this.f166142y.f422460g));
            Intent intent = new Intent();
            intent.putExtra("VoiceLoginAuthPwd", this.f166142y.f422460g);
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.BaseVoicePrintUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11557, 1);
        String stringExtra = getIntent().getStringExtra("Kusername");
        if (stringExtra == null) {
            stringExtra = null;
        }
        this.f166141x = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("Kvertify_key");
        if (stringExtra2 == null) {
            stringExtra2 = null;
        }
        boolean z16 = x8.f182599a;
        if (x8.K0(this.f166141x) && x8.K0(stringExtra2)) {
            m2.e("MicroMsg.VoiceLoginUI", "onCreate error, username and ticket are both null", null);
            return;
        }
        xc4.w wVar = new xc4.w();
        this.f166142y = wVar;
        wVar.f422461h = this.f166141x;
        wVar.f422457d = stringExtra2;
        wVar.f422458e = this;
        if (x8.K0(stringExtra2)) {
            n8.e().g(new xc4.h(1, wVar.f422461h));
        } else {
            n8.e().g(new xc4.l(73, wVar.f422457d));
        }
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        String string = getString(R.string.j0y);
        ((g70.f) jVar).getClass();
        m2.j("MicroMsg.VoiceLoginUI", "summerper checkPermission checkmicrophone[%b], stack[%s], activity[%s]", Boolean.valueOf(pp4.u.a(this, "android.permission.RECORD_AUDIO", 80, "", string)), new c4(), this);
        setBackBtn(new u(this));
        if (eo.h.c(23)) {
            getWindow().setStatusBarColor(getResources().getColor(R.color.f36296zy));
            updataStatusBarIcon(oj.C());
        }
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.BaseVoicePrintUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        xc4.w wVar = this.f166142y;
        if (wVar != null) {
            wVar.getClass();
            n8.e().s(y9.CTRL_INDEX, wVar);
            n8.e().s(616, wVar);
            n8.e().s(617, wVar);
            wVar.f422458e = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        setResult(0);
        finish();
        return true;
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.BaseVoicePrintUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.VoiceLoginUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.VoiceLoginUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 80) {
            return;
        }
        if (iArr[0] == 0) {
            P6();
        } else {
            tw4.e1.B(this, getString(R.string.hhn), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new v(this), new w(this));
        }
    }
}
