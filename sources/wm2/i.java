package wm2;

import android.content.res.Resources;

/* loaded from: classes2.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f393603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f393604e;

    public i(n nVar, String str) {
        this.f393603d = nVar;
        this.f393604e = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        this.f393603d.a(this.f393604e, false);
    }
}
