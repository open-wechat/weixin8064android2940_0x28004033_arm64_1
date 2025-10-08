package aj1;

import android.bluetooth.BluetoothGattCharacteristic;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f3850a = null;

    /* renamed from: b, reason: collision with root package name */
    public int f3851b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f3852c = 0;

    /* renamed from: d, reason: collision with root package name */
    public BluetoothGattCharacteristic f3853d = null;

    public a(int i16) {
    }

    public byte[] a() {
        int i16 = this.f3852c;
        int i17 = this.f3851b;
        int i18 = i16 - i17;
        if (i18 == 0) {
            return null;
        }
        if (i18 >= 20) {
            i18 = 20;
        }
        byte[] bArr = new byte[i18];
        System.arraycopy(this.f3850a, i17, bArr, 0, i18);
        this.f3851b += i18;
        return bArr;
    }
}
