package com.tencent.mm.vfs;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public class VFSFileProvider extends ContentProvider {
    private static final String[] COLUMNS = {"_display_name", "_size"};
    private static final Pattern PATH_SEPARATE = Pattern.compile("/");
    private String mAuthority;

    public static z7 a(Uri uri) {
        String strSubstring;
        String strSubstring2;
        String str;
        String path = uri.getPath();
        if (path == null || path.isEmpty()) {
            return null;
        }
        if (path.startsWith("/")) {
            path = path.substring(1);
        }
        String[] strArrSplit = PATH_SEPARATE.split(path, 3);
        if (strArrSplit.length < 2) {
            return null;
        }
        String str2 = strArrSplit[0];
        if (!str2.startsWith("@")) {
            strSubstring = "wcf";
            strSubstring2 = path.substring(str2.length() + 1);
            str = str2;
        } else {
            if (strArrSplit.length < 3) {
                return null;
            }
            strSubstring = str2.substring(1);
            str = strArrSplit[1].equals("@") ? null : strArrSplit[1];
            strSubstring2 = strArrSplit[2];
        }
        return new z7(strSubstring, str, strSubstring2, null, null);
    }

    public static Uri vfsUriToContentUri(z7 z7Var, String str) {
        String string;
        String str2 = z7Var.f199963d;
        if (str2 == null || str2.isEmpty() || str2.equals("file")) {
            return null;
        }
        boolean zEquals = str2.equals("wcf");
        String str3 = z7Var.f199965f;
        String str4 = z7Var.f199964e;
        if (zEquals) {
            string = str4 + str3;
        } else {
            StringBuilder sb6 = new StringBuilder("@");
            sb6.append(str2);
            sb6.append('/');
            if (str4 == null || str4.isEmpty()) {
                str4 = "@";
            }
            sb6.append(str4);
            sb6.append(str3);
            string = sb6.toString();
        }
        return new Uri.Builder().scheme("content").authority(str).path(string).build();
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        this.mAuthority = providerInfo.authority;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        z7 z7VarA = a(uri);
        if (z7VarA == null) {
            throw new IllegalArgumentException("No mapping found for " + uri);
        }
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        return (z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b)) ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        Context context;
        z7 z7VarA = a(uri);
        if (z7VarA == null) {
            throw new IllegalArgumentException("No mapping found for " + uri);
        }
        String str = z7VarA.f199963d;
        if (str != null && str.equals("content") && (context = getContext()) != null) {
            return context.getContentResolver().getType(z7VarA.h());
        }
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        int iLastIndexOf2 = (iLastIndexOf < 0 ? strSubstring : strSubstring.substring(iLastIndexOf + 1)).lastIndexOf(46);
        if (iLastIndexOf2 < 0) {
            return "application/octet-stream";
        }
        int iLastIndexOf3 = strSubstring.lastIndexOf("/");
        if (iLastIndexOf3 >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf3 + 1);
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring.substring(iLastIndexOf2 + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        z7 z7VarA = a(uri);
        if (z7VarA == null) {
            throw new FileNotFoundException("File not found: " + uri);
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.w(z2VarO.f199953b, str);
        }
        throw new FileNotFoundException("File not found: " + uri);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i16;
        x1 x1VarM;
        z7 z7VarA = a(uri);
        if (z7VarA == null) {
            throw new IllegalArgumentException("No mapping found for " + uri);
        }
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        if (strArr == null) {
            strArr = COLUMNS;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        z2 z2VarO = null;
        int i17 = 0;
        for (String str4 : strArr) {
            if ("_display_name".equals(str4)) {
                strArr3[i17] = "_display_name";
                i16 = i17 + 1;
                String strSubstring = z7VarA.f199965f;
                int iLastIndexOf = strSubstring.lastIndexOf("/");
                if (iLastIndexOf >= 0) {
                    strSubstring = strSubstring.substring(iLastIndexOf + 1);
                }
                objArr[i17] = strSubstring;
            } else if ("_size".equals(str4)) {
                strArr3[i17] = "_size";
                i16 = i17 + 1;
                z2VarO = a3.f199467a.o(z7VarA, z2VarO);
                long j16 = 0;
                if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                    j16 = x1VarM.f199919c;
                }
                objArr[i17] = Long.valueOf(j16);
            }
            i17 = i16;
        }
        String[] strArr4 = (String[]) Arrays.copyOf(strArr3, i17);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i17);
        MatrixCursor matrixCursor = new MatrixCursor(strArr4, 1);
        matrixCursor.addRow(objArrCopyOf);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }
}
