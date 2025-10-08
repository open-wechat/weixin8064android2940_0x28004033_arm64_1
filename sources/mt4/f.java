package mt4;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.u6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.lang.reflect.Field;

/* loaded from: classes6.dex */
public abstract class f {

    /* renamed from: a */
    public static Field f306902a;

    public static String a(ExifInterface exifInterface, String str) throws NoSuchFieldException, SecurityException {
        if (f306902a == null) {
            try {
                Field declaredField = ExifInterface.class.getDeclaredField("mMimeType");
                declaredField.setAccessible(true);
                f306902a = declaredField;
            } catch (NoSuchFieldException e16) {
                m2.s("MicroMsg.ExifMimeTypeInterface", "getFiledErr: " + e16.getMessage(), null);
            }
        }
        Field field = f306902a;
        if (field != null) {
            try {
                switch (((Integer) field.get(exifInterface)).intValue()) {
                    case 1:
                        return "image/x-sony-arw";
                    case 2:
                        return "image/x-canon-cr2";
                    case 3:
                        return "image/x-adobe-dng";
                    case 4:
                        return "image/jpeg";
                    case 5:
                        return "image/x-nikon-nef";
                    case 6:
                        return "image/x-nikon-nrw";
                    case 7:
                        return "image/x-olympus-orf";
                    case 8:
                        return "image/x-pentax-pef";
                    case 9:
                        return "image/x-fuji-raf";
                    case 10:
                        return "image/x-panasonic-rw2";
                    case 11:
                        return "image/x-samsung-srw";
                    case 12:
                        return "image/heif";
                    default:
                        return b(str);
                }
            } catch (IllegalAccessException e17) {
                m2.s("MicroMsg.MimeTypeUtil", "getFiledValueErr: " + e17.getMessage(), null);
            }
            m2.s("MicroMsg.MimeTypeUtil", "getFiledValueErr: " + e17.getMessage(), null);
        }
        return null;
    }

    public static String b(String str) throws IOException {
        if (str == null) {
            return null;
        }
        r6 r6Var = new r6(z7.a(str));
        if (r6Var.m()) {
            try {
                u6 u6Var = new u6(r6Var);
                try {
                    byte[] bArr = new byte[6];
                    if (u6Var.read(bArr) != -1 && new String(bArr).startsWith("GIF8")) {
                        m2.j("MicroMsg.MimeTypeUtil", "is gif file", null);
                        u6Var.close();
                        return "image/gif";
                    }
                    u6Var.close();
                } finally {
                }
            } catch (IOException e16) {
                m2.s("MicroMsg.MimeTypeUtil", "getOtherMimeType: parseGifFile fail, err = " + e16.getMessage(), null);
            }
        }
        return null;
    }
}
