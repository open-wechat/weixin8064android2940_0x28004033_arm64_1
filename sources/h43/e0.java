package h43;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteDirectCursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import rg0.j1;

/* loaded from: classes7.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f259002d = new e0();

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int i16 = f0.f259004a;
        if (r4.G().getBoolean("masssend_image_migration_done_" + f0.f259004a, false) || !f0.b()) {
            return;
        }
        m2.j("MicroMsg.MigrateMassSendImage", "Begin migration", null);
        String strB = q7.b("image");
        String strB2 = q7.b("MassSendImg");
        Cursor cursorRawQueryWithFactory = j1.u().f345459f.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT filename, thumbfilename FROM massendinfo WHERE msgtype = 3", null, "massendinfo");
        int i17 = 0;
        while (true) {
            try {
                boolean z16 = true;
                if (!cursorRawQueryWithFactory.moveToNext()) {
                    ai5.b.a(cursorRawQueryWithFactory, null);
                    r4.G().C("masssend_image_migration_done_" + f0.f259004a, true);
                    m2.j("MicroMsg.MigrateMassSendImage", "Done migration: " + i17 + " files", null);
                    ql3.f.INSTANCE.c(21019, 0, Integer.valueOf(i17), 65812);
                    return;
                }
                String string = cursorRawQueryWithFactory.getString(0);
                String string2 = cursorRawQueryWithFactory.getString(1);
                if (!(string == null || string.length() == 0)) {
                    if (w6.y(strB + '/' + string, strB2 + '/' + string, false)) {
                        i17++;
                    }
                }
                if (string2 != null && string2.length() != 0) {
                    z16 = false;
                }
                if (!z16 && !kotlin.jvm.internal.o.b(string2, string)) {
                    if (w6.y(strB + '/' + string2, strB2 + '/' + string2, false)) {
                        i17++;
                    }
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    ai5.b.a(cursorRawQueryWithFactory, th6);
                    throw th7;
                }
            }
        }
    }
}
