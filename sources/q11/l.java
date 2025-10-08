package q11;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f332191a = new l();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f332192b = oh5.h.a(k.f332190d);

    public long a(String str) {
        Cursor cursorQuery;
        if (str == null || str.length() == 0) {
            return -1L;
        }
        try {
            ContentResolver contentResolver = a3.f181960a.getContentResolver();
            if (contentResolver != null && (cursorQuery = contentResolver.query((Uri) ((oh5.n) f332192b).getValue(), null, "username=?", new String[]{str}, null)) != null) {
                try {
                    if (!cursorQuery.isClosed() && cursorQuery.moveToFirst()) {
                        h hVar = new h();
                        hVar.convertFrom(cursorQuery);
                        long j16 = hVar.field_timestamp;
                        ai5.b.a(cursorQuery, null);
                        return j16;
                    }
                    ai5.b.a(cursorQuery, null);
                } finally {
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WxaSyncCmdPersistentContentResolver", "getInvalidContactTimestampForUsername(" + str + ") get exception:" + e16, null);
        }
        return -1L;
    }
}
