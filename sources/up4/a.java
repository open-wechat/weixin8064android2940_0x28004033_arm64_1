package up4;

import android.database.Cursor;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a */
    public static final Set f374735a = new HashSet(Arrays.asList("ppt", "pdf", "doc", "docx", "pptx"));

    public static boolean a(String str) {
        if (x8.K0(str)) {
            return false;
        }
        r6 r6Var = new r6(z7.a(str));
        m2.j("MicroMsg.ResDownloaderFileUtils", "deleteFilePath, %s -> %s", str, w6.i(str, false));
        return !r6Var.m() || r6Var.l();
    }

    public static boolean b(String str) {
        if (x8.K0(str)) {
            return false;
        }
        r6 r6Var = new r6(z7.a(str));
        return r6Var.m() && r6Var.x();
    }

    public static String c(String str) {
        int columnIndex;
        Cursor cursorQuery = null;
        m2.j("MicroMsg.ResDownloaderFileUtils", "getContentUriFileExt() called with: filePath = [" + str + "]", null);
        try {
            if (x8.K0(str)) {
                return "";
            }
            try {
                cursorQuery = a3.f181960a.getContentResolver().query(Uri.parse(str), null, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("mime_type")) != -1) {
                    String string = cursorQuery.getString(columnIndex);
                    String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(string);
                    m2.j("MicroMsg.ResDownloaderFileUtils", "getContentUriFileExt: mimeType:%s fileExt:%s", string, extensionFromMimeType);
                    if (!x8.K0(extensionFromMimeType)) {
                        if (!cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                        return extensionFromMimeType;
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.ResDownloaderFileUtils", e16, "getContentUriFileExt", new Object[0]);
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                }
            }
            return "";
        } finally {
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        }
    }

    public static String d(String str) {
        try {
            int iLastIndexOf = str.lastIndexOf(46);
            return (iLastIndexOf == -1 || iLastIndexOf >= str.length() + (-1)) ? "" : str.substring(iLastIndexOf + 1);
        } catch (Exception e16) {
            m2.n("MicroMsg.ResDownloaderFileUtils", e16, "getExtensionFromFileName", new Object[0]);
            return "";
        }
    }

    public static String e(String str, String str2) {
        try {
            String strO = w6.o(str);
            if (!x8.K0(strO)) {
                return strO;
            }
            if (!x8.K0(str) && str.startsWith("content://")) {
                strO = c(str);
            }
            return !x8.K0(strO) ? strO : d(str2);
        } catch (Exception e16) {
            m2.n("MicroMsg.ResDownloaderFileUtils", e16, "getFileExt", new Object[0]);
            return "";
        }
    }

    public static long f(String str) {
        if (x8.K0(str)) {
            return 0L;
        }
        r6 r6Var = new r6(z7.a(str));
        m2.j("MicroMsg.ResDownloaderFileUtils", "getFileLength %s -> %s", str, w6.i(str, false));
        if (r6Var.x()) {
            return r6Var.z();
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.io.Closeable] */
    public static byte[] g(String str) throws Throwable {
        ?? r86;
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStreamF;
        InputStream inputStream = null;
        try {
            try {
                inputStreamF = w6.F(str);
            } catch (FileNotFoundException e16) {
                e = e16;
                byteArrayOutputStream = null;
                inputStreamF = null;
            } catch (IOException e17) {
                e = e17;
                byteArrayOutputStream = null;
                inputStreamF = null;
            } catch (Throwable th6) {
                th = th6;
                r86 = 0;
                h(inputStream);
                h(r86);
                throw th;
            }
            try {
                m2.j("MicroMsg.ResDownloaderFileUtils", "readBytes %s -> %s", str, w6.i(str, false));
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (FileNotFoundException e18) {
                e = e18;
                byteArrayOutputStream = null;
            } catch (IOException e19) {
                e = e19;
                byteArrayOutputStream = null;
            } catch (Throwable th7) {
                th = th7;
                str = null;
                inputStream = inputStreamF;
                r86 = str;
                h(inputStream);
                h(r86);
                throw th;
            }
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i16 = inputStreamF.read(bArr);
                    if (i16 == -1) {
                        byteArrayOutputStream.flush();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        h(inputStreamF);
                        h(byteArrayOutputStream);
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr, 0, i16);
                }
            } catch (FileNotFoundException e26) {
                e = e26;
                m2.n("MicroMsg.ResDownloaderFileUtils", e, "", new Object[0]);
                h(inputStreamF);
                h(byteArrayOutputStream);
                return null;
            } catch (IOException e27) {
                e = e27;
                m2.n("MicroMsg.ResDownloaderFileUtils", e, "", new Object[0]);
                h(inputStreamF);
                h(byteArrayOutputStream);
                return null;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public static void h(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e16) {
            m2.n("MicroMsg.ResDownloaderFileUtils", e16, "", new Object[0]);
            m2.e("MicroMsg.ResDownloaderFileUtils", String.format("%s close failed (%s)", closeable.getClass().getSimpleName(), e16.getMessage()), null);
        }
    }

    public static boolean i(String str, byte[] bArr) throws IOException {
        if (x8.M0(bArr)) {
            return false;
        }
        r6 r6Var = new r6(z7.a(str));
        m2.j("MicroMsg.ResDownloaderFileUtils", "writeBytes %s -> %s", str, w6.i(str, false));
        r6Var.l();
        r6Var.r().H();
        OutputStream outputStreamI = null;
        try {
            try {
                try {
                    outputStreamI = w6.I(r6Var);
                    outputStreamI.write(bArr);
                    try {
                        outputStreamI.flush();
                        outputStreamI.close();
                        return true;
                    } catch (IOException e16) {
                        m2.n("MicroMsg.ResDownloaderFileUtils", e16, "", new Object[0]);
                        return true;
                    }
                } catch (FileNotFoundException e17) {
                    m2.n("MicroMsg.ResDownloaderFileUtils", e17, "", new Object[0]);
                    if (outputStreamI != null) {
                        try {
                            outputStreamI.flush();
                            outputStreamI.close();
                        } catch (IOException e18) {
                            m2.n("MicroMsg.ResDownloaderFileUtils", e18, "", new Object[0]);
                        }
                    }
                    return false;
                }
            } catch (IOException e19) {
                m2.n("MicroMsg.ResDownloaderFileUtils", e19, "", new Object[0]);
                if (outputStreamI != null) {
                    try {
                        outputStreamI.flush();
                        outputStreamI.close();
                    } catch (IOException e26) {
                        m2.n("MicroMsg.ResDownloaderFileUtils", e26, "", new Object[0]);
                    }
                }
                return false;
            }
        } catch (Throwable th6) {
            if (outputStreamI != null) {
                try {
                    outputStreamI.flush();
                    outputStreamI.close();
                } catch (IOException e27) {
                    m2.n("MicroMsg.ResDownloaderFileUtils", e27, "", new Object[0]);
                }
            }
            throw th6;
        }
    }
}
