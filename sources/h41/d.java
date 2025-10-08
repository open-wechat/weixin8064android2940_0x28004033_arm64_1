package h41;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public class d implements l {

    /* renamed from: a */
    public volatile Queue f258890a;

    /* renamed from: b */
    public volatile k41.c f258891b;

    /* renamed from: c */
    public volatile List f258892c;

    /* renamed from: d */
    public final Handler f258893d = new Handler(Looper.getMainLooper());

    @Override // h41.l
    public void a(BluetoothGatt bluetoothGatt, int i16, int i17) {
        k41.c cVar = this.f258891b;
        if (cVar != null) {
            cVar.a(bluetoothGatt, i16, i17);
        }
        List list = this.f258892c;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                k41.c cVar2 = (k41.c) it.next();
                if (!cVar2.f286123l) {
                    cVar2.a(bluetoothGatt, i16, i17);
                }
            }
        }
    }

    @Override // h41.l
    public void b(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i16) {
        List list = this.f258892c;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                boolean z16 = ((k41.c) it.next()).f286123l;
            }
        }
    }

    @Override // h41.l
    public void c(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i16) {
        k41.c cVar = this.f258891b;
        if (cVar != null) {
            cVar.c(bluetoothGatt, bluetoothGattDescriptor, i16);
        }
        List list = this.f258892c;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                k41.c cVar2 = (k41.c) it.next();
                if (!cVar2.f286123l) {
                    cVar2.c(bluetoothGatt, bluetoothGattDescriptor, i16);
                }
            }
        }
    }

    @Override // h41.l
    public void d(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        List list = this.f258892c;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                boolean z16 = ((k41.c) it.next()).f286123l;
            }
        }
    }

    @Override // h41.l
    public void e(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i16) {
        k41.c cVar = this.f258891b;
        if (cVar != null) {
            cVar.e(bluetoothGatt, bluetoothGattCharacteristic, i16);
        }
        List list = this.f258892c;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                k41.c cVar2 = (k41.c) it.next();
                if (!cVar2.f286123l) {
                    cVar2.j(bluetoothGatt, i16);
                }
            }
        }
    }

    @Override // h41.l
    public void f(BluetoothGatt bluetoothGatt, int i16) {
        List list = this.f258892c;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                boolean z16 = ((k41.c) it.next()).f286123l;
            }
        }
    }

    @Override // h41.l
    public void g(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i16) {
        k41.c cVar = this.f258891b;
        if (cVar != null) {
            cVar.g(bluetoothGatt, bluetoothGattCharacteristic, i16);
        }
        List list = this.f258892c;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                k41.c cVar2 = (k41.c) it.next();
                if (!cVar2.f286123l) {
                    cVar2.g(bluetoothGatt, bluetoothGattCharacteristic, i16);
                }
            }
        }
    }

    @Override // h41.l
    public void h(BluetoothGatt bluetoothGatt, int i16, int i17) {
        k41.c cVar = this.f258891b;
        if (cVar != null) {
            cVar.h(bluetoothGatt, i16, i17);
        }
        List list = this.f258892c;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                k41.c cVar2 = (k41.c) it.next();
                if (!cVar2.f286123l) {
                    cVar2.j(bluetoothGatt, i17);
                }
            }
        }
    }

    @Override // h41.l
    public void i(BluetoothGatt bluetoothGatt, int i16, int i17) {
        k41.c cVar = this.f258891b;
        if (cVar != null) {
            cVar.i(bluetoothGatt, i16, i17);
        }
        List list = this.f258892c;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                k41.c cVar2 = (k41.c) it.next();
                if (!cVar2.f286123l) {
                    cVar2.i(bluetoothGatt, i16, i17);
                }
            }
        }
    }

    @Override // h41.l
    public void j(BluetoothGatt bluetoothGatt, int i16) {
        k41.c cVar = this.f258891b;
        if (cVar != null) {
            cVar.j(bluetoothGatt, i16);
        }
        List list = this.f258892c;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                k41.c cVar2 = (k41.c) it.next();
                if (!cVar2.f286123l) {
                    cVar2.j(bluetoothGatt, i16);
                }
            }
        }
    }

    public final synchronized void k() {
        k41.c cVar = this.f258891b;
        if (cVar == null || cVar.f286123l) {
            Queue queue = this.f258890a;
            if (queue != null) {
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) queue;
                if (concurrentLinkedQueue.size() > 0) {
                    k41.c cVar2 = (k41.c) concurrentLinkedQueue.poll();
                    if (cVar2 == null) {
                        m2.s("MicroMsg.Ble.BleConnectDispatcher", "curSerialAction is null, err", new Object[0]);
                        return;
                    }
                    this.f258891b = cVar2;
                    if (cVar2.f286118g) {
                        this.f258893d.postDelayed(new c(this, cVar2), cVar2.f286121j);
                    } else {
                        cVar2.k();
                    }
                }
            }
        }
    }
}
