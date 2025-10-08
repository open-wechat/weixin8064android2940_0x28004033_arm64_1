package cd3;

import android.view.View;

/* loaded from: classes11.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f23062d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f23063e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f23064f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f23065g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f23066h;

    public g(u uVar, boolean[] zArr, int i16, int i17, View view) {
        this.f23066h = uVar;
        this.f23062d = zArr;
        this.f23063e = i16;
        this.f23064f = i17;
        this.f23065g = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f23062d[0] = this.f23066h.h(this.f23063e, this.f23064f, this.f23065g);
        synchronized (this.f23062d) {
            boolean[] zArr = this.f23062d;
            zArr[1] = true;
            zArr.notifyAll();
        }
    }
}
