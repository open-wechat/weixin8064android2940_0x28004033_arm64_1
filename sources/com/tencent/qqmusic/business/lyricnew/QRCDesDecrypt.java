package com.tencent.qqmusic.business.lyricnew;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import wk5.c;
import wk5.n0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0082 J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0002J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0002\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/qqmusic/business/lyricnew/QRCDesDecrypt;", "", "()V", "charToByte", "", "c", "", "decrypt", "", "content", "desDecrypt", "", "byteArray", "", "len", "hexStringToBytes", "hexString", "unZipByte", "data", "Companion", "lib_singresource_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class QRCDesDecrypt {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "QRCDesDecrypt";
    private static final g instance$delegate;
    private static boolean isLoadSuccess;
    private byte _hellAccFlag_;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u0003\u001a\u00020\u0002R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/qqmusic/business/lyricnew/QRCDesDecrypt$Companion;", "", "Loh5/f0;", "excludeLoadSo", "Lcom/tencent/qqmusic/business/lyricnew/QRCDesDecrypt;", "instance$delegate", "Loh5/g;", "getInstance", "()Lcom/tencent/qqmusic/business/lyricnew/QRCDesDecrypt;", "instance", "", "TAG", "Ljava/lang/String;", "", "isLoadSuccess", "Z", "<init>", "()V", "lib_singresource_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final void excludeLoadSo() {
            QRCDesDecrypt.isLoadSuccess = true;
        }

        public final QRCDesDecrypt getInstance() {
            return (QRCDesDecrypt) QRCDesDecrypt.instance$delegate.getValue();
        }
    }

    static {
        try {
            if (!isLoadSuccess) {
                ArrayList arrayList = new ArrayList();
                arrayList.add("desdecrypt");
                Object obj = new Object();
                Collections.reverse(arrayList);
                a.d(obj, arrayList.toArray(), "com/tencent/qqmusic/business/lyricnew/QRCDesDecrypt", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                CsoLoader.e((String) arrayList.get(0));
                a.f(obj, "com/tencent/qqmusic/business/lyricnew/QRCDesDecrypt", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                isLoadSuccess = true;
            }
        } catch (Throwable unused) {
        }
        instance$delegate = h.b(oh5.i.f319903d, QRCDesDecrypt$Companion$instance$2.INSTANCE);
    }

    public /* synthetic */ QRCDesDecrypt(i iVar) {
        this();
    }

    private final byte charToByte(char c16) {
        int i16;
        if ('0' <= c16 && c16 < ':') {
            i16 = c16 - '0';
        } else {
            char c17 = 'A';
            if (!('A' <= c16 && c16 < 'G')) {
                c17 = 'a';
                if (!('a' <= c16 && c16 < 'g')) {
                    return (byte) 0;
                }
            }
            i16 = (c16 - c17) + 10;
        }
        return (byte) i16;
    }

    private final native int desDecrypt(byte[] byteArray, int len);

    private final byte[] hexStringToBytes(String hexString) {
        if (hexString == null || n0.K(hexString)) {
            return null;
        }
        try {
            Locale locale = Locale.getDefault();
            o.f(locale, "getDefault(...)");
            String upperCase = hexString.toUpperCase(locale);
            o.f(upperCase, "toUpperCase(...)");
            int length = upperCase.length() / 2;
            char[] charArray = upperCase.toCharArray();
            o.f(charArray, "toCharArray(...)");
            byte[] bArr = new byte[length];
            for (int i16 = 0; i16 < length; i16++) {
                int i17 = i16 * 2;
                bArr[i16] = (byte) (charToByte(charArray[i17 + 1]) | (charToByte(charArray[i17]) << 4));
            }
            return bArr;
        } catch (Exception e16) {
            e16.toString();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v5 */
    private final byte[] unZipByte(byte[] data) throws Throwable {
        Inflater inflater;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            if (data == 0) {
                return null;
            }
            try {
                inflater = new Inflater();
                try {
                    inflater.setInput(data);
                    byteArrayOutputStream = new ByteArrayOutputStream(1);
                } catch (Exception e16) {
                    e = e16;
                    byteArrayOutputStream = null;
                } catch (Throwable th6) {
                    th = th6;
                    data = 0;
                    if (data != 0) {
                        try {
                            data.close();
                        } catch (Exception e17) {
                            e17.toString();
                        }
                    }
                    if (inflater == null) {
                        throw th;
                    }
                    try {
                        inflater.end();
                        throw th;
                    } catch (Exception e18) {
                        e18.toString();
                        throw th;
                    }
                }
            } catch (Exception e19) {
                e = e19;
                byteArrayOutputStream = null;
                inflater = null;
            } catch (Throwable th7) {
                inflater = null;
                th = th7;
                data = 0;
            }
            try {
                byte[] bArr = new byte[1024];
                while (!inflater.finished()) {
                    byteArrayOutputStream.write(bArr, 0, inflater.inflate(bArr));
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                } catch (Exception e26) {
                    e26.toString();
                }
                try {
                    inflater.end();
                } catch (Exception e27) {
                    e27.toString();
                }
                return byteArray;
            } catch (Exception e28) {
                e = e28;
                e.toString();
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception e29) {
                        e29.toString();
                    }
                }
                if (inflater != null) {
                    try {
                        inflater.end();
                    } catch (Exception e36) {
                        e36.toString();
                    }
                }
                return null;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public final String decrypt(String content) throws Throwable {
        if (content == null || content.length() == 0) {
            return null;
        }
        try {
            byte[] bArrHexStringToBytes = hexStringToBytes(content);
            if (bArrHexStringToBytes == null || !isLoadSuccess) {
                return null;
            }
            desDecrypt(bArrHexStringToBytes, bArrHexStringToBytes.length);
            byte[] bArrUnZipByte = unZipByte(bArrHexStringToBytes);
            if (bArrUnZipByte == null) {
                return null;
            }
            return new String(bArrUnZipByte, c.f393260a);
        } catch (Error e16) {
            e16.toString();
            return null;
        } catch (Exception e17) {
            e17.toString();
            return null;
        }
    }

    private QRCDesDecrypt() {
    }
}
