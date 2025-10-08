package com.tencent.liteav.videoconsumer.a;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoconsumer.decoder.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private boolean f28456a = false;

    /* renamed from: com.tencent.liteav.videoconsumer.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0014a {
        boolean a(int i16, int i17, int i18, int i19);
    }

    public static byte[] a(byte[] bArr) {
        byte b16;
        byte[] bArr2 = new byte[(bArr.length * 3) / 2];
        int i16 = 0;
        int i17 = 0;
        while (i16 < bArr.length) {
            if (i16 < bArr.length - 2 && (b16 = bArr[i16]) == 0) {
                int i18 = i16 + 1;
                if (bArr[i18] == 0) {
                    int i19 = i16 + 2;
                    if (bArr[i19] <= 3) {
                        int i26 = i17 + 1;
                        bArr2[i17] = b16;
                        int i27 = i26 + 1;
                        bArr2[i26] = bArr[i18];
                        bArr2[i27] = 3;
                        i17 = i27 + 1;
                        i16 = i19;
                    }
                }
            }
            bArr2[i17] = bArr[i16];
            i16++;
            i17++;
        }
        if (i17 == bArr.length) {
            return bArr;
        }
        byte[] bArr3 = new byte[i17];
        System.arraycopy(bArr2, 0, bArr3, 0, i17);
        return bArr3;
    }

    public final byte[] a(InputStream inputStream, InterfaceC0014a interfaceC0014a) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b bVar = new b(inputStream, byteArrayOutputStream);
        bVar.b(8);
        int iA = (int) bVar.a();
        bVar.b(8);
        bVar.a();
        bVar.d();
        boolean z16 = false;
        if (iA == 100 || iA == 110 || iA == 122 || iA == 144) {
            if (bVar.c() == 3) {
                bVar.b(1);
            }
            bVar.d();
            bVar.d();
            bVar.b(1);
            if (bVar.a(true)) {
                for (int i16 = 0; i16 < 8; i16++) {
                    if (bVar.a(true)) {
                        if (i16 < 6) {
                            bVar.c(16);
                        } else {
                            bVar.c(64);
                        }
                    }
                }
            }
        }
        bVar.d();
        int iC = bVar.c();
        if (iC == 0) {
            bVar.d();
        } else if (iC == 1) {
            bVar.b(1);
            bVar.d();
            bVar.d();
            int iC2 = bVar.c();
            for (int i17 = 0; i17 < iC2; i17++) {
                bVar.d();
            }
        }
        bVar.c();
        bVar.b(1);
        bVar.d();
        bVar.d();
        if (!bVar.a(true)) {
            bVar.b(1);
        }
        bVar.b(1);
        if (bVar.a(true) && !interfaceC0014a.a(bVar.c(), bVar.c(), bVar.c(), bVar.c())) {
            return null;
        }
        if (bVar.a(false)) {
            bVar.b(true);
            if (bVar.a(true) && ((int) bVar.a()) == 255) {
                bVar.b(16);
                bVar.b(16);
            }
            if (bVar.a(true)) {
                bVar.b(1);
            }
            if (bVar.a(true)) {
                bVar.b(3);
                bVar.b(1);
                if (bVar.a(true)) {
                    bVar.b(8);
                    bVar.b(8);
                    bVar.b(8);
                }
            }
            if (bVar.a(true)) {
                bVar.d();
                bVar.d();
            }
            if (bVar.a(true)) {
                bVar.b(32);
                bVar.b(32);
                bVar.b(1);
            }
            boolean zA = bVar.a(true);
            if (zA) {
                a(bVar);
            }
            boolean zA2 = bVar.a(true);
            if (zA2) {
                a(bVar);
            }
            if (zA || zA2) {
                bVar.b(1);
            }
            bVar.b(1);
            if (bVar.a(false)) {
                bVar.b(true);
                bVar.a(true);
                bVar.d();
                bVar.d();
                bVar.d();
                bVar.d();
                bVar.d();
                if (!this.f28456a) {
                    LiteavLog.w("H264SPSModifier", "decode: do not add max_dec_frame_buffering when it is ".concat(String.valueOf(bVar.b())));
                    this.f28456a = true;
                }
            } else {
                bVar.b(true);
                bVar.b(true);
                bVar.d(0);
                bVar.d(0);
                bVar.d(10);
                bVar.d(10);
                bVar.d(0);
                bVar.d(1);
                if (!this.f28456a) {
                    LiteavLog.w("H264SPSModifier", "decode: add max_dec_frame_buffering 1 when it is no exist");
                    this.f28456a = true;
                }
                z16 = true;
            }
            if (!z16) {
                return null;
            }
        } else {
            bVar.b(true);
            bVar.b(false);
            bVar.b(false);
            bVar.b(false);
            bVar.b(false);
            bVar.b(false);
            bVar.b(false);
            bVar.b(false);
            bVar.b(false);
            bVar.b(true);
            bVar.b(true);
            bVar.d(0);
            bVar.d(0);
            bVar.d(10);
            bVar.d(10);
            bVar.d(0);
            bVar.d(1);
            if (!this.f28456a) {
                LiteavLog.w("H264SPSModifier", "decode: add max_dec_frame_buffering 1 when vui is no exist");
                this.f28456a = true;
            }
        }
        bVar.e();
        return byteArrayOutputStream.toByteArray();
    }

    private static void a(b bVar) throws IOException {
        int iC = bVar.c();
        bVar.a(4);
        bVar.a(4);
        for (int i16 = 0; i16 <= iC; i16++) {
            bVar.d();
            bVar.d();
            bVar.a(1);
        }
        bVar.a(5);
        bVar.a(5);
        bVar.a(5);
        bVar.a(5);
    }
}
