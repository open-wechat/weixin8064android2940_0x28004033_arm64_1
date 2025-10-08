package com.tencent.mm.plugin.ext.provider;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.MatrixCursor;
import android.net.Uri;
import com.tencent.mm.plugin.appbrand.jsapi.audio.t2;
import com.tencent.mm.sdk.platformtools.b9;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;

/* loaded from: classes9.dex */
public class ExtControlProviderMsg extends ExtContentProviderBase {

    /* renamed from: t */
    public static final String[] f94346t = {"msgId", "fromUserId", "fromUserNickName", "msgType", DownloadInfo.CONTENTTYPE, "content", "status", "createTime"};

    /* renamed from: u */
    public static final String[] f94347u = {"userId", "unReadCount"};

    /* renamed from: v */
    public static final String[] f94348v = {"userId", "unReadCount"};

    /* renamed from: w */
    public static final String[] f94349w = {"userId", "retCode", "msgId"};

    /* renamed from: x */
    public static final String[] f94350x = {"msgId", "retCode"};

    /* renamed from: y */
    public static final String[] f94351y = {"msgId", "retCode"};

    /* renamed from: z */
    public static final UriMatcher f94352z;

    /* renamed from: o */
    public MatrixCursor f94353o;

    /* renamed from: p */
    public final boolean f94354p;

    /* renamed from: q */
    public final String[] f94355q;

    /* renamed from: r */
    public int f94356r;

    /* renamed from: s */
    public Context f94357s;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f94352z = uriMatcher;
        uriMatcher.addURI(b9.b(), "oneMsg", 7);
        uriMatcher.addURI(b9.b(), "unReadCount", 8);
        uriMatcher.addURI(b9.b(), "unReadMsgs", 9);
        uriMatcher.addURI(b9.b(), "unReadUserList", 10);
        uriMatcher.addURI(b9.b(), "recordMsg", 11);
        uriMatcher.addURI(b9.b(), t2.NAME, 12);
        uriMatcher.addURI(b9.b(), "setReaded", 13);
        uriMatcher.addURI(b9.b(), "sendTextMsg", 14);
    }

    public ExtControlProviderMsg() {
        this.f94353o = null;
        this.f94354p = false;
        this.f94355q = null;
        this.f94356r = -1;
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

    /* JADX WARN: Removed duplicated region for block: B:135:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0105 A[Catch: Exception -> 0x0154, TryCatch #0 {Exception -> 0x0154, blocks: (B:138:0x00ff, B:140:0x0105, B:142:0x010c, B:146:0x0127, B:149:0x013e, B:137:0x00f7), top: B:158:0x00f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x010c A[Catch: Exception -> 0x0154, TryCatch #0 {Exception -> 0x0154, blocks: (B:138:0x00ff, B:140:0x0105, B:142:0x010c, B:146:0x0127, B:149:0x013e, B:137:0x00f7), top: B:158:0x00f7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(android.database.MatrixCursor r17, com.tencent.mm.storage.i8 r18, com.tencent.mm.storage.d3 r19, boolean r20, java.lang.String r21, boolean r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ext.provider.ExtControlProviderMsg.n(android.database.MatrixCursor, com.tencent.mm.storage.i8, com.tencent.mm.storage.d3, boolean, java.lang.String, boolean, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:664:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x0730  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v12, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r12v24, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [int] */
    /* JADX WARN: Type inference failed for: r15v7 */
    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.database.Cursor query(android.net.Uri r26, java.lang.String[] r27, java.lang.String r28, java.lang.String[] r29, java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 1882
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ext.provider.ExtControlProviderMsg.query(android.net.Uri, java.lang.String[], java.lang.String, java.lang.String[], java.lang.String):android.database.Cursor");
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public ExtControlProviderMsg(String[] strArr, int i16, Context context) {
        this.f94353o = null;
        this.f94354p = false;
        this.f94355q = null;
        this.f94354p = true;
        this.f94355q = strArr;
        this.f94356r = i16;
        this.f94357s = context;
    }
}
