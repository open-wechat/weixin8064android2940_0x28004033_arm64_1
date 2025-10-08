package y51;

import com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.HCEService;
import java.util.Arrays;

/* loaded from: classes12.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f430030a;

    /* renamed from: b, reason: collision with root package name */
    public final String f430031b;

    public j(HCEService hCEService, byte[] bArr) {
        this.f430031b = "";
        this.f430030a = bArr;
        this.f430031b = p.a(bArr);
    }

    public String a() {
        int i16;
        if (!this.f430031b.startsWith("00a4")) {
            return "";
        }
        byte[] bArr = this.f430030a;
        if (bArr.length < 5) {
            return "";
        }
        if (bArr.length >= 7 && bArr[4] == 0) {
            i16 = ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            if (bArr.length < 5) {
                return "";
            }
            i16 = bArr[4] & 255;
        }
        int i17 = i16 + 5;
        return bArr.length < i17 ? "" : p.a(Arrays.copyOfRange(bArr, 5, i17)).toUpperCase();
    }
}
