package ru0;

/* loaded from: classes11.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f349579d;

    public i(p pVar, c cVar) {
        this.f349579d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f349579d.onGetLocation(false, 0.0f, 0.0f, 0, 0.0d, 0.0d, 0.0d);
    }
}
