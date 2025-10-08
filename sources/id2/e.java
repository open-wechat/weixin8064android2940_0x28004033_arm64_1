package id2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public abstract class e {
    public static final void a(String zipFilePath, String unzipFolder) throws Throwable {
        o.g(zipFilePath, "zipFilePath");
        o.g(unzipFolder, "unzipFolder");
        if (!(zipFilePath.length() == 0)) {
            if (!(unzipFolder.length() == 0)) {
                m2.j("LiveUnZip", "checkAndUnzip zipFilePath:" + zipFilePath + " unzipFolder: " + unzipFolder, null);
                if ((zipFilePath.length() == 0) || !w6.k(zipFilePath)) {
                    return;
                }
                String strConcat = unzipFolder.concat("_temp");
                w6.f(strConcat);
                w6.f(unzipFolder);
                w6.v(strConcat);
                m2.j("LiveUnZip", "unZip result unzipStatus: " + w6.R(zipFilePath, strConcat) + " moveDirStatus: " + w6.w(strConcat, unzipFolder), null);
                return;
            }
        }
        m2.e("LiveUnZip", "unZip fail path empty, zipFilePath: " + zipFilePath + " unzipFolder: " + unzipFolder, null);
    }
}
