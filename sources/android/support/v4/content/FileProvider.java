package android.support.v4.content;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.g7;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.vfs.VFSFileProvider;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import vj0.b;
import zn.a;

@Deprecated
/* loaded from: classes11.dex */
public class FileProvider extends VFSFileProvider {
    private final androidx.core.content.FileProvider mFallback = new androidx.core.content.FileProvider();

    private static String getOldUriActualPath(Uri uri) {
        String path = uri.getPath();
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        for (String str : Arrays.asList("/root_path/", "/external/")) {
            if (path.startsWith(str)) {
                return "/" + path.substring(str.length());
            }
        }
        return null;
    }

    public static Uri getUriForFile(Context context, String str, File file) {
        return w6.j(r6.j(file), str);
    }

    private static boolean isOldUri(Uri uri) {
        return !TextUtils.isEmpty(getOldUriActualPath(uri));
    }

    private static boolean simpleInjectionInspect(Context context, Uri uri) {
        String path;
        String str;
        if (uri == null || (path = uri.getPath()) == null || !path.startsWith("/root_path/")) {
            return true;
        }
        String str2 = "/" + path.substring(11);
        String str3 = "/" + context.getPackageName() + "/";
        if (!str2.contains(str3)) {
            return true;
        }
        String strSubstring = str2.substring(str2.indexOf(str3) + str3.length());
        if (!strSubstring.contains("/")) {
            return false;
        }
        String strConcat = "/".concat(strSubstring);
        Iterator it = Arrays.asList("/shared_prefs/", "/databases/", "/files/mmkv/").iterator();
        while (it.hasNext()) {
            if (strConcat.startsWith((String) it.next())) {
                return false;
            }
        }
        for (String str4 : Arrays.asList("/MicroMsg/", "/WeChat/")) {
            if (strConcat.startsWith(str4)) {
                String strSubstring2 = strConcat.substring(str4.length());
                if (strSubstring2.contains("/")) {
                    String[] strArrSplit = strSubstring2.split("/");
                    if (strArrSplit.length == 2 && (str = strArrSplit[0]) != null && str.length() == 32) {
                        return false;
                    }
                } else {
                    continue;
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.vfs.VFSFileProvider, android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        this.mFallback.attachInfo(context, providerInfo);
    }

    @Override // com.tencent.mm.vfs.VFSFileProvider, android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return isOldUri(uri) ? this.mFallback.delete(uri, str, strArr) : super.delete(uri, str, strArr);
    }

    @Override // com.tencent.mm.vfs.VFSFileProvider, android.content.ContentProvider
    public String getType(Uri uri) {
        return isOldUri(uri) ? this.mFallback.getType(uri) : super.getType(uri);
    }

    @Override // com.tencent.mm.vfs.VFSFileProvider, android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (isOldUri(uri)) {
            return this.mFallback.insert(uri, contentValues);
        }
        super.insert(uri, contentValues);
        throw null;
    }

    @Override // com.tencent.mm.vfs.VFSFileProvider, android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        String oldUriActualPath = getOldUriActualPath(uri);
        if (TextUtils.isEmpty(oldUriActualPath)) {
            return super.openFile(uri, str);
        }
        if (!i1.c(oldUriActualPath)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("WorkProfiles", g7.c(getContext()));
            linkedHashMap.put("DATA_ROOT", b.e());
            a.a(CodecError.CONFIG_SURFACE_NULL, "UriFile", null, linkedHashMap, "openUnExportablePath", uri.toString(), oldUriActualPath, getCallingPackage());
        }
        if (simpleInjectionInspect(getContext(), uri)) {
            return this.mFallback.openFile(uri, str);
        }
        throw new IllegalArgumentException("Illegal file-provider access: " + uri);
    }

    @Override // com.tencent.mm.vfs.VFSFileProvider, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return isOldUri(uri) ? this.mFallback.query(uri, strArr, str, strArr2, str2) : super.query(uri, strArr, str, strArr2, str2);
    }

    @Override // com.tencent.mm.vfs.VFSFileProvider, android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (isOldUri(uri)) {
            return this.mFallback.update(uri, contentValues, str, strArr);
        }
        super.update(uri, contentValues, str, strArr);
        throw null;
    }
}
