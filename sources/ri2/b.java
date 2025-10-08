package ri2;

import android.view.Display;

/* loaded from: classes11.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public Display.Mode f346312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f346313e;

    public b(f fVar, Display.Mode mode) {
        this.f346313e = fVar;
        this.f346312d = mode;
    }

    @Override // java.lang.Runnable
    public void run() {
        Display.Mode mode = this.f346312d;
        if (mode != null) {
            kotlin.jvm.internal.o.d(mode);
            this.f346313e.D3(mode);
        }
    }
}
