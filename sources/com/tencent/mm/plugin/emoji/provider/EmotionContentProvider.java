package com.tencent.mm.plugin.emoji.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import uu4.w;
import vj.d0;

/* loaded from: classes10.dex */
public class EmotionContentProvider extends ContentProvider {

    /* renamed from: d, reason: collision with root package name */
    public static final UriMatcher f92239d;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f92239d = uriMatcher;
        String str = d0.f382995a;
        uriMatcher.addURI(str, "EmojiGroupInfo", 1);
        uriMatcher.addURI(str, "userinfo", 2);
        uriMatcher.addURI(str, "GetEmotionListCache", 3);
        uriMatcher.addURI(str, "EmojiInfo", 4);
        uriMatcher.addURI(str, "EmojiInfoDesc", 5);
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x0580 A[PHI: r13
  0x0580: PHI (r13v36 android.database.Cursor) = (r13v35 android.database.Cursor), (r13v41 android.database.Cursor) binds: [B:185:0x057e, B:178:0x056d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x021e A[PHI: r3 r13
  0x021e: PHI (r3v4 int) = (r3v13 int), (r3v8 int) binds: [B:71:0x021c, B:64:0x01f2] A[DONT_GENERATE, DONT_INLINE]
  0x021e: PHI (r13v100 android.database.Cursor) = (r13v99 android.database.Cursor), (r13v101 android.database.Cursor) binds: [B:71:0x021c, B:64:0x01f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x022c  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.Bundle call(java.lang.String r12, java.lang.String r13, android.os.Bundle r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.provider.EmotionContentProvider.call(java.lang.String, java.lang.String, android.os.Bundle):android.os.Bundle");
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        if (!j1.i().f345523k || !j1.b().m()) {
            m2.j("MicroMsg.EmotionContentProvider", "[delete] kernel or account not init.", null);
            return 0;
        }
        if (f92239d.match(uri) != 3) {
            return 0;
        }
        return j1.u().f345459f.delete("GetEmotionListCache", str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (!j1.i().f345523k || !j1.b().m()) {
            m2.j("MicroMsg.EmotionContentProvider", "[insert] kernel or account not init.", null);
            return uri;
        }
        if (f92239d.match(uri) != 3) {
            return uri;
        }
        return Uri.withAppendedPath(uri, j1.u().f345459f.y("GetEmotionListCache", w.f376155p.f264826b, contentValues, false) + "");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        m2.j("MicroMsg.EmotionContentProvider", "[onCreate]", null);
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!j1.i().f345523k || !j1.b().m()) {
            m2.j("MicroMsg.EmotionContentProvider", "[query] kernel or account not init.", null);
            return null;
        }
        m2.j("MicroMsg.EmotionContentProvider", "[query] path:%s selection:%s", uri.getPath(), str);
        int iMatch = f92239d.match(uri);
        if (iMatch == 1 || iMatch == 3 || iMatch == 4 || iMatch == 5) {
            return j1.u().f345459f.a(str, strArr2, 2);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (!j1.i().f345523k || !j1.b().m()) {
            m2.j("MicroMsg.EmotionContentProvider", "[update] kernel or account not init.", null);
            return -1;
        }
        int iMatch = f92239d.match(uri);
        if (iMatch == 1) {
            return j1.u().f345459f.e("EmojiGroupInfo", contentValues, str, strArr);
        }
        if (iMatch != 2) {
            return -1;
        }
        j1.u().d().w(((Integer) contentValues.get("type")).intValue(), contentValues.get("value"));
        return 0;
    }
}
