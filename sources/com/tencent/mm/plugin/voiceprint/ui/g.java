package com.tencent.mm.plugin.voiceprint.ui;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class g implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public long f166191d = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f166192e = false;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseVoicePrintUI f166193f;

    public g(BaseVoicePrintUI baseVoicePrintUI) {
        this.f166193f = baseVoicePrintUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        long jElapsedRealtime;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        if (action == 0) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            AppCompatActivity context = this.f166193f.getContext();
            String string = this.f166193f.getString(R.string.j0y);
            ((g70.f) jVar).getClass();
            boolean zA = pp4.u.a(context, "android.permission.RECORD_AUDIO", 80, "", string);
            this.f166192e = zA;
            if (!zA) {
                ie0.a.i(true, this, "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return true;
            }
            BaseVoicePrintUI baseVoicePrintUI = this.f166193f;
            baseVoicePrintUI.f166112n = false;
            if (!x8.K0(baseVoicePrintUI.f166114p)) {
                this.f166191d = System.currentTimeMillis();
                this.f166193f.f166106e.setPressed(true);
                this.f166193f.L6();
                this.f166193f.f166120v.sendEmptyMessageDelayed(1, 300L);
                m2.j("MicroMsg.BaseVoicePrintUI", "mic press down", null);
            }
        } else if (action == 1 || action == 3) {
            if (!this.f166192e) {
                ie0.a.i(true, this, "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return true;
            }
            this.f166193f.f166106e.setPressed(false);
            this.f166193f.f166120v.removeMessages(1);
            if (System.currentTimeMillis() - this.f166191d < 300) {
                this.f166193f.f166112n = false;
            } else {
                this.f166193f.f166112n = true;
            }
            m2.j("MicroMsg.BaseVoicePrintUI", "mic press up %d, hasTouchDown:%b", Integer.valueOf(motionEvent.getAction()), Boolean.valueOf(this.f166193f.f166112n));
            VoicePrintVolumeMeter voicePrintVolumeMeter = this.f166193f.f166109h;
            voicePrintVolumeMeter.f166165q = false;
            voicePrintVolumeMeter.f166164p = -1.0f;
            voicePrintVolumeMeter.f166166r = false;
            voicePrintVolumeMeter.f166163o = 0.0f;
            voicePrintVolumeMeter.postInvalidate();
            voicePrintVolumeMeter.f166166r = false;
            voicePrintVolumeMeter.f166160i.d();
            voicePrintVolumeMeter.postInvalidate();
            this.f166193f.f166118t.d();
            xc4.d0 d0Var = this.f166193f.f166111m;
            d0Var.f422396f.B(false);
            d0Var.f422395e = false;
            synchronized (d0Var) {
                dw0.m0 m0Var = d0Var.f422391a;
                if (m0Var != null) {
                    m0Var.stopRecord();
                }
            }
            if (d0Var.f422394d != 2) {
                d0Var.f422392b = null;
                d0Var.f422395e = false;
            } else {
                long j16 = d0Var.f422393c;
                if (j16 <= 0) {
                    jElapsedRealtime = 0;
                } else {
                    boolean z16 = x8.f182599a;
                    jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
                }
                if (((int) jElapsedRealtime) < 1000) {
                    d0Var.f422392b = "";
                    d0Var.f422395e = false;
                } else {
                    d0Var.f422395e = true;
                }
                d0Var.f422392b = "";
            }
            d0Var.f422394d = -1;
            BaseVoicePrintUI baseVoicePrintUI2 = this.f166193f;
            if (baseVoicePrintUI2.f166112n) {
                if (!baseVoicePrintUI2.f166111m.f422395e) {
                    baseVoicePrintUI2.f166119u.d();
                    baseVoicePrintUI2.f166110i.setErr(R.string.k9t);
                    baseVoicePrintUI2.f166110i.c();
                    baseVoicePrintUI2.f166113o = null;
                }
                View view2 = baseVoicePrintUI2.f166108g;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI", "releaseMic", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI", "releaseMic", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                baseVoicePrintUI2.f166110i.d();
                baseVoicePrintUI2.f166110i.setTipText(baseVoicePrintUI2.f166114p);
                if (!x8.K0(this.f166193f.f166113o)) {
                    this.f166193f.N6();
                }
                this.f166191d = 0L;
                this.f166193f.f166112n = false;
            } else {
                baseVoicePrintUI2.f166110i.setErr(R.string.k9t);
                this.f166193f.f166110i.c();
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
