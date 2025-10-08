package com.tencent.mm.plugin.appbrand.widget.input;

import android.text.SpanWatcher;
import android.text.Spannable;

/* loaded from: classes12.dex */
public class g4 implements SpanWatcher {

    /* renamed from: d */
    public final /* synthetic */ i4 f86209d;

    public g4(i4 i4Var) {
        this.f86209d = i4Var;
    }

    @Override // android.text.SpanWatcher
    public void onSpanAdded(Spannable spannable, Object obj, int i16, int i17) {
        if (l5.f86278d.isInstance(obj)) {
            obj.getClass();
        }
    }

    @Override // android.text.SpanWatcher
    public void onSpanChanged(Spannable spannable, Object obj, int i16, int i17, int i18, int i19) {
        if (l5.f86278d.isInstance(obj)) {
            obj.getClass();
        }
    }

    @Override // android.text.SpanWatcher
    public void onSpanRemoved(Spannable spannable, Object obj, int i16, int i17) {
        if (l5.f86278d.isInstance(obj)) {
            obj.getClass();
            i4 i4Var = this.f86209d;
            com.tencent.mm.sdk.platformtools.q3 q3Var = i4Var.f86233d;
            Runnable runnable = i4Var.f86236g;
            q3Var.removeCallbacks(runnable);
            i4Var.f86233d.postDelayed(runnable, 100L);
        }
    }
}
