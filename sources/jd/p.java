package jd;

import android.view.View;

/* loaded from: classes8.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View.OnAttachStateChangeListener f279298d;

    /* renamed from: e */
    public final /* synthetic */ q f279299e;

    public p(q qVar, View.OnAttachStateChangeListener onAttachStateChangeListener) {
        this.f279299e = qVar;
        this.f279298d = onAttachStateChangeListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f279299e.f279300d.f279265f.removeOnAttachStateChangeListener(this.f279298d);
    }
}
