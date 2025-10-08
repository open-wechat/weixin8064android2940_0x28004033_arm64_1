package p64;

import android.view.View;

/* loaded from: classes9.dex */
public final class s0 implements s44.j0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f325428d;

    public s0(View view) {
        this.f325428d = view;
    }

    @Override // s44.j0
    public void a() {
        this.f325428d.invalidate();
    }

    @Override // s44.j0
    public View getView() {
        return this.f325428d;
    }
}
