package ly0;

import com.tencent.stubs.logger.Log;
import iy0.j;
import java.io.DataInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import ny0.e;

/* loaded from: classes11.dex */
public class c {
    public static final long a(long j16, String str) throws b {
        if (j16 >= 0) {
            return j16;
        }
        throw new b("Bad value for " + str + ": " + j16);
    }

    public static void b(DataInputStream dataInputStream, List list, List list2) throws IOException {
        try {
            int i16 = dataInputStream.readInt();
            a(i16, "deltaFriendlyNewFileWorkRangeLength - readMinEntry");
            for (int i17 = 0; i17 < i16; i17++) {
                dataInputStream.readInt();
                dataInputStream.readLong();
                dataInputStream.readLong();
                dataInputStream.readLong();
                long j16 = dataInputStream.readInt();
                a(j16, "readMinEntry - getGeneralPurposeFlagBit11");
                dataInputStream.readLong();
                dataInputStream.readLong();
                long j17 = dataInputStream.readInt();
                a(j17, "readMinEntry - getFileNameBytesSize");
                if (j17 > 0) {
                    if (list == null || !list.contains(Long.valueOf(i17))) {
                        dataInputStream.skipBytes((int) j17);
                    } else {
                        byte[] bArr = new byte[(int) j17];
                        dataInputStream.readFully(bArr);
                        list2.add(jy0.a.a(bArr, j16 == 1));
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public e c(DataInputStream dataInputStream) throws IOException {
        String str;
        byte[] bytes = "MMPATCH7Z1_0".getBytes("US-ASCII");
        byte[] bArr = new byte[bytes.length];
        dataInputStream.readFully(bArr);
        if (!Arrays.equals(bytes, bArr)) {
            throw new b("Bad identifier");
        }
        dataInputStream.skip(4L);
        long j16 = dataInputStream.readLong();
        a(j16, "delta-friendly old file size");
        int i16 = dataInputStream.readInt();
        if (i16 > 0) {
            byte[] bArr2 = new byte[i16];
            dataInputStream.readFully(bArr2);
            str = new String(bArr2, StandardCharsets.UTF_8);
        } else {
            str = "";
        }
        long j17 = dataInputStream.readLong();
        a(j17, "newFileSize file size");
        Log.i("HdiffApk-MMPatchReader", "checkNonNegative, newFileSize = " + j17 + ", newFileMD5Length = " + i16 + ", newFileMD5 = " + str);
        System.out.println("checkNonNegative, newFileSize = " + j17 + ", newFileMD5Length = " + i16 + ", newFileMD5 = " + str);
        long j18 = (long) dataInputStream.readInt();
        a(j18, "old file uncompression instruction count");
        int i17 = (int) j18;
        ArrayList arrayList = new ArrayList(i17);
        int i18 = 0;
        long j19 = -1;
        while (i18 < i17) {
            long j26 = dataInputStream.readLong();
            a(j26, "old file uncompression range offset");
            long j27 = j17;
            long j28 = dataInputStream.readLong();
            a(j28, "old file uncompression range length");
            long j29 = j16;
            long j36 = dataInputStream.readInt();
            a(j36, "delta-friendly new file recompression range length");
            boolean z16 = j36 == 1;
            if (j26 < j19) {
                throw new b("old file uncompression ranges out of order or overlapping");
            }
            arrayList.add(new j(j26, j28, null, z16));
            j19 = j26 + j28;
            i18++;
            j17 = j27;
            j16 = j29;
        }
        long j37 = j16;
        long j38 = j17;
        int i19 = dataInputStream.readInt();
        a(i19, "numDeltaFriendlyNewFileRecompressionInstructions");
        ArrayList arrayList2 = new ArrayList(i19);
        long j39 = -1;
        for (int i26 = 0; i26 < i19; i26++) {
            long j46 = dataInputStream.readLong();
            a(j46, "delta-friendly new file recompression range offset");
            long j47 = dataInputStream.readLong();
            a(j47, "delta-friendly new file recompression range length");
            long j48 = dataInputStream.readInt();
            a(j48, "isDeflateCompressedIndex");
            boolean z17 = j48 == 1;
            if (j46 < j39) {
                throw new b("delta-friendly new file recompression ranges out of order or overlapping");
            }
            j39 = j46 + j47;
            arrayList2.add(new j(j46, j47, null, z17));
        }
        int i27 = dataInputStream.readInt();
        a(i27, "mapSizePosNewToOldSize");
        for (int i28 = 0; i28 < i27; i28++) {
            dataInputStream.readLong();
            dataInputStream.readLong();
        }
        int i29 = dataInputStream.readInt();
        ArrayList arrayList3 = new ArrayList(i29);
        for (int i36 = 0; i36 < i29; i36++) {
            long j49 = dataInputStream.readLong();
            a(j49, "newPosIndex - error");
            arrayList3.add(Long.valueOf(j49));
        }
        Collections.sort(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        System.currentTimeMillis();
        b(dataInputStream, arrayList3, arrayList4);
        b(dataInputStream, null, arrayList4);
        long j56 = dataInputStream.readInt();
        if (j56 < 1 || j56 > 1) {
            throw new b("Bad value for num delta records: " + j56 + " (valid range: [1,1]");
        }
        int i37 = (int) j56;
        ArrayList arrayList5 = new ArrayList(i37);
        int i38 = 0;
        while (i38 < i37) {
            dataInputStream.readByte();
            long j57 = dataInputStream.readLong();
            a(j57, "deltaDescriptors - deltaFriendlyOldFileWorkRangeOffset");
            long j58 = dataInputStream.readLong();
            a(j58, "deltaDescriptors - deltaFriendlyOldFileWorkRangeLength");
            long j59 = dataInputStream.readLong();
            a(j59, "deltaDescriptors - deltaFriendlyNewFileWorkRangeOffset");
            long j66 = dataInputStream.readLong();
            a(j66, "deltaDescriptors - deltaFriendlyNewFileWorkRangeLength");
            ArrayList arrayList6 = arrayList2;
            long j67 = dataInputStream.readLong();
            a(j67, "delta length");
            arrayList5.add(new ny0.a(new j(j57, j58, null), new j(j59, j66, null), j67));
            i38++;
            arrayList4 = arrayList4;
            arrayList2 = arrayList6;
            i37 = i37;
            arrayList3 = arrayList3;
            str = str;
        }
        return new e(Collections.unmodifiableList(arrayList), Collections.unmodifiableList(arrayList2), j37, Collections.unmodifiableList(arrayList5), str, j38, ((ny0.a) arrayList5.get(0)).f315295a.f275080e, ((ny0.a) arrayList5.get(0)).f315296b.f275080e, arrayList3, arrayList4);
    }
}
