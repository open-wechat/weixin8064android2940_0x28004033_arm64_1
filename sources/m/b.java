package m;

import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import hb5.j;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Map f301579a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final n.a f301580b = new n.a(j.f260489a);

    public void a() {
        ((ConcurrentHashMap) this.f301579a).clear();
        if (j.f260490b.f260482p) {
            n.a aVar = this.f301580b;
            aVar.getClass();
            synchronized (n.a.f307870e) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabaseA = aVar.a();
                        try {
                            sQLiteDatabaseA.beginTransaction();
                            sQLiteDatabaseA.delete("lookupDB", null, null);
                            sQLiteDatabaseA.setTransactionSuccessful();
                            try {
                                sQLiteDatabaseA.endTransaction();
                            } catch (Exception e16) {
                                g.b.c("db end transaction error " + e16, new Object[0]);
                            }
                        } catch (Exception e17) {
                            e = e17;
                            sQLiteDatabase = sQLiteDatabaseA;
                            g.b.c("clear cache fail" + e, new Object[0]);
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Exception e18) {
                                    g.b.c("db end transaction error " + e18, new Object[0]);
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            sQLiteDatabase = sQLiteDatabaseA;
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Exception e19) {
                                    g.b.c("db end transaction error " + e19, new Object[0]);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Exception e26) {
                    e = e26;
                }
            }
        }
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("hostname".concat(" can not be empty"));
        }
        ((ConcurrentHashMap) this.f301579a).remove(str);
        if (j.f260490b.f260482p) {
            n.a aVar = this.f301580b;
            aVar.getClass();
            aVar.b(new String[]{str});
        }
    }
}
