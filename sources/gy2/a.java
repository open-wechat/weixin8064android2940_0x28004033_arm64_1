package gy2;

import com.tencent.mm.patchligthdiff.hdiff.HPatch;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes8.dex */
public class a extends ue5.a {
    @Override // ue5.a
    public int a(InputStream inputStream, InputStream inputStream2, File file) throws IOException {
        String absolutePath = file.getAbsolutePath();
        String str = File.separator;
        new File(absolutePath.substring(0, absolutePath.lastIndexOf(str))).mkdirs();
        String strSubstring = file.getAbsolutePath().substring(0, file.getAbsolutePath().lastIndexOf(str));
        String str2 = strSubstring + str + "old_" + file.getName();
        String str3 = strSubstring + str + "diff_" + file.getName();
        File file2 = new File(str2);
        File file3 = new File(str3);
        file2.createNewFile();
        file3.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        byte[] bArr = new byte[8192];
        while (true) {
            int i16 = inputStream.read(bArr, 0, 8192);
            if (i16 == -1) {
                break;
            }
            fileOutputStream.write(bArr, 0, i16);
        }
        fileOutputStream.close();
        FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
        byte[] bArr2 = new byte[8192];
        while (true) {
            int i17 = inputStream2.read(bArr2, 0, 8192);
            if (i17 == -1) {
                fileOutputStream2.close();
                int iPatch = HPatch.patch(file2.getAbsolutePath(), file3.getAbsolutePath(), file.getAbsolutePath(), 262144L);
                m2.j("MicroMsg.HDiffFilePatch", "%s:  res:%s, oldSize:%s, diffSize:%s, newSize:%s", file.getName(), Integer.valueOf(iPatch), Long.valueOf(file2.length()), Long.valueOf(file3.length()), Long.valueOf(file.length()));
                file2.delete();
                file3.delete();
                return iPatch;
            }
            fileOutputStream2.write(bArr2, 0, i17);
        }
    }
}
