package androidx.appcompat.widget;

import android.view.ViewParent;

/* loaded from: classes12.dex */
public class d1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f1 f5407d;

    public d1(f1 f1Var) {
        this.f5407d = f1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewParent parent = this.f5407d.f5438g.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }
}
