package j05;

import android.view.View;

/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f275519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f275520e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f275521f;

    public j(View view, int i16, int i17) {
        this.f275519d = view;
        this.f275520e = i16;
        this.f275521f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f275519d;
        int paddingBottom = view.getPaddingBottom();
        if (paddingBottom == 0) {
            paddingBottom = this.f275520e;
        }
        int i16 = paddingBottom + this.f275521f;
        if (i16 < 0) {
            i16 = 0;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i16);
    }
}
