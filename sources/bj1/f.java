package bj1;

import aj1.n0;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

/* loaded from: classes8.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f16437a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f16438b;

    static {
        HashMap map = new HashMap();
        f16437a = map;
        HashMap map2 = new HashMap();
        f16438b = map2;
        int i16 = n0.f3946a;
        map2.put("0000fea1-0000-1000-8000-00805f9b34fb", 1L);
        map2.put("0000fea2-0000-1000-8000-00805f9b34fb", 1L);
        map2.put("0000feb1-0000-1000-8000-00805f9b34fb", 16L);
        map2.put("0000feb2-0000-1000-8000-00805f9b34fb", 16L);
        map2.put("0000feb3-0000-1000-8000-00805f9b34fb", 16L);
        map2.put("0000feb4-0000-1000-8000-00805f9b34fb", 16L);
        map.put("0000fee7-0000-1000-8000-00805f9b34fb", 0L);
        map.put("0000181d-0000-1000-8000-00805f9b34fb", 2L);
        map.put("0000180d-0000-1000-8000-00805f9b34fb", 4L);
        map.put("00001810-0000-1000-8000-00805f9b34fb", 8L);
    }

    public static long a(BluetoothGattService bluetoothGattService) {
        if (bluetoothGattService == null) {
            m2.e("bj1.f", "service is null", null);
            return 0L;
        }
        String string = bluetoothGattService.getUuid().toString();
        int i16 = n0.f3946a;
        if (!string.equalsIgnoreCase("0000fee7-0000-1000-8000-00805f9b34fb") || bluetoothGattService.getCharacteristic(UUID.fromString("0000fea1-0000-1000-8000-00805f9b34fb")) == null) {
            Long l16 = (Long) f16437a.get(string);
            if (l16 == null) {
                return 0L;
            }
            return l16.longValue();
        }
        List<BluetoothGattCharacteristic> characteristics = bluetoothGattService.getCharacteristics();
        long jLongValue = 0;
        for (int i17 = 0; i17 < characteristics.size(); i17++) {
            Long l17 = (Long) f16438b.get(characteristics.get(i17).getUuid().toString());
            jLongValue |= l17 == null ? 0L : l17.longValue();
        }
        return jLongValue;
    }

    public static String b(long j16) {
        HashMap map = f16437a;
        for (String str : map.keySet()) {
            if (((Long) map.get(str)).longValue() == j16) {
                return str;
            }
        }
        if (!f16438b.containsValue(Long.valueOf(j16))) {
            return null;
        }
        int i16 = n0.f3946a;
        return "0000fee7-0000-1000-8000-00805f9b34fb";
    }
}
