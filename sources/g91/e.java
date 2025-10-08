package g91;

import java.io.IOException;
import wq4.oz4;

/* loaded from: classes8.dex */
public class e extends oz4 {

    /* renamed from: h, reason: collision with root package name */
    public String f236843h;

    /* renamed from: i, reason: collision with root package name */
    public String f236844i;

    /* renamed from: m, reason: collision with root package name */
    public long f236845m;

    public final void b(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            throw new IOException("Invalid bytes");
        }
        super.parseFrom(bArr);
    }

    public final byte[] c() {
        return super.toByteArray();
    }

    public String toString() {
        return "PrefetchPkgDownloadInfo{packageMD5='" + this.f236843h + "', packageURL='" + this.f236844i + "', urlLifespan=" + this.f236845m + ", appId='" + this.f406916d + "', packageKey='" + this.f406917e + "', packageType=" + this.f406918f + ", packageVersion=" + this.f406919g + '}';
    }
}
