package aj1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class t {

    /* renamed from: a */
    public final long f3952a;

    /* renamed from: b */
    public final BluetoothDevice f3953b;

    /* renamed from: c */
    public final Context f3954c;

    /* renamed from: d */
    public BluetoothGatt f3955d;

    /* renamed from: e */
    public final j f3956e;

    /* renamed from: f */
    public BluetoothGattCharacteristic f3957f;

    /* renamed from: g */
    public BluetoothGattCharacteristic f3958g;

    /* renamed from: h */
    public final a f3959h;

    /* renamed from: i */
    public final q3 f3960i;

    /* renamed from: j */
    public final Runnable f3961j;

    /* renamed from: k */
    public final Runnable f3962k;

    /* renamed from: l */
    public final Runnable f3963l;

    /* renamed from: p */
    public int f3967p;

    /* renamed from: n */
    public final LinkedList f3965n = new LinkedList();

    /* renamed from: o */
    public volatile boolean f3966o = false;

    /* renamed from: q */
    public final BluetoothGattCallback f3968q = new o(this);

    /* renamed from: m */
    public final t f3964m = this;

    public t(long j16, Context context, j jVar) {
        this.f3956e = jVar;
        this.f3954c = context;
        BluetoothAdapter adapter = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter();
        this.f3952a = j16;
        this.f3967p = 3;
        this.f3953b = adapter.getRemoteDevice(ew1.i.f(j16));
        this.f3957f = null;
        this.f3958g = null;
        this.f3959h = new a(20);
        this.f3960i = new s(ee5.b.a("BluetoothLESession_handlerThread"), this);
        this.f3961j = new p(this);
        this.f3962k = new q(this);
        this.f3963l = new r(this);
    }

    public void a() {
        m2.j("MicroMsg.exdevice.BluetoothLESession", "------close------", null);
        q3 q3Var = this.f3960i;
        if (!q3Var.sendMessage(q3Var.obtainMessage(2))) {
            m2.e("MicroMsg.exdevice.BluetoothLESession", "SendMessage Failed!!! MessageWhat = %d", 2);
        }
        q3Var.quitSafely();
    }

    public boolean b() {
        m2.j("MicroMsg.exdevice.BluetoothLESession", "------connect------", null);
        q3 q3Var = this.f3960i;
        return q3Var.sendMessage(q3Var.obtainMessage(0));
    }

    public final void c() {
        if (this.f3965n.isEmpty()) {
            this.f3966o = false;
            return;
        }
        byte[] bArr = (byte[]) this.f3965n.pop();
        a aVar = this.f3959h;
        if (bArr == null) {
            aVar.f3850a = null;
            aVar.f3852c = 0;
            aVar.f3851b = 0;
        } else {
            aVar.getClass();
            byte[] bArr2 = new byte[bArr.length];
            aVar.f3850a = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            aVar.f3852c = bArr.length;
            aVar.f3851b = 0;
        }
        byte[] bArrA = this.f3959h.a();
        ew1.i.a(bArrA);
        this.f3958g.setValue(bArrA);
        this.f3960i.postDelayed(this.f3961j, 5000L);
        if (!this.f3955d.writeCharacteristic(this.f3958g)) {
            m2.e("MicroMsg.exdevice.BluetoothLESession", "mBluetoothGatt.writeCharacteristic Failed!!!", null);
        }
        this.f3966o = true;
    }
}
