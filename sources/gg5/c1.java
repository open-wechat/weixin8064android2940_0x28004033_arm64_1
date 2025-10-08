package gg5;

import android.content.Context;

/* loaded from: classes6.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f246903d;

    public c1(Context context) {
        this.f246903d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        w3.f("XWebCleaner", "tryClean start");
        d1.i(this.f246903d, false);
        d1.j(this.f246903d, false);
        d1.a(false);
        d1.b(this.f246903d);
        d1.f246905a = false;
        w3.f("XWebCleaner", "tryClean finished");
    }
}
