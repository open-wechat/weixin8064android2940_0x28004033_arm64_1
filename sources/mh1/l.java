package mh1;

import android.database.Cursor;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Uri f304959d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Uri uri) {
        super(0);
        this.f304959d = uri;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Uri uri = this.f304959d;
        Cursor cursorA = n.a(r.f304969d, uri, "mime_type", "_size");
        if (cursorA == null) {
            return null;
        }
        try {
            cursorA.moveToFirst();
            String string = cursorA.isNull(0) ? null : cursorA.getString(0);
            if (string == null) {
                m2.e("WxDocumentFile", "Get mime type form uri(%s) failed.", uri);
                ai5.b.a(cursorA, null);
                return null;
            }
            boolean zB = kotlin.jvm.internal.o.b("vnd.android.document/directory", string);
            Long lValueOf = cursorA.isNull(1) ? null : Long.valueOf(cursorA.getLong(1));
            r rVar = new r(uri, zB, lValueOf != null ? lValueOf.longValue() : zB ? 4096L : 0L);
            ai5.b.a(cursorA, null);
            return rVar;
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ai5.b.a(cursorA, th6);
                throw th7;
            }
        }
    }
}
