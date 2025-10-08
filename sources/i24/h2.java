package i24;

import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes4.dex */
public final class h2 {

    /* renamed from: a, reason: collision with root package name */
    public final View f266415a;

    /* renamed from: b, reason: collision with root package name */
    public di5.l f266416b;

    /* renamed from: c, reason: collision with root package name */
    public di5.l f266417c;

    /* renamed from: d, reason: collision with root package name */
    public int f266418d;

    /* renamed from: e, reason: collision with root package name */
    public final long f266419e;

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f266420f;

    public h2(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f266415a = view;
        this.f266419e = ViewConfiguration.getDoubleTapTimeout();
        this.f266420f = new g2(this);
    }

    public final void a() {
        di5.l lVar;
        int i16 = this.f266418d;
        View view = this.f266415a;
        if (i16 == 1) {
            di5.l lVar2 = this.f266416b;
            if (lVar2 != null) {
                lVar2.invoke(view);
            }
        } else if (i16 == 2 && (lVar = this.f266417c) != null) {
            lVar.invoke(view);
        }
        this.f266418d = 0;
    }
}
