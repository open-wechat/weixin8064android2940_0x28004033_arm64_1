package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoicePrintNoiseDetectResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

@p55.d(0)
/* loaded from: classes13.dex */
public class VoiceCreateUI extends BaseVoicePrintUI implements xc4.s {
    public static final /* synthetic */ int F = 0;
    public NoiseDetectMaskView A;

    /* renamed from: x */
    public xc4.t f166135x;

    /* renamed from: z */
    public View f166137z;

    /* renamed from: y */
    public xc4.y f166136y = null;
    public Button B = null;
    public int C = 1;
    public int D = 0;
    public final IListener E = new IListener<VoicePrintNoiseDetectResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.voiceprint.ui.VoiceCreateUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 438744715;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            boolean z16 = ((VoicePrintNoiseDetectResultEvent) iEvent).f52278g.f213803a;
            VoiceCreateUI voiceCreateUI = VoiceCreateUI.this;
            if (z16) {
                int i16 = VoiceCreateUI.F;
                voiceCreateUI.getClass();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11390, 4);
                NoiseDetectMaskView noiseDetectMaskView = voiceCreateUI.A;
                ProgressBar progressBar = noiseDetectMaskView.f166123d;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                noiseDetectMaskView.f166125f.setText(R.string.k_1);
                noiseDetectMaskView.f166126g.setVisibility(0);
            } else {
                View view = voiceCreateUI.f166137z;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "resumeToCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "resumeToCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = voiceCreateUI.f166108g;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "resumeToCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "resumeToCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                NoiseDetectMaskView noiseDetectMaskView2 = voiceCreateUI.A;
                s sVar = new s(voiceCreateUI);
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, -1.0f, 1, 0.0f, 1, 0.0f);
                translateAnimation.setDuration(200L);
                translateAnimation.setFillAfter(true);
                translateAnimation.setRepeatCount(0);
                translateAnimation.setAnimationListener(new e1(sVar));
                noiseDetectMaskView2.startAnimation(translateAnimation);
            }
            return false;
        }
    };

    /* renamed from: com.tencent.mm.plugin.voiceprint.ui.VoiceCreateUI$1 */
    public class AnonymousClass1 extends IListener<VoicePrintNoiseDetectResultEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 438744715;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            boolean z16 = ((VoicePrintNoiseDetectResultEvent) iEvent).f52278g.f213803a;
            VoiceCreateUI voiceCreateUI = VoiceCreateUI.this;
            if (z16) {
                int i16 = VoiceCreateUI.F;
                voiceCreateUI.getClass();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11390, 4);
                NoiseDetectMaskView noiseDetectMaskView = voiceCreateUI.A;
                ProgressBar progressBar = noiseDetectMaskView.f166123d;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                noiseDetectMaskView.f166125f.setText(R.string.k_1);
                noiseDetectMaskView.f166126g.setVisibility(0);
            } else {
                View view = voiceCreateUI.f166137z;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "resumeToCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "resumeToCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = voiceCreateUI.f166108g;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "resumeToCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "resumeToCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                NoiseDetectMaskView noiseDetectMaskView2 = voiceCreateUI.A;
                s sVar = new s(voiceCreateUI);
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, -1.0f, 1, 0.0f, 1, 0.0f);
                translateAnimation.setDuration(200L);
                translateAnimation.setFillAfter(true);
                translateAnimation.setRepeatCount(0);
                translateAnimation.setAnimationListener(new e1(sVar));
                noiseDetectMaskView2.startAnimation(translateAnimation);
            }
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.BaseVoicePrintUI
    public void M6() {
        this.f166135x = new xc4.t(this);
        View viewFindViewById = findViewById(R.id.m3m);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "initCustomView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "initCustomView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f166110i.setTitleText(R.string.k_3);
        this.f166110i.f166169f.setVisibility(8);
        this.f166107f.setEnabled(false);
        this.f166136y = new xc4.y();
        this.f166137z = findViewById(R.id.p5_);
        this.A = (NoiseDetectMaskView) findViewById(R.id.jbx);
        Button button = (Button) findViewById(R.id.m3m);
        this.B = button;
        button.setVisibility(8);
        this.B.setOnClickListener(new q(this));
        this.A.setOnClickRetryCallback(new r(this));
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.voiceprint.ui.VoiceCreateUI$$a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                int i16 = VoiceCreateUI.F;
                VoiceCreateUI voiceCreateUI = this.f166138d;
                voiceCreateUI.R6();
                xc4.y yVar = voiceCreateUI.f166136y;
                yVar.f422463a.stopRecord();
                yVar.f422464b.d();
                voiceCreateUI.finish();
                return true;
            }
        }, R.raw.actionbar_icon_dark_close);
        this.E.alive();
        S6();
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.BaseVoicePrintUI
    public void N6() {
        if (x8.K0(this.f166113o)) {
            return;
        }
        this.f166107f.setEnabled(false);
        O6();
        int i16 = this.C;
        if (i16 == 1) {
            xc4.t tVar = this.f166135x;
            xc4.i iVar = new xc4.i(this.f166113o, 71, tVar.f422454f, 0);
            iVar.f422416h = true;
            n8.e().g(iVar);
            tVar.f422452d = 71;
            return;
        }
        if (i16 == 2) {
            xc4.t tVar2 = this.f166135x;
            xc4.i iVar2 = new xc4.i(this.f166113o, 72, tVar2.f422454f, tVar2.f422455g);
            iVar2.f422416h = true;
            n8.e().g(iVar2);
            tVar2.f422452d = 72;
        }
    }

    public void Q6(boolean z16, int i16) throws ClassNotFoundException {
        if (!z16) {
            if (i16 != 72) {
                return;
            }
            R6();
            int i17 = this.D + 1;
            this.D = i17;
            if (i17 < 2) {
                this.f166107f.setEnabled(true);
                K6();
                this.f166110i.setErr(R.string.k_5);
                this.f166110i.c();
                return;
            }
            this.D = 0;
            Intent intent = new Intent(this, (Class<?>) VoicePrintCreateFinishUI.class);
            intent.putExtra("kscene_type", 75);
            startActivityForResult(intent, 1);
            overridePendingTransition(R.anim.ea, R.anim.e6);
            finish();
            return;
        }
        if (i16 == 71) {
            this.f166107f.setEnabled(false);
            this.C = 2;
            L6();
            g1.b(this.f166110i, this, new t(this));
            return;
        }
        if (i16 != 72) {
            return;
        }
        this.D = 0;
        Intent intent2 = new Intent();
        intent2.putExtra("KIsCreateSuccess", true);
        setResult(-1, intent2);
        Intent intent3 = new Intent();
        intent3.setClass(this, VoicePrintCreateFinishUI.class);
        intent3.putExtra("kscene_type", 72);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent3);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "finishCreateSecondStep", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "finishCreateSecondStep", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    public final void R6() {
        Intent intent = new Intent();
        intent.putExtra("KIsCreateSuccess", false);
        setResult(-1, intent);
    }

    public final void S6() {
        xc4.y yVar = this.f166136y;
        yVar.f422463a.stopRecord();
        yVar.f422464b.d();
        yVar.f422465c = 0;
        yVar.f422466d = 0;
        NoiseDetectMaskView noiseDetectMaskView = this.A;
        ProgressBar progressBar = noiseDetectMaskView.f166123d;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        noiseDetectMaskView.f166125f.setText(R.string.k9x);
        noiseDetectMaskView.f166126g.setVisibility(8);
        View view = this.f166137z;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "startNoiseDetect", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "startNoiseDetect", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f166108g;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "startNoiseDetect", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI", "startNoiseDetect", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.A.setVisibility(0);
        xc4.y yVar2 = this.f166136y;
        yVar2.f422463a.stopRecord();
        yVar2.f422464b.d();
        yVar2.f422465c = 0;
        yVar2.f422466d = 0;
        String strA = xc4.u.a("voice_pt_voice_print_noise_detect.rec", true);
        dw0.m0 m0Var = yVar2.f422463a;
        if (!m0Var.startRecord(strA)) {
            m0Var.stopRecord();
            m0Var.stopRecord();
            yVar2.f422464b.d();
            yVar2.f422465c = 0;
            yVar2.f422466d = 0;
        }
        yVar2.f422464b.c(100L, 100L);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        R6();
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.BaseVoicePrintUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        xc4.t tVar = this.f166135x;
        tVar.getClass();
        n8.e().s(611, tVar);
        n8.e().s(612, tVar);
        tVar.f422456h = null;
        this.E.dead();
    }
}
