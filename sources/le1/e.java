package le1;

import android.view.View;

/* loaded from: classes8.dex */
public class e implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ i f297952d;

    public e(i iVar) {
        this.f297952d = iVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        i iVar = this.f297952d;
        if (view == iVar.f297959b) {
            iVar.f297959b = null;
        }
    }
}
