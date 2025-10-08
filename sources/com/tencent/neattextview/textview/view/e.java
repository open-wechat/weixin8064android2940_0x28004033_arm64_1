package com.tencent.neattextview.textview.view;

import android.text.SpanWatcher;
import android.text.Spannable;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class e implements SpanWatcher {

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f201823d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NeatTextView f201824e;

    public e(NeatTextView neatTextView, b bVar) {
        this.f201824e = neatTextView;
    }

    public final void a(Spannable spannable) {
        rb5.c cVar;
        NeatTextView neatTextView = this.f201824e;
        if (neatTextView.f201801e) {
            neatTextView.postInvalidate();
            return;
        }
        WeakReference weakReference = this.f201823d;
        if (weakReference == null || (cVar = (rb5.c) weakReference.get()) == null || cVar.f344086a != spannable) {
            return;
        }
        cVar.t(spannable, cVar.f344089d, cVar.F);
        neatTextView.postInvalidate();
    }

    @Override // android.text.SpanWatcher
    public void onSpanAdded(Spannable spannable, Object obj, int i16, int i17) {
        a(spannable);
    }

    @Override // android.text.SpanWatcher
    public void onSpanChanged(Spannable spannable, Object obj, int i16, int i17, int i18, int i19) {
        a(spannable);
    }

    @Override // android.text.SpanWatcher
    public void onSpanRemoved(Spannable spannable, Object obj, int i16, int i17) {
        a(spannable);
    }
}
