package mv1;

import com.tencent.mm.sdk.platformtools.m2;
import yv1.c0;

/* loaded from: classes10.dex */
public class b extends c0 {

    /* renamed from: d, reason: collision with root package name */
    public static b f307295d;

    @Override // yv1.d0
    public void F4(int i16, long j16, int i17, int i18, byte[] bArr) {
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Long.valueOf(j16);
        objArr[2] = Integer.valueOf(i17);
        objArr[3] = Integer.valueOf(i18);
        objArr[4] = Integer.valueOf(bArr == null ? -1 : bArr.length);
        m2.j("MicroMsg.exdevice.DeviceRequestManager", "------onDeviceRequest------ errorCode = %d, deviceId = %d, seq = %d, cmdId = %d, datalength = %d", objArr);
        xv1.a.a(j16, i16 == 0 ? 1 : 0);
        if (ew1.i.a(bArr) == null) {
            m2.e("MicroMsg.exdevice.DeviceRequestManager", "dataIn is null!!! Just leave without process data", null);
        } else {
            new a(i16, j16, i17, i18, bArr).a();
        }
    }
}
