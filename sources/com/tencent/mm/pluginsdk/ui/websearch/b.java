package com.tencent.mm.pluginsdk.ui.websearch;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.k3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class b implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ WebSearchVoiceInputLayoutImpl f181591d;

    public b(WebSearchVoiceInputLayoutImpl webSearchVoiceInputLayoutImpl) {
        this.f181591d = webSearchVoiceInputLayoutImpl;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/websearch/WebSearchVoiceInputLayoutImpl$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        WebSearchVoiceInputLayoutImpl webSearchVoiceInputLayoutImpl = this.f181591d;
        if (action == 0) {
            webSearchVoiceInputLayoutImpl.f181586t = false;
            boolean z16 = x8.f182599a;
            SystemClock.elapsedRealtime();
            webSearchVoiceInputLayoutImpl.getClass();
            k3 k3Var = webSearchVoiceInputLayoutImpl.f181585s;
            k3Var.f180471s = 6;
            k3Var.f180472t.cancel();
            k3Var.invalidateSelf();
            webSearchVoiceInputLayoutImpl.i(false, false);
        } else if (action == 1) {
            int i16 = WebSearchVoiceInputLayoutImpl.f181583w;
            int i17 = webSearchVoiceInputLayoutImpl.f179565g;
            if (webSearchVoiceInputLayoutImpl.f181586t) {
                webSearchVoiceInputLayoutImpl.i(true, false);
                webSearchVoiceInputLayoutImpl.f181586t = false;
                webSearchVoiceInputLayoutImpl.getClass();
            } else {
                webSearchVoiceInputLayoutImpl.i(false, true);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/pluginsdk/ui/websearch/WebSearchVoiceInputLayoutImpl$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
