package ls1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.RandomAccessFile;

/* loaded from: classes8.dex */
public abstract class m {
    public static byte[] a(r6 r6Var) {
        String strO = r6Var.o();
        byte[] bArrA = null;
        if (strO != null && strO.length() > 0) {
            RandomAccessFile randomAccessFileB = w6.B(z7.a(strO), false);
            if (randomAccessFileB.length() == 0) {
                randomAccessFileB.close();
                m2.j("MicroMsg.Channel.ZipEocdCommentTool", "apk file length is zero", null);
            } else {
                try {
                    bArrA = o.a(new r6(z7.a(strO)));
                } catch (Exception e16) {
                    m2.e("MicroMsg.Channel.ZipEocdCommentTool", "readComment, error: %s", e16.getMessage());
                }
                randomAccessFileB.close();
            }
        }
        return bArrA;
    }
}
