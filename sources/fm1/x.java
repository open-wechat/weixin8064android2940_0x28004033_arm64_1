package fm1;

import java.util.Arrays;

/* loaded from: classes10.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public final String f231758a;

    /* renamed from: b, reason: collision with root package name */
    public final int f231759b;

    /* renamed from: c, reason: collision with root package name */
    public final String f231760c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f231761d;

    public x(String str, int i16, String str2, byte[] bArr) {
        this.f231758a = str;
        this.f231759b = i16;
        this.f231760c = str2;
        this.f231761d = bArr;
    }

    public String toString() {
        return "SrvDeviceInfo{deviceId='" + this.f231758a + "', rssi=" + this.f231759b + ", name='" + this.f231760c + "', manuData=" + Arrays.toString(this.f231761d) + '}';
    }
}
