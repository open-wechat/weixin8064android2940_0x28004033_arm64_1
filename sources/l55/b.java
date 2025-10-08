package l55;

import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public int f296069d;

    /* renamed from: e, reason: collision with root package name */
    public int f296070e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f296071f;

    public b(e eVar) {
        this.f296071f = eVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i16 = this.f296069d;
        e eVar = this.f296071f;
        if (i16 == eVar.f296078d.getMeasuredWidth() && this.f296070e == eVar.f296078d.getMeasuredHeight()) {
            return;
        }
        eVar.b();
        this.f296069d = eVar.f296078d.getMeasuredWidth();
        this.f296070e = eVar.f296078d.getMeasuredHeight();
    }
}
