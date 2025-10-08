package ru0;

/* loaded from: classes11.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f349580d;

    public j(p pVar, c cVar) {
        this.f349580d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f349580d.onGetLocation(false, 0.0f, 0.0f, 0, 0.0d, 0.0d, 0.0d);
    }
}
