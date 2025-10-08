package gn2;

import android.util.Size;
import android.view.View;

/* loaded from: classes2.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f254696d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f254697e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Size f254698f;

    public n(o oVar, View view, Size size) {
        this.f254696d = oVar;
        this.f254697e = view;
        this.f254698f = size;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f254697e;
        this.f254696d.d(view.getMeasuredWidth(), view.getMeasuredHeight(), this.f254698f);
    }
}
