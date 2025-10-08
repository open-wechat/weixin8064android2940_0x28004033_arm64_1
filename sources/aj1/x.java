package aj1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f3975d;

    public x(a0 a0Var) {
        this.f3975d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a0 a0Var = this.f3975d;
        a0Var.f3854a.b(false, a0Var.f3860g);
        m2.j("MicroMsg.exdevice.BluetoothLESimpleManager", "Time out for discovering. Stop it", null);
    }
}
