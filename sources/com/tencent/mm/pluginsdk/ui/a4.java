package com.tencent.mm.pluginsdk.ui;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class a4 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ VoiceInputLayoutImpl f179600d;

    public a4(VoiceInputLayoutImpl voiceInputLayoutImpl) {
        this.f179600d = voiceInputLayoutImpl;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/VoiceInputLayoutImpl$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        VoiceInputLayoutImpl voiceInputLayoutImpl = this.f179600d;
        if (action == 0) {
            voiceInputLayoutImpl.f179575t = false;
            boolean z16 = x8.f182599a;
            voiceInputLayoutImpl.f179576u = SystemClock.elapsedRealtime();
            k3 k3Var = voiceInputLayoutImpl.f179574s;
            k3Var.f180471s = 6;
            k3Var.f180472t.cancel();
            k3Var.invalidateSelf();
            voiceInputLayoutImpl.i(false, false);
        } else if (action == 1) {
            int i16 = voiceInputLayoutImpl.f179565g;
            if (voiceInputLayoutImpl.f179575t) {
                voiceInputLayoutImpl.i(true, false);
                voiceInputLayoutImpl.f179575t = false;
                voiceInputLayoutImpl.f179576u = 0L;
            } else {
                voiceInputLayoutImpl.i(false, true);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/pluginsdk/ui/VoiceInputLayoutImpl$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
