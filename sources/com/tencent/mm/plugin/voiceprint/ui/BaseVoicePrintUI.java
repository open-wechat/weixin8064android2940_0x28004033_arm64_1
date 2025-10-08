package com.tencent.mm.plugin.voiceprint.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public abstract class BaseVoicePrintUI extends MMActivity {

    /* renamed from: w */
    public static final /* synthetic */ int f166105w = 0;

    /* renamed from: e */
    public Button f166106e;

    /* renamed from: f */
    public View f166107f;

    /* renamed from: g */
    public View f166108g;

    /* renamed from: h */
    public VoicePrintVolumeMeter f166109h;

    /* renamed from: i */
    public VoiceTipInfoView f166110i;

    /* renamed from: q */
    public View f166115q;

    /* renamed from: r */
    public View f166116r;

    /* renamed from: m */
    public xc4.d0 f166111m = null;

    /* renamed from: n */
    public boolean f166112n = false;

    /* renamed from: o */
    public String f166113o = null;

    /* renamed from: p */
    public String f166114p = null;

    /* renamed from: s */
    public final xc4.a0 f166117s = new a(this);

    /* renamed from: t */
    public final e4 f166118t = new e4(new b(this), true);

    /* renamed from: u */
    public final e4 f166119u = new e4(new c(this), true);

    /* renamed from: v */
    public final q3 f166120v = new q3(Looper.getMainLooper(), new e(this));

    public void K6() {
        m2.j("MicroMsg.BaseVoicePrintUI", "hideLoadingProgress: ", null);
        View view = this.f166116r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI", "hideLoadingProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI", "hideLoadingProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f166106e.setVisibility(0);
    }

    public void L6() {
        View view = this.f166115q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI", "hideRecorderBtnTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI", "hideRecorderBtnTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public abstract void M6();

    public abstract void N6();

    public void O6() {
        m2.j("MicroMsg.BaseVoicePrintUI", "showLoadingProgress: ", null);
        View view = this.f166116r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI", "showLoadingProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI", "showLoadingProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f166106e.setVisibility(8);
    }

    public void P6() {
        View view = this.f166115q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI", "startRecoderBtnPressCheck", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI", "startRecoderBtnPressCheck", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (getIntent().hasExtra("trans_out_anim")) {
            overridePendingTransition(R.anim.p, getIntent().getIntExtra("trans_out_anim", 0));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.db5;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        this.f166110i = (VoiceTipInfoView) findViewById(R.id.o_i);
        this.f166106e = (Button) findViewById(R.id.ln8);
        this.f166107f = findViewById(R.id.ln9);
        this.f166115q = findViewById(R.id.l3l);
        this.f166116r = findViewById(R.id.ln_);
        this.f166108g = findViewById(R.id.p89);
        this.f166109h = (VoicePrintVolumeMeter) findViewById(R.id.p8_);
        this.f166110i.a();
        this.f166109h.setArchView(this.f166106e);
        xc4.d0 d0Var = new xc4.d0();
        this.f166111m = d0Var;
        d0Var.f422397g = this.f166117s;
        this.f166106e.setOnTouchListener(new g(this));
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.voiceprint.ui.BaseVoicePrintUI$$a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                int i16 = BaseVoicePrintUI.f166105w;
                this.f166121d.finish();
                return true;
            }
        }, R.raw.actionbar_icon_dark_close);
        M6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f166109h.f166160i.d();
        xc4.d0 d0Var = this.f166111m;
        if (d0Var != null) {
            d0Var.f422397g = null;
        }
        r6 r6Var = new r6(xc4.u.a("voice_pt_voice_print_record.rec", false));
        if (r6Var.m()) {
            r6Var.l();
        }
        r6 r6Var2 = new r6(xc4.u.a("voice_pt_voice_print_noise_detect.rec", false));
        if (r6Var2.m()) {
            r6Var2.l();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.BaseVoicePrintUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
        } else if (i16 == 80 && iArr[0] != 0) {
            ((a) this.f166117s).a();
        }
    }
}
