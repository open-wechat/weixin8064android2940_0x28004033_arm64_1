package h41;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes8.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f258897a;

    /* renamed from: b, reason: collision with root package name */
    public Map f258898b;

    /* renamed from: c, reason: collision with root package name */
    public volatile k41.k f258899c = null;

    /* renamed from: d, reason: collision with root package name */
    public volatile k41.j f258900d = null;

    /* renamed from: e, reason: collision with root package name */
    public volatile k41.i f258901e = null;

    public i(Context context) {
        this.f258897a = context;
    }

    public final List a() {
        ArrayList arrayList = new ArrayList();
        Map map = this.f258898b;
        if (map == null) {
            m2.s("MicroMsg.Ble.BleConnectMgr", "getConnectedBleDevices, connectWorkers is null", new Object[0]);
            return arrayList;
        }
        for (k kVar : map.values()) {
            BluetoothGatt bluetoothGatt = kVar.f258907e;
            if (bluetoothGatt != null) {
                String name = bluetoothGatt.getDevice().getName();
                boolean z16 = x8.f182599a;
                if (name == null) {
                    name = "";
                }
                arrayList.add(new k41.f(name, kVar.f258905c));
            }
        }
        return arrayList;
    }

    public final List b(List list) {
        boolean z16;
        if (list == null || list.isEmpty()) {
            return a();
        }
        ArrayList arrayList = new ArrayList();
        Map map = this.f258898b;
        if (map == null) {
            m2.s("MicroMsg.Ble.BleConnectMgr", "getConnectedBleDevices, connectWorkers is null", new Object[0]);
            return arrayList;
        }
        for (k kVar : map.values()) {
            BluetoothGatt bluetoothGatt = kVar.f258907e;
            if (bluetoothGatt != null) {
                List listM = kVar.m();
                if (listM != null) {
                    ArrayList<k41.g> arrayList2 = (ArrayList) listM;
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList(arrayList2.size());
                        for (k41.g gVar : arrayList2) {
                            if (gVar.f286142b) {
                                arrayList3.add(gVar.f286141a);
                            }
                        }
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z16 = false;
                                break;
                            }
                            String str = (String) it.next();
                            Iterator it5 = arrayList3.iterator();
                            while (it5.hasNext()) {
                                if (Objects.equals(str, (String) it5.next())) {
                                    z16 = true;
                                    break;
                                }
                            }
                        }
                        if (z16) {
                            String name = bluetoothGatt.getDevice().getName();
                            boolean z17 = x8.f182599a;
                            if (name == null) {
                                name = "";
                            }
                            arrayList.add(new k41.f(name, kVar.f258905c));
                        }
                    }
                }
                m2.s("MicroMsg.Ble.BleConnectMgr", "getConnectedBleDevices, services is empty", new Object[0]);
            }
        }
        return arrayList;
    }

    public final List c(h hVar) {
        ArrayList arrayList = new ArrayList();
        BluetoothManager bluetoothManagerE = m41.b.e();
        if (bluetoothManagerE == null) {
            m2.s("MicroMsg.Ble.BleConnectMgr", "getConnectedBleDevicesSysImpl, bluetoothManager is null", new Object[0]);
            return arrayList;
        }
        for (BluetoothDevice bluetoothDevice : bluetoothManagerE.getConnectedDevices(7)) {
            hVar.getClass();
            arrayList.add(new k41.f(bluetoothDevice.getName(), bluetoothDevice.getAddress()));
        }
        return arrayList;
    }
}
