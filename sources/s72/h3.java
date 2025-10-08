package s72;

import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f352992d;

    public h3(ViewGroup viewGroup) {
        this.f352992d = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f352992d.setVisibility(8);
    }
}
