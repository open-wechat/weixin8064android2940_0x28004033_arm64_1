package y61;

import android.os.IInterface;

/* loaded from: classes15.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ IInterface f430162d;

    /* renamed from: e */
    public final /* synthetic */ b f430163e;

    public a(b bVar, IInterface iInterface) {
        this.f430163e = bVar;
        this.f430162d = iInterface;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f430163e;
        bVar.f430169i.C(bVar.f430165e, bVar.f430166f, this.f430162d, bVar.f430168h);
        bVar.f430164d.unbindService(bVar);
    }
}
