package h41;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import e41.a0;
import e41.x;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k implements l {

    /* renamed from: b */
    public final Context f258904b;

    /* renamed from: c */
    public final String f258905c;

    /* renamed from: d */
    public volatile d f258906d;

    /* renamed from: e */
    public volatile BluetoothGatt f258907e;

    /* renamed from: f */
    public List f258908f;

    /* renamed from: g */
    public volatile Map f258909g;

    /* renamed from: k */
    public final i f258913k;

    /* renamed from: a */
    public final String f258903a = "MicroMsg.Ble.BleConnectWorker#" + hashCode();

    /* renamed from: h */
    public volatile k41.k f258910h = null;

    /* renamed from: i */
    public volatile k41.j f258911i = null;

    /* renamed from: j */
    public volatile k41.i f258912j = null;

    /* renamed from: l */
    public volatile int f258914l = -1;

    /* renamed from: m */
    public final BroadcastReceiver f258915m = new j(this);

    public k(Context context, String str, i iVar) {
        this.f258904b = context;
        this.f258905c = str;
        this.f258913k = iVar;
    }

    @Override // h41.l
    public void a(BluetoothGatt bluetoothGatt, int i16, int i17) throws JSONException {
        String str = this.f258903a;
        Object[] objArr = new Object[3];
        objArr[0] = bluetoothGatt != null ? bluetoothGatt.getDevice().getAddress() : "";
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = k41.h.a(i17);
        m2.j(str, "[onMtuChanged]gatt deviceId:%s mtu:%d status:%s", objArr);
        if (bluetoothGatt == null) {
            return;
        }
        if (i17 == 0) {
            this.f258914l = i16;
            String address = bluetoothGatt.getDevice().getAddress();
            k41.i iVar = this.f258912j;
            if (iVar != null) {
                a0 a0Var = new a0(null);
                com.tencent.mm.plugin.appbrand.jsapi.l lVar = ((x) iVar).f218446a;
                if (lVar == null) {
                    m2.s("MicroMsg.JsApiOpenBluetoothAdapter", "dispatch#OnBLEMTUChangeEvent, service is null", null);
                } else {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("deviceId", address);
                        jSONObject.put("mtu", i16);
                    } catch (JSONException e16) {
                        m2.s("MicroMsg.JsApiOpenBluetoothAdapter", "dispatch#OnBLEMTUChangeEvent, put params fail since " + e16, null);
                    }
                    String string = jSONObject.toString();
                    int componentId = lVar.getComponentId();
                    a0Var.p(lVar);
                    a0Var.f76781h = componentId;
                    a0Var.f76779f = string;
                    a0Var.m();
                    m2.j("MicroMsg.JsApiOpenBluetoothAdapter", "dispatch#OnBLEMTUChangeEvent, paramsStr: " + string, null);
                }
            }
        }
        d dVar = this.f258906d;
        if (dVar == null) {
            return;
        }
        dVar.a(bluetoothGatt, i16, i17);
    }

    @Override // h41.l
    public void b(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i16) {
        String str = this.f258903a;
        Object[] objArr = new Object[2];
        objArr[0] = bluetoothGatt != null ? bluetoothGatt.getDevice().getAddress() : "";
        objArr[1] = bluetoothGattDescriptor != null ? bluetoothGattDescriptor.getUuid().toString().toUpperCase() : "";
        m2.j(str, "[onDescriptorRead]gatt deviceId:%s descriptorId:%s", objArr);
        d dVar = this.f258906d;
        if (dVar == null) {
            return;
        }
        dVar.b(bluetoothGatt, bluetoothGattDescriptor, i16);
    }

    @Override // h41.l
    public void c(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i16) {
        String str = this.f258903a;
        Object[] objArr = new Object[2];
        objArr[0] = bluetoothGatt != null ? bluetoothGatt.getDevice().getAddress() : "";
        objArr[1] = bluetoothGattDescriptor != null ? bluetoothGattDescriptor.getUuid().toString().toUpperCase() : "";
        m2.j(str, "[onDescriptorWrite]gatt deviceId:%s descriptorId:%s", objArr);
        d dVar = this.f258906d;
        if (dVar == null) {
            return;
        }
        dVar.c(bluetoothGatt, bluetoothGattDescriptor, i16);
    }

    @Override // h41.l
    public void d(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        String str = this.f258903a;
        Object[] objArr = new Object[2];
        objArr[0] = bluetoothGatt != null ? bluetoothGatt.getDevice().getAddress() : "";
        objArr[1] = bluetoothGattCharacteristic != null ? bluetoothGattCharacteristic.getUuid().toString().toUpperCase() : "";
        m2.j(str, "[onCharacteristicChanged]gatt deviceId:%s characteristicId:%s", objArr);
        d dVar = this.f258906d;
        if (dVar == null) {
            return;
        }
        dVar.d(bluetoothGatt, bluetoothGattCharacteristic);
        if (bluetoothGatt == null || bluetoothGattCharacteristic == null) {
            return;
        }
        k41.j jVar = this.f258911i;
        if (jVar == null) {
            m2.s(this.f258903a, "[change] onBleCharacteristicValueChange is null", new Object[0]);
            return;
        }
        String str2 = new String(Base64.encode(bluetoothGattCharacteristic.getValue(), 2));
        String address = bluetoothGatt.getDevice().getAddress();
        String upperCase = bluetoothGattCharacteristic.getService().getUuid().toString().toUpperCase();
        String upperCase2 = bluetoothGattCharacteristic.getUuid().toString().toUpperCase();
        m2.j(this.f258903a, "[change]deviceId %s, serviceId %s, characteristicId %s, value %s", address, upperCase, upperCase2, str2);
        jVar.a(address, upperCase, upperCase2, str2);
    }

    @Override // h41.l
    public void e(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i16) {
        String str = this.f258903a;
        Object[] objArr = new Object[3];
        objArr[0] = bluetoothGatt != null ? bluetoothGatt.getDevice().getAddress() : "";
        objArr[1] = bluetoothGattCharacteristic != null ? bluetoothGattCharacteristic.getUuid().toString().toUpperCase() : "";
        objArr[2] = k41.h.a(i16);
        m2.j(str, "[onCharacteristicRead]gatt deviceId:%s characteristicId:%s status:%s", objArr);
        d dVar = this.f258906d;
        if (dVar == null) {
            return;
        }
        dVar.e(bluetoothGatt, bluetoothGattCharacteristic, i16);
        if (bluetoothGatt == null || bluetoothGattCharacteristic == null || i16 != 0) {
            return;
        }
        k41.j jVar = this.f258911i;
        if (jVar == null) {
            m2.s(this.f258903a, "[change] onBleCharacteristicValueChange is null", new Object[0]);
            return;
        }
        String str2 = new String(Base64.encode(bluetoothGattCharacteristic.getValue(), 2));
        String address = bluetoothGatt.getDevice().getAddress();
        String upperCase = bluetoothGattCharacteristic.getService().getUuid().toString().toUpperCase();
        String upperCase2 = bluetoothGattCharacteristic.getUuid().toString().toUpperCase();
        m2.j(this.f258903a, "[read]deviceId %s, serviceId %s, characteristicId %s, value %s", address, upperCase, upperCase2, str2);
        jVar.a(address, upperCase, upperCase2, str2);
    }

    @Override // h41.l
    public void f(BluetoothGatt bluetoothGatt, int i16) {
        String str = this.f258903a;
        Object[] objArr = new Object[2];
        objArr[0] = bluetoothGatt != null ? bluetoothGatt.getDevice().getAddress() : "";
        objArr[1] = k41.h.a(i16);
        m2.j(str, "[onReliableWriteCompleted]gatt deviceId:%s status:%s", objArr);
        d dVar = this.f258906d;
        if (dVar == null) {
            return;
        }
        dVar.f(bluetoothGatt, i16);
    }

    @Override // h41.l
    public void g(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i16) {
        String str = this.f258903a;
        Object[] objArr = new Object[4];
        objArr[0] = bluetoothGatt != null ? bluetoothGatt.getDevice().getAddress() : "";
        objArr[1] = bluetoothGattCharacteristic != null ? bluetoothGattCharacteristic.getUuid().toString().toUpperCase() : "";
        objArr[2] = bluetoothGattCharacteristic != null ? Arrays.asList(bluetoothGattCharacteristic.getValue()) : "";
        objArr[3] = k41.h.a(i16);
        m2.j(str, "[onCharacteristicWrite]gatt deviceId:%s characteristicId:%s value:%s, status:%s", objArr);
        d dVar = this.f258906d;
        if (dVar == null) {
            return;
        }
        dVar.g(bluetoothGatt, bluetoothGattCharacteristic, i16);
    }

    @Override // h41.l
    public void h(BluetoothGatt bluetoothGatt, int i16, int i17) {
        String str = this.f258903a;
        Object[] objArr = new Object[3];
        objArr[0] = bluetoothGatt != null ? bluetoothGatt.getDevice().getAddress() : "";
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = k41.h.a(i17);
        m2.j(str, "[onReadRemoteRssi]gatt deviceId:%s rssi:%d status:%s", objArr);
        d dVar = this.f258906d;
        if (dVar == null) {
            return;
        }
        dVar.h(bluetoothGatt, i16, i17);
    }

    @Override // h41.l
    public void i(BluetoothGatt bluetoothGatt, int i16, int i17) {
        String str = this.f258903a;
        Object[] objArr = new Object[3];
        objArr[0] = bluetoothGatt != null ? bluetoothGatt.getDevice().getAddress() : "";
        objArr[1] = k41.h.a(i16);
        objArr[2] = i17 == 2 ? "CONNECTED" : "DISCONNECTED";
        m2.j(str, "[onConnectionStateChange]gatt deviceId:%s gattStatus:%s, newState:%s", objArr);
        d dVar = this.f258906d;
        if (dVar == null) {
            return;
        }
        dVar.i(bluetoothGatt, i16, i17);
        if (i16 != 0) {
            k(true);
        } else if (i17 != 2 && i17 == 0) {
            k(true);
        }
    }

    @Override // h41.l
    public void j(BluetoothGatt bluetoothGatt, int i16) {
        String str = this.f258903a;
        Object[] objArr = new Object[2];
        objArr[0] = bluetoothGatt != null ? bluetoothGatt.getDevice().getAddress() : "";
        objArr[1] = k41.h.a(i16);
        m2.j(str, "[onServicesDiscovered]gatt deviceId:%s status:%s", objArr);
        d dVar = this.f258906d;
        if (dVar == null) {
            return;
        }
        dVar.j(bluetoothGatt, i16);
    }

    public synchronized void k(boolean z16) {
        m2.j(this.f258903a, "closeMyself deviceId:%s", this.f258905c);
        o(z16);
        d dVar = this.f258906d;
        if (dVar != null) {
            synchronized (dVar) {
                Queue queue = dVar.f258890a;
                if (queue != null) {
                    ((ConcurrentLinkedQueue) queue).clear();
                    dVar.f258890a = null;
                }
                List list = dVar.f258892c;
                if (list != null) {
                    ((ArrayList) list).clear();
                    dVar.f258892c = null;
                }
            }
            this.f258906d = null;
        }
        List list2 = this.f258908f;
        if (list2 != null) {
            ((ArrayList) list2).clear();
            this.f258908f = null;
        }
        Map map = this.f258909g;
        if (map != null) {
            ((ConcurrentHashMap) map).clear();
            this.f258909g = null;
        }
        i iVar = this.f258913k;
        String str = this.f258905c;
        Map map2 = iVar.f258898b;
        if (map2 == null) {
            m2.s("MicroMsg.Ble.BleConnectMgr", "removeWorker, connectWorkers is null", new Object[0]);
        } else {
            ((ConcurrentHashMap) map2).remove(str);
        }
    }

    public final synchronized d l() {
        d dVar;
        dVar = this.f258906d;
        if (dVar == null) {
            dVar = new d();
            synchronized (dVar) {
                dVar.f258890a = new ConcurrentLinkedQueue();
                dVar.f258892c = new ArrayList();
            }
            this.f258906d = dVar;
        }
        return dVar;
    }

    public synchronized List m() {
        BluetoothGatt bluetoothGatt = this.f258907e;
        if (bluetoothGatt == null) {
            m2.e(this.f258903a, "[getServices] bluetoothGatt is null, err", new Object[0]);
            return null;
        }
        if (x8.K0(this.f258905c)) {
            m2.e(this.f258903a, "[getServices] deviceId is null, err", new Object[0]);
            return null;
        }
        if (this.f258908f == null) {
            List<BluetoothGattService> services = bluetoothGatt.getServices();
            if (services == null) {
                m2.s(this.f258903a, "[getServices] bluetoothGattServices is null, err", new Object[0]);
                return null;
            }
            this.f258908f = new ArrayList();
            ArrayList arrayList = new ArrayList();
            for (BluetoothGattService bluetoothGattService : services) {
                k41.g gVar = new k41.g();
                gVar.f286141a = bluetoothGattService.getUuid().toString().toUpperCase();
                gVar.f286142b = bluetoothGattService.getType() == 0;
                if (gVar.f286141a.equals("00001800-0000-1000-8000-00805F9B34FB") || gVar.f286141a.equals("00001801-0000-1000-8000-00805F9B34FB")) {
                    arrayList.add(gVar);
                } else {
                    this.f258908f.add(gVar);
                }
            }
            if (arrayList.size() > 0) {
                this.f258908f.addAll(arrayList);
            }
        } else {
            m2.j(this.f258903a, "[getServices] use cache", new Object[0]);
        }
        return new ArrayList(this.f258908f);
    }

    public synchronized void n() {
        m2.j(this.f258903a, "init deviceId:%s", this.f258905c);
        if (this.f258904b != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            this.f258904b.registerReceiver(this.f258915m, intentFilter);
        }
        this.f258906d = l();
        this.f258909g = new ConcurrentHashMap();
    }

    public final synchronized void o(boolean z16) {
        BluetoothGatt bluetoothGatt = this.f258907e;
        if (bluetoothGatt != null) {
            m2.j(this.f258903a, "deviceId:%s innerCloseMyself", this.f258905c);
            if (z16) {
                String str = this.f258905c;
                k41.k kVar = this.f258910h;
                if (kVar == null) {
                    m2.s(this.f258903a, "notifyConnectionStateChange, onBleConnectionStateChange is null", new Object[0]);
                } else {
                    kVar.a(str, false);
                }
            }
            if (g41.b.a().f236000d) {
                m2.j(this.f258903a, "deviceId:%s refreshGattCache", this.f258905c);
                BluetoothGatt bluetoothGatt2 = this.f258907e;
                if (bluetoothGatt2 != null) {
                    try {
                        Method method = BluetoothGatt.class.getMethod("refresh", new Class[0]);
                        if (method != null) {
                            method.setAccessible(true);
                            ((Boolean) method.invoke(bluetoothGatt2, new Object[0])).booleanValue();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            try {
                bluetoothGatt.disconnect();
                bluetoothGatt.close();
                this.f258907e = null;
            } catch (Exception unused2) {
            }
        }
    }

    public synchronized void p() {
        m2.j(this.f258903a, "uninit deviceId:%s", this.f258905c);
        Context context = this.f258904b;
        if (context != null) {
            context.unregisterReceiver(this.f258915m);
        }
        o(true);
        d dVar = this.f258906d;
        if (dVar != null) {
            synchronized (dVar) {
                Queue queue = dVar.f258890a;
                if (queue != null) {
                    ((ConcurrentLinkedQueue) queue).clear();
                    dVar.f258890a = null;
                }
                List list = dVar.f258892c;
                if (list != null) {
                    ((ArrayList) list).clear();
                    dVar.f258892c = null;
                }
            }
            this.f258906d = null;
        }
        List list2 = this.f258908f;
        if (list2 != null) {
            ((ArrayList) list2).clear();
            this.f258908f = null;
        }
        Map map = this.f258909g;
        if (map != null) {
            ((ConcurrentHashMap) map).clear();
            this.f258909g = null;
        }
        this.f258910h = null;
        this.f258911i = null;
        this.f258912j = null;
    }
}
