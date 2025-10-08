package p64;

import android.view.View;

/* loaded from: classes3.dex */
public final class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f325323d;

    public d1(View view) {
        this.f325323d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f325323d.setClickable(true);
    }
}
