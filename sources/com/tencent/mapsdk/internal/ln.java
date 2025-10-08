package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.internal.lk;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes11.dex */
public final class ln {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f31772a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b, reason: collision with root package name */
    private final lg<String, String> f31773b = new lg<>(1000);

    /* renamed from: c, reason: collision with root package name */
    private final lk.g<lk.i<MessageDigest>> f31774c = lk.a(10, new lk.e<lk.i<MessageDigest>>() { // from class: com.tencent.mapsdk.internal.ln.1
        private static lk.i<MessageDigest> b() {
            try {
                return new lk.i<>(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e16) {
                throw new RuntimeException(e16);
            }
        }

        @Override // com.tencent.mapsdk.internal.lk.e
        public final /* synthetic */ lk.i<MessageDigest> a() {
            return b();
        }
    });

    public final String a(String str) {
        String strB;
        synchronized (this.f31773b) {
            strB = this.f31773b.b((lg<String, String>) str);
        }
        if (strB == null) {
            lk.i<MessageDigest> iVarA = this.f31774c.a();
            try {
                iVarA.f31761a.update(str.getBytes());
                byte[] bArrDigest = iVarA.f31761a.digest();
                if (bArrDigest == null || bArrDigest.length == 0) {
                    strB = null;
                } else {
                    char[] cArr = new char[bArrDigest.length * 2];
                    for (int i16 = 0; i16 < bArrDigest.length; i16++) {
                        byte b16 = bArrDigest[i16];
                        int i17 = i16 * 2;
                        char[] cArr2 = f31772a;
                        cArr[i17 + 1] = cArr2[b16 & 15];
                        cArr[i17 + 0] = cArr2[((byte) (b16 >>> 4)) & 15];
                    }
                    strB = new String(cArr);
                }
            } finally {
                this.f31774c.a(iVarA);
            }
        }
        synchronized (this.f31773b) {
            this.f31773b.a(str, strB);
        }
        return strB;
    }

    private static String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length * 2];
        for (int i16 = 0; i16 < bArr.length; i16++) {
            byte b16 = bArr[i16];
            int i17 = i16 * 2;
            char[] cArr2 = f31772a;
            cArr[i17 + 1] = cArr2[b16 & 15];
            cArr[i17 + 0] = cArr2[((byte) (b16 >>> 4)) & 15];
        }
        return new String(cArr);
    }
}
