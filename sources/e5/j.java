package e5;

import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes11.dex */
public class j {

    /* renamed from: j */
    public static final String[] f218585j = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: b */
    public final String[] f218587b;

    /* renamed from: c */
    public final q f218588c;

    /* renamed from: f */
    public volatile i5.i f218591f;

    /* renamed from: g */
    public final g f218592g;

    /* renamed from: d */
    public final AtomicBoolean f218589d = new AtomicBoolean(false);

    /* renamed from: e */
    public volatile boolean f218590e = false;

    /* renamed from: h */
    public final n0.h f218593h = new n0.h();

    /* renamed from: i */
    public final Runnable f218594i = new f(this);

    /* renamed from: a */
    public final HashMap f218586a = new HashMap();

    public j(q qVar, Map map, Map map2, String... strArr) {
        this.f218588c = qVar;
        this.f218592g = new g(strArr.length);
        Collections.newSetFromMap(new IdentityHashMap());
        int length = strArr.length;
        this.f218587b = new String[length];
        for (int i16 = 0; i16 < length; i16++) {
            String str = strArr[i16];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.f218586a.put(lowerCase, Integer.valueOf(i16));
            String str2 = (String) map.get(strArr[i16]);
            if (str2 != null) {
                this.f218587b[i16] = str2.toLowerCase(locale);
            } else {
                this.f218587b[i16] = lowerCase;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = str3.toLowerCase(locale2);
            if (this.f218586a.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                HashMap map3 = this.f218586a;
                map3.put(lowerCase3, map3.get(lowerCase2));
            }
        }
    }

    public boolean a() {
        i5.b bVar = this.f218588c.f218613a;
        if (!(bVar != null && ((j5.c) bVar).f276855d.isOpen())) {
            return false;
        }
        if (!this.f218590e) {
            this.f218588c.f218615c.R();
        }
        return this.f218590e;
    }

    public final void b(i5.b bVar, int i16) throws SQLException {
        j5.c cVar = (j5.c) bVar;
        cVar.c("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i16 + ", 0)");
        String str = this.f218587b[i16];
        StringBuilder sb6 = new StringBuilder();
        String[] strArr = f218585j;
        for (int i17 = 0; i17 < 3; i17++) {
            String str2 = strArr[i17];
            sb6.setLength(0);
            sb6.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            sb6.append("`");
            sb6.append("room_table_modification_trigger_");
            sb6.append(str);
            sb6.append("_");
            sb6.append(str2);
            sb6.append("`");
            sb6.append(" AFTER ");
            sb6.append(str2);
            sb6.append(" ON `");
            sb6.append(str);
            sb6.append("` BEGIN UPDATE ");
            sb6.append("room_table_modification_log");
            sb6.append(" SET ");
            sb6.append("invalidated");
            sb6.append(" = 1");
            sb6.append(" WHERE ");
            sb6.append("table_id");
            sb6.append(" = ");
            sb6.append(i16);
            sb6.append(" AND ");
            sb6.append("invalidated");
            sb6.append(" = 0");
            sb6.append("; END");
            cVar.c(sb6.toString());
        }
    }

    public void c(i5.b bVar) {
        j5.c cVar = (j5.c) bVar;
        if (cVar.f276855d.inTransaction()) {
            return;
        }
        while (true) {
            try {
                ReentrantReadWriteLock.ReadLock lock = this.f218588c.f218620h.readLock();
                lock.lock();
                try {
                    int[] iArrA = this.f218592g.a();
                    if (iArrA == null) {
                        return;
                    }
                    int length = iArrA.length;
                    cVar.a();
                    for (int i16 = 0; i16 < length; i16++) {
                        try {
                            int i17 = iArrA[i16];
                            if (i17 == 1) {
                                b(cVar, i16);
                            } else if (i17 == 2) {
                                String str = this.f218587b[i16];
                                StringBuilder sb6 = new StringBuilder();
                                String[] strArr = f218585j;
                                for (int i18 = 0; i18 < 3; i18++) {
                                    String str2 = strArr[i18];
                                    sb6.setLength(0);
                                    sb6.append("DROP TRIGGER IF EXISTS ");
                                    sb6.append("`");
                                    sb6.append("room_table_modification_trigger_");
                                    sb6.append(str);
                                    sb6.append("_");
                                    sb6.append(str2);
                                    sb6.append("`");
                                    cVar.c(sb6.toString());
                                }
                            }
                        } catch (Throwable th6) {
                            cVar.b();
                            throw th6;
                        }
                    }
                    cVar.j();
                    cVar.b();
                    g gVar = this.f218592g;
                    synchronized (gVar) {
                        gVar.f218584e = false;
                    }
                } finally {
                    lock.unlock();
                }
            } catch (SQLiteException | IllegalStateException unused) {
                return;
            }
        }
    }
}
