package u31;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.InputStream;

/* loaded from: classes6.dex */
public abstract class d {
    public static void a(InputStream inputStream, String str) {
        if (inputStream == null || !c(str)) {
            return;
        }
        ExifInterface exifInterface = new ExifInterface(str);
        c.a(new ExifInterface(inputStream), exifInterface);
        exifInterface.setAttribute(ExifInterface.TAG_ORIENTATION, null);
        exifInterface.setAttribute(ExifInterface.TAG_IMAGE_WIDTH, null);
        exifInterface.setAttribute(ExifInterface.TAG_THUMBNAIL_IMAGE_WIDTH, null);
        exifInterface.saveAttributes();
    }

    public static void b(String str, String str2) {
        if (c(str) && c(str2)) {
            ExifInterface exifInterface = new ExifInterface(str2);
            c.a(new ExifInterface(str), exifInterface);
            exifInterface.setAttribute(ExifInterface.TAG_ORIENTATION, null);
            exifInterface.setAttribute(ExifInterface.TAG_IMAGE_WIDTH, null);
            exifInterface.setAttribute(ExifInterface.TAG_THUMBNAIL_IMAGE_WIDTH, null);
            exifInterface.saveAttributes();
        }
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        return !z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b);
    }
}
