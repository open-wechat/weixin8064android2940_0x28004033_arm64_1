package tc5;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.lang.reflect.Method;
import org.chromium.net.NetError;

/* loaded from: classes8.dex */
public class n implements sc5.a {

    /* renamed from: a, reason: collision with root package name */
    public int f363616a = -1;

    /* renamed from: b, reason: collision with root package name */
    public String f363617b = "";

    @Override // sc5.a
    public synchronized sc5.f a(Context context) {
        if (!b()) {
            this.f363616a = -205;
            return sc5.f.a(-205);
        }
        System.currentTimeMillis();
        this.f363616a = 0;
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
            if (cursorQuery == null) {
                this.f363616a = -201;
                return sc5.f.a(-201);
            }
            if (cursorQuery.moveToNext()) {
                try {
                    this.f363617b = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                } finally {
                    try {
                    } finally {
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused) {
                        }
                    }
                }
            } else {
                this.f363616a = -202;
            }
            System.currentTimeMillis();
            return new sc5.f(this.f363617b, this.f363616a);
        } catch (Throwable unused2) {
            this.f363616a = NetError.ERR_CERT_COMMON_NAME_INVALID;
            return sc5.f.a(NetError.ERR_CERT_COMMON_NAME_INVALID);
        }
    }

    public final boolean b() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Method method = cls.getMethod("get", String.class, String.class);
            method.setAccessible(true);
            return "1".equals((String) method.invoke(cls, "persist.sys.identifierid.supported", "0"));
        } catch (Throwable unused) {
            return false;
        }
    }
}
