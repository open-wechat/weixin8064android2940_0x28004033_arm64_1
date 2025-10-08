package aj1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f3948d;

    public p(t tVar) {
        this.f3948d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.e("MicroMsg.exdevice.BluetoothLESession", "Write data timeout", null);
        t tVar = this.f3948d;
        j jVar = tVar.f3956e;
        if (jVar != null) {
            jVar.f3908a.b(tVar.f3952a, false);
        }
        tVar.c();
    }
}
