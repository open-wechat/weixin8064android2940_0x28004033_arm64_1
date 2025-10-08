package h41;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;

/* loaded from: classes10.dex */
public interface l {
    void a(BluetoothGatt bluetoothGatt, int i16, int i17);

    void b(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i16);

    void c(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i16);

    void d(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic);

    void e(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i16);

    void f(BluetoothGatt bluetoothGatt, int i16);

    void g(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i16);

    void h(BluetoothGatt bluetoothGatt, int i16, int i17);

    void i(BluetoothGatt bluetoothGatt, int i16, int i17);

    void j(BluetoothGatt bluetoothGatt, int i16);
}
