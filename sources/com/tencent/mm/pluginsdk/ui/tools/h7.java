package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.webkit.MimeTypeMap;

/* loaded from: classes4.dex */
public class h7 {

    /* renamed from: a, reason: collision with root package name */
    public String f181222a;

    /* renamed from: b, reason: collision with root package name */
    public int f181223b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f181224c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f181225d;

    public h7(Context context, Uri uri) {
        this.f181223b = 0;
        this.f181225d = context;
        this.f181224c = uri;
        String string = null;
        if (uri == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UriFileHelper", "initFileTypeAndPath uri == null", null);
            return;
        }
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UriFileHelper", "initFileTypeAndPath context == null", null);
            return;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String type = context.getContentResolver().getType(uri);
        if (type != null && type.length() > 0) {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UriFileHelper", "getFilePath : fail, cursor is null", null);
            } else if (cursorQuery.getCount() <= 0 || !cursorQuery.moveToFirst()) {
                cursorQuery.close();
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UriFileHelper", "getFilePath : fail, cursor getCount is 0 or moveToFirst fail", null);
            } else {
                int columnIndex = cursorQuery.getColumnIndex("_data");
                if (columnIndex == -1) {
                    cursorQuery.close();
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UriFileHelper", "getFilePath : columnIdx is -1, column with columnName = _data does not exist", null);
                } else {
                    string = cursorQuery.getString(columnIndex);
                    cursorQuery.close();
                }
            }
            this.f181222a = string;
        } else if (uri.getPath() != null) {
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(uri.getPath());
            if (!r6Var.m()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UriFileHelper", "File is null", null);
                this.f181223b = 0;
                return;
            }
            String strO = r6Var.o();
            this.f181222a = strO;
            int iLastIndexOf = strO.lastIndexOf(".");
            if (iLastIndexOf == -1 || iLastIndexOf >= this.f181222a.length() - 1) {
                this.f181223b = 1;
            } else {
                type = singleton.getMimeTypeFromExtension(this.f181222a.substring(iLastIndexOf + 1));
            }
        }
        if (type == null || this.f181222a == null) {
            this.f181223b = 0;
            return;
        }
        if (type.contains("image")) {
            this.f181223b = 3;
        } else if (type.contains("video")) {
            this.f181223b = 4;
        } else if (type.contains("audio")) {
            this.f181223b = 5;
        } else if (type.contains("mm_item")) {
            this.f181223b = 2;
        } else {
            this.f181223b = 1;
        }
        uri.toString();
    }
}
