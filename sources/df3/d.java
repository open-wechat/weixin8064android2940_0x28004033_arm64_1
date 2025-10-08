package df3;

import bf3.h;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.database.SQLiteStatement;

/* loaded from: classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final h f210933a;

    /* renamed from: b, reason: collision with root package name */
    public final SQLiteStatement f210934b;

    /* renamed from: c, reason: collision with root package name */
    public final SQLiteStatement f210935c;

    /* renamed from: d, reason: collision with root package name */
    public final SQLiteStatement f210936d;

    /* renamed from: e, reason: collision with root package name */
    public final SQLiteStatement f210937e;

    public d(h hVar) {
        this.f210933a = hVar;
        if (hVar.e(49L, 0L) != 5) {
            if (hVar.g("C2CChatUsage")) {
                hVar.b("C2CChatUsage");
            }
            hVar.c(String.format("CREATE TABLE IF NOT EXISTS %s (chat TEXT, date INTEGER, chattype INTEGER DEFAULT 0, opencount INTEGER DEFAULT 0, sendmsgcount INTEGER DEFAULT 0, staytime INTEGER DEFAULT 0, consumemsgcount INTEGER DEFAULT 0, PRIMARY KEY(chat, date));", "C2CChatUsage"));
            hVar.i(49L, 5L);
        } else {
            m2.j("MicroMsg.Priority.C2CChatUsageStorage", "Exist Table %s Count %d", "C2CChatUsage", Integer.valueOf(hVar.f("C2CChatUsage")));
        }
        this.f210934b = hVar.a(String.format("INSERT OR IGNORE INTO %s (chat, date, chattype) VALUES (?,?,?)", "C2CChatUsage"));
        this.f210935c = hVar.a(String.format("UPDATE %s SET opencount = opencount + 1, staytime = staytime + ? WHERE chat = ? AND date = ?", "C2CChatUsage"));
        this.f210936d = hVar.a(String.format("UPDATE %s SET sendmsgcount = sendmsgcount + 1 WHERE chat = ? AND date = ?", "C2CChatUsage"));
        this.f210937e = hVar.a(String.format("UPDATE %s SET consumemsgcount = consumemsgcount + 1 WHERE chat = ? AND date = ?", "C2CChatUsage"));
    }

    public boolean a(String str, long j16, long j17) {
        SQLiteStatement sQLiteStatement = this.f210934b;
        sQLiteStatement.bindString(1, str);
        sQLiteStatement.bindLong(2, j16);
        sQLiteStatement.bindLong(3, j17);
        return sQLiteStatement.executeInsert() >= 0;
    }
}
