package com.tencent.mm.plugin.extqlauncher.provider;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.tencent.mm.plugin.ext.provider.ExtContentProviderBase;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import gl.d4;
import nt0.n8;
import oq4.l;
import qi1.c;

/* loaded from: classes9.dex */
public class ExtControlProviderQLauncher extends ExtContentProviderBase {

    /* renamed from: r */
    public static final String[] f94393r;

    /* renamed from: s */
    public static final String[] f94394s;

    /* renamed from: o */
    public final String[] f94395o;

    /* renamed from: p */
    public final int f94396p;

    /* renamed from: q */
    public final Context f94397q;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        uriMatcher.addURI("com.tencent.mm.plugin.extqlauncher", "openQRCodeScan", 18);
        uriMatcher.addURI("com.tencent.mm.plugin.extqlauncher", "batchAddShortcut", 19);
        uriMatcher.addURI("com.tencent.mm.plugin.extqlauncher", "getUnreadCount", 20);
        f94393r = new String[]{"retCode"};
        f94394s = new String[]{d4.COL_ID, "count"};
    }

    public ExtControlProviderQLauncher(String[] strArr, int i16, Context context) {
        this.f94396p = -1;
        this.f94395o = strArr;
        this.f94396p = i16;
        this.f94397q = context;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String[] strArr3 = this.f94395o;
        Context context = this.f94397q;
        int i16 = this.f94396p;
        e(uri, context, i16, strArr3);
        if (uri == null) {
            k(3);
            return null;
        }
        if (x8.K0(this.f94337g) || x8.K0(d())) {
            k(3);
            return null;
        }
        if (!b()) {
            k(1);
            return this.f94334d;
        }
        if (!i(context)) {
            m2.s("MicroMsg.ExtControlProviderQLauncher", "invalid appid ! return null", null);
            k(2);
            return null;
        }
        String[] strArr4 = f94393r;
        switch (i16) {
            case 18:
                if (context == null) {
                    k(4);
                    return null;
                }
                Intent intent = new Intent();
                intent.putExtra("BaseScanUI_select_scan_mode", 1);
                intent.putExtra("BaseScanUI_only_scan_qrcode_with_zbar", true);
                intent.putExtra("key_scan_report_enter_scene", 22);
                l.j(context, "scanner", ".ui.BaseScanUI", intent, null);
                MatrixCursor matrixCursor = new MatrixCursor(strArr4);
                matrixCursor.addRow(new Object[]{1});
                k(0);
                return matrixCursor;
            case 19:
                if (context == null) {
                    k(4);
                    return null;
                }
                l.j(context, "extqlauncher", ".ui.QLauncherCreateShortcutUI", new Intent(), null);
                MatrixCursor matrixCursor2 = new MatrixCursor(strArr4);
                matrixCursor2.addRow(new Object[]{1});
                k(0);
                return matrixCursor2;
            case 20:
                if (context == null) {
                    k(4);
                    return null;
                }
                if (strArr2 == null || strArr2.length <= 0) {
                    m2.e("MicroMsg.ExtControlProviderQLauncher", "wrong args", null);
                    k(3);
                    return null;
                }
                MatrixCursor matrixCursor3 = new MatrixCursor(f94394s);
                for (int i17 = 0; i17 < strArr2.length && i17 < 10; i17++) {
                    try {
                        if (!x8.K0(strArr2[i17])) {
                            if (strArr2[i17].equals("0")) {
                                matrixCursor3.addRow(new Object[]{strArr2[i17], 0});
                            } else {
                                String strG = c.g(strArr2[i17]);
                                if (!x8.K0(strG)) {
                                    p3 p3VarP = ((q3) n8.b().s()).p(strG);
                                    if (p3VarP != null) {
                                        matrixCursor3.addRow(new Object[]{strArr2[i17], Integer.valueOf(p3VarP.g1())});
                                    } else {
                                        matrixCursor3.addRow(new Object[]{strArr2[i17], 0});
                                    }
                                }
                            }
                        }
                    } catch (Exception e16) {
                        m2.e("MicroMsg.ExtControlProviderQLauncher", "exception in updateShortcut, %s", e16.getMessage());
                        k(4);
                        matrixCursor3.close();
                        return null;
                    }
                }
                k(0);
                return matrixCursor3;
            default:
                k(3);
                return null;
        }
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public ExtControlProviderQLauncher() {
        this.f94396p = -1;
    }
}
