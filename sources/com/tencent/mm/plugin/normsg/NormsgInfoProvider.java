package com.tencent.mm.plugin.normsg;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public final class NormsgInfoProvider extends ContentProvider {
    static {
        Uri.parse("content://" + (a3.f181961b + ".plugin.normsg.NMInfo"));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.Bundle call(java.lang.String r5, java.lang.String r6, android.os.Bundle r7) {
        /*
            r4 = this;
            java.lang.String r7 = "invoke: %s, with arg: %s"
            java.lang.Object[] r6 = new java.lang.Object[]{r5, r6}
            java.lang.String r0 = "MicroMsg.NormsgIP"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r6)
            java.lang.String r6 = "m0"
            boolean r6 = r6.equals(r5)
            r7 = 0
            if (r6 == 0) goto L72
            xc3.r r5 = xc3.r.INSTANCE
            java.lang.String r6 = ".!\"f=/%' (3n,-!51;.)"
            java.lang.String r6 = r5.r6(r6)
            java.lang.String r1 = "isReqFrom "
            java.lang.String r2 = r4.getCallingPackage()     // Catch: java.lang.Exception -> L44
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L44
            r3.<init>(r1)     // Catch: java.lang.Exception -> L44
            r3.append(r2)     // Catch: java.lang.Exception -> L44
            java.lang.String r1 = "; expectPkg "
            r3.append(r1)     // Catch: java.lang.Exception -> L44
            r3.append(r6)     // Catch: java.lang.Exception -> L44
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> L44
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r7)     // Catch: java.lang.Exception -> L44
            if (r2 == 0) goto L5a
            boolean r6 = r2.equals(r6)     // Catch: java.lang.Exception -> L44
            if (r6 == 0) goto L5a
            r6 = 1
            goto L5b
        L44:
            r6 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "isReqFrom error:"
            r1.<init>(r2)
            java.lang.String r6 = r6.toString()
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r6, r7)
        L5a:
            r6 = 0
        L5b:
            if (r6 != 0) goto L5e
            goto L71
        L5e:
            java.lang.String r5 = r5.dg()     // Catch: java.lang.Throwable -> L71
            if (r5 != 0) goto L66
            java.lang.String r5 = ""
        L66:
            android.os.Bundle r6 = new android.os.Bundle     // Catch: java.lang.Throwable -> L71
            r6.<init>()     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = "STR_RESULT"
            r6.putString(r0, r5)     // Catch: java.lang.Throwable -> L71
            r7 = r6
        L71:
            return r7
        L72:
            java.lang.String r6 = "unknown method: %s"
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            com.tencent.mm.sdk.platformtools.m2.s(r0, r6, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.normsg.NormsgInfoProvider.call(java.lang.String, java.lang.String, android.os.Bundle):android.os.Bundle");
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
