package c5;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes11.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f19592a = {112, 114, 111, 0};

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f19593b = {112, 114, 109, 0};

    public static byte[] a(b[] bVarArr, byte[] bArr) throws IOException {
        int i16 = 0;
        int length = 0;
        for (b bVar : bVarArr) {
            length += b(bVar.f19571a, bVar.f19572b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + (bVar.f19575e * 2) + bVar.f19576f + (((((bVar.f19577g * 2) + 8) - 1) & (-8)) / 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, o.f19596c)) {
            int length2 = bVarArr.length;
            while (i16 < length2) {
                b bVar2 = bVarArr[i16];
                l(byteArrayOutputStream, bVar2, b(bVar2.f19571a, bVar2.f19572b, bArr));
                n(byteArrayOutputStream, bVar2);
                k(byteArrayOutputStream, bVar2);
                m(byteArrayOutputStream, bVar2);
                i16++;
            }
        } else {
            for (b bVar3 : bVarArr) {
                l(byteArrayOutputStream, bVar3, b(bVar3.f19571a, bVar3.f19572b, bArr));
            }
            int length3 = bVarArr.length;
            while (i16 < length3) {
                b bVar4 = bVarArr[i16];
                n(byteArrayOutputStream, bVar4);
                k(byteArrayOutputStream, bVar4);
                m(byteArrayOutputStream, bVar4);
                i16++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static String b(String str, String str2, byte[] bArr) {
        byte[] bArr2 = o.f19598e;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = o.f19597d;
        String str3 = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                str2 = str2.replace("!", ":");
            }
            return str2;
        }
        if (str2.equals(ShareConstants.DEX_IN_JAR)) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                str2 = str2.replace("!", ":");
            }
            return str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append((Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!");
        sb6.append(str2);
        return sb6.toString();
    }

    public static int c(int i16, int i17, int i18) {
        if (i16 == 1) {
            throw new IllegalStateException("HOT methods are not stored in the bitmap");
        }
        if (i16 == 2) {
            return i17;
        }
        if (i16 == 4) {
            return i17 + i18;
        }
        throw new IllegalStateException("Unexpected flag: " + i16);
    }

    public static int[] d(InputStream inputStream, int i16) {
        int[] iArr = new int[i16];
        int iE = 0;
        for (int i17 = 0; i17 < i16; i17++) {
            iE += c.e(inputStream);
            iArr[i17] = iE;
        }
        return iArr;
    }

    public static b[] e(InputStream inputStream, byte[] bArr, byte[] bArr2, b[] bVarArr) throws IOException {
        byte[] bArr3 = o.f19599f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, o.f19600g)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iE = c.e(inputStream);
            byte[] bArrC = c.c(inputStream, (int) c.d(inputStream, 4), (int) c.d(inputStream, 4));
            if (inputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrC);
            try {
                b[] bVarArrG = g(byteArrayInputStream, bArr2, iE, bVarArr);
                byteArrayInputStream.close();
                return bVarArrG;
            } catch (Throwable th6) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
                throw th6;
            }
        }
        if (Arrays.equals(o.f19594a, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iD = (int) c.d(inputStream, 1);
        byte[] bArrC2 = c.c(inputStream, (int) c.d(inputStream, 4), (int) c.d(inputStream, 4));
        if (inputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrC2);
        try {
            b[] bVarArrF = f(byteArrayInputStream2, iD, bVarArr);
            byteArrayInputStream2.close();
            return bVarArrF;
        } catch (Throwable th8) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th9) {
                th8.addSuppressed(th9);
            }
            throw th8;
        }
    }

    public static b[] f(InputStream inputStream, int i16, b[] bVarArr) {
        if (inputStream.available() == 0) {
            return new b[0];
        }
        if (i16 != bVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i16];
        int[] iArr = new int[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            int iE = c.e(inputStream);
            iArr[i17] = c.e(inputStream);
            strArr[i17] = new String(c.b(inputStream, iE), StandardCharsets.UTF_8);
        }
        for (int i18 = 0; i18 < i16; i18++) {
            b bVar = bVarArr[i18];
            if (!bVar.f19572b.equals(strArr[i18])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i19 = iArr[i18];
            bVar.f19575e = i19;
            bVar.f19578h = d(inputStream, i19);
        }
        return bVarArr;
    }

    public static b[] g(InputStream inputStream, byte[] bArr, int i16, b[] bVarArr) throws IOException {
        b bVar;
        if (inputStream.available() == 0) {
            return new b[0];
        }
        if (i16 != bVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i17 = 0; i17 < i16; i17++) {
            c.e(inputStream);
            String str = new String(c.b(inputStream, c.e(inputStream)), StandardCharsets.UTF_8);
            long jD = c.d(inputStream, 4);
            int iE = c.e(inputStream);
            if (bVarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i18 = 0; i18 < bVarArr.length; i18++) {
                    if (bVarArr[i18].f19572b.equals(strSubstring)) {
                        bVar = bVarArr[i18];
                        break;
                    }
                }
                bVar = null;
            } else {
                bVar = null;
            }
            if (bVar == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            bVar.f19574d = jD;
            int[] iArrD = d(inputStream, iE);
            if (Arrays.equals(bArr, o.f19598e)) {
                bVar.f19575e = iE;
                bVar.f19578h = iArrD;
            }
        }
        return bVarArr;
    }

    public static b[] h(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, o.f19595b)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iD = (int) c.d(inputStream, 1);
        byte[] bArrC = c.c(inputStream, (int) c.d(inputStream, 4), (int) c.d(inputStream, 4));
        if (inputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrC);
        try {
            b[] bVarArrI = i(byteArrayInputStream, str, iD);
            byteArrayInputStream.close();
            return bVarArrI;
        } catch (Throwable th6) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th7) {
                th6.addSuppressed(th7);
            }
            throw th6;
        }
    }

    public static b[] i(InputStream inputStream, String str, int i16) throws IOException {
        TreeMap treeMap;
        if (inputStream.available() == 0) {
            return new b[0];
        }
        b[] bVarArr = new b[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            int iE = c.e(inputStream);
            int iE2 = c.e(inputStream);
            bVarArr[i17] = new b(str, new String(c.b(inputStream, iE), StandardCharsets.UTF_8), c.d(inputStream, 4), 0L, iE2, (int) c.d(inputStream, 4), (int) c.d(inputStream, 4), new int[iE2], new TreeMap());
        }
        for (int i18 = 0; i18 < i16; i18++) {
            b bVar = bVarArr[i18];
            int iAvailable = inputStream.available() - bVar.f19576f;
            int iE3 = 0;
            while (true) {
                int iAvailable2 = inputStream.available();
                treeMap = bVar.f19579i;
                if (iAvailable2 <= iAvailable) {
                    break;
                }
                iE3 += c.e(inputStream);
                treeMap.put(Integer.valueOf(iE3), 1);
                for (int iE4 = c.e(inputStream); iE4 > 0; iE4--) {
                    c.e(inputStream);
                    int iD = (int) c.d(inputStream, 1);
                    if (iD != 6 && iD != 7) {
                        while (iD > 0) {
                            c.d(inputStream, 1);
                            for (int iD2 = (int) c.d(inputStream, 1); iD2 > 0; iD2--) {
                                c.e(inputStream);
                            }
                            iD--;
                        }
                    }
                }
            }
            if (inputStream.available() != iAvailable) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            bVar.f19578h = d(inputStream, bVar.f19575e);
            int i19 = bVar.f19577g;
            BitSet bitSetValueOf = BitSet.valueOf(c.b(inputStream, ((((i19 * 2) + 8) - 1) & (-8)) / 8));
            for (int i26 = 0; i26 < i19; i26++) {
                int i27 = bitSetValueOf.get(c(2, i26, i19)) ? 2 : 0;
                if (bitSetValueOf.get(c(4, i26, i19))) {
                    i27 |= 4;
                }
                if (i27 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i26));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i26), Integer.valueOf(i27 | num.intValue()));
                }
            }
        }
        return bVarArr;
    }

    public static boolean j(OutputStream outputStream, byte[] bArr, b[] bVarArr) throws IOException {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = o.f19594a;
        int i16 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = o.f19595b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrA = a(bVarArr, bArr3);
                c.f(outputStream, bVarArr.length, 1);
                c.f(outputStream, bArrA.length, 4);
                byte[] bArrA2 = c.a(bArrA);
                c.f(outputStream, bArrA2.length, 4);
                outputStream.write(bArrA2);
                return true;
            }
            byte[] bArr4 = o.f19597d;
            if (Arrays.equals(bArr, bArr4)) {
                c.f(outputStream, bVarArr.length, 1);
                for (b bVar : bVarArr) {
                    int size = bVar.f19579i.size() * 4;
                    String strB = b(bVar.f19571a, bVar.f19572b, bArr4);
                    c.g(outputStream, strB.getBytes(StandardCharsets.UTF_8).length);
                    c.g(outputStream, bVar.f19578h.length);
                    c.f(outputStream, size, 4);
                    c.f(outputStream, bVar.f19573c, 4);
                    outputStream.write(strB.getBytes(StandardCharsets.UTF_8));
                    Iterator it = bVar.f19579i.keySet().iterator();
                    while (it.hasNext()) {
                        c.g(outputStream, ((Integer) it.next()).intValue());
                        c.g(outputStream, 0);
                    }
                    for (int i17 : bVar.f19578h) {
                        c.g(outputStream, i17);
                    }
                }
                return true;
            }
            byte[] bArr5 = o.f19596c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrA3 = a(bVarArr, bArr5);
                c.f(outputStream, bVarArr.length, 1);
                c.f(outputStream, bArrA3.length, 4);
                byte[] bArrA4 = c.a(bArrA3);
                c.f(outputStream, bArrA4.length, 4);
                outputStream.write(bArrA4);
                return true;
            }
            byte[] bArr6 = o.f19598e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            c.g(outputStream, bVarArr.length);
            for (b bVar2 : bVarArr) {
                String strB2 = b(bVar2.f19571a, bVar2.f19572b, bArr6);
                c.g(outputStream, strB2.getBytes(StandardCharsets.UTF_8).length);
                TreeMap treeMap = bVar2.f19579i;
                c.g(outputStream, treeMap.size());
                c.g(outputStream, bVar2.f19578h.length);
                c.f(outputStream, bVar2.f19573c, 4);
                outputStream.write(strB2.getBytes(StandardCharsets.UTF_8));
                Iterator it5 = treeMap.keySet().iterator();
                while (it5.hasNext()) {
                    c.g(outputStream, ((Integer) it5.next()).intValue());
                }
                for (int i18 : bVar2.f19578h) {
                    c.g(outputStream, i18);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            c.g(byteArrayOutputStream, bVarArr.length);
            int i19 = 2;
            int i26 = 2;
            for (b bVar3 : bVarArr) {
                c.f(byteArrayOutputStream, bVar3.f19573c, 4);
                c.f(byteArrayOutputStream, bVar3.f19574d, 4);
                c.f(byteArrayOutputStream, bVar3.f19577g, 4);
                String strB3 = b(bVar3.f19571a, bVar3.f19572b, bArr2);
                int length2 = strB3.getBytes(StandardCharsets.UTF_8).length;
                c.g(byteArrayOutputStream, length2);
                i26 = i26 + 4 + 4 + 4 + 2 + (length2 * 1);
                byteArrayOutputStream.write(strB3.getBytes(StandardCharsets.UTF_8));
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i26 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i26 + ", does not match actual size " + byteArray.length);
            }
            p pVar = new p(d.DEX_FILES, i26, byteArray, false);
            byteArrayOutputStream.close();
            arrayList2.add(pVar);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            int i27 = 0;
            for (int i28 = 0; i28 < bVarArr.length; i28++) {
                try {
                    b bVar4 = bVarArr[i28];
                    c.g(byteArrayOutputStream2, i28);
                    c.g(byteArrayOutputStream2, bVar4.f19575e);
                    i27 = i27 + 2 + 2 + (bVar4.f19575e * 2);
                    k(byteArrayOutputStream2, bVar4);
                } finally {
                }
            }
            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
            if (i27 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i27 + ", does not match actual size " + byteArray2.length);
            }
            p pVar2 = new p(d.CLASSES, i27, byteArray2, true);
            byteArrayOutputStream2.close();
            arrayList2.add(pVar2);
            byteArrayOutputStream2 = new ByteArrayOutputStream();
            int i29 = 0;
            int i36 = 0;
            while (i29 < bVarArr.length) {
                try {
                    b bVar5 = bVarArr[i29];
                    Iterator it6 = bVar5.f19579i.entrySet().iterator();
                    int iIntValue = i16;
                    while (it6.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it6.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        m(byteArrayOutputStream3, bVar5);
                        byte[] byteArray3 = byteArrayOutputStream3.toByteArray();
                        byteArrayOutputStream3.close();
                        byteArrayOutputStream3 = new ByteArrayOutputStream();
                        try {
                            n(byteArrayOutputStream3, bVar5);
                            byte[] byteArray4 = byteArrayOutputStream3.toByteArray();
                            byteArrayOutputStream3.close();
                            c.g(byteArrayOutputStream2, i29);
                            int length3 = byteArray3.length + i19 + byteArray4.length;
                            int i37 = i36 + 2 + 4;
                            ArrayList arrayList4 = arrayList3;
                            c.f(byteArrayOutputStream2, length3, 4);
                            c.g(byteArrayOutputStream2, iIntValue);
                            byteArrayOutputStream2.write(byteArray3);
                            byteArrayOutputStream2.write(byteArray4);
                            i36 = i37 + length3;
                            i29++;
                            arrayList3 = arrayList4;
                            i16 = 0;
                            i19 = 2;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream2.toByteArray();
            if (i36 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i36 + ", does not match actual size " + byteArray5.length);
            }
            p pVar3 = new p(d.METHODS, i36, byteArray5, true);
            byteArrayOutputStream2.close();
            arrayList2.add(pVar3);
            long j16 = 4;
            long size2 = j16 + j16 + 4 + (arrayList2.size() * 16);
            c.f(outputStream, arrayList2.size(), 4);
            int i38 = 0;
            while (i38 < arrayList2.size()) {
                p pVar4 = (p) arrayList2.get(i38);
                c.f(outputStream, pVar4.f19601a.f19584d, 4);
                c.f(outputStream, size2, 4);
                boolean z16 = pVar4.f19603c;
                byte[] bArr7 = pVar4.f19602b;
                if (z16) {
                    long length4 = bArr7.length;
                    byte[] bArrA5 = c.a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrA5);
                    c.f(outputStream, bArrA5.length, 4);
                    c.f(outputStream, length4, 4);
                    length = bArrA5.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    c.f(outputStream, bArr7.length, 4);
                    c.f(outputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i38++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i39 = 0; i39 < arrayList6.size(); i39++) {
                outputStream.write((byte[]) arrayList6.get(i39));
            }
            return true;
        } finally {
            try {
                byteArrayOutputStream.close();
                throw th;
            } catch (Throwable th6) {
                th.addSuppressed(th6);
            }
        }
    }

    public static void k(OutputStream outputStream, b bVar) throws IOException {
        int iIntValue = 0;
        for (int i16 : bVar.f19578h) {
            Integer numValueOf = Integer.valueOf(i16);
            c.g(outputStream, numValueOf.intValue() - iIntValue);
            iIntValue = numValueOf.intValue();
        }
    }

    public static void l(OutputStream outputStream, b bVar, String str) throws IOException {
        c.g(outputStream, str.getBytes(StandardCharsets.UTF_8).length);
        c.g(outputStream, bVar.f19575e);
        c.f(outputStream, bVar.f19576f, 4);
        c.f(outputStream, bVar.f19573c, 4);
        c.f(outputStream, bVar.f19577g, 4);
        outputStream.write(str.getBytes(StandardCharsets.UTF_8));
    }

    public static void m(OutputStream outputStream, b bVar) throws IOException {
        byte[] bArr = new byte[((((bVar.f19577g * 2) + 8) - 1) & (-8)) / 8];
        for (Map.Entry entry : bVar.f19579i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i16 = iIntValue2 & 2;
            int i17 = bVar.f19577g;
            if (i16 != 0) {
                int iC = c(2, iIntValue, i17);
                int i18 = iC / 8;
                bArr[i18] = (byte) ((1 << (iC % 8)) | bArr[i18]);
            }
            if ((iIntValue2 & 4) != 0) {
                int iC2 = c(4, iIntValue, i17);
                int i19 = iC2 / 8;
                bArr[i19] = (byte) ((1 << (iC2 % 8)) | bArr[i19]);
            }
        }
        outputStream.write(bArr);
    }

    public static void n(OutputStream outputStream, b bVar) throws IOException {
        int i16 = 0;
        for (Map.Entry entry : bVar.f19579i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                c.g(outputStream, iIntValue - i16);
                c.g(outputStream, 0);
                i16 = iIntValue;
            }
        }
    }
}
