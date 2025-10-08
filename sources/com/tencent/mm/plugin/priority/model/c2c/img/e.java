package com.tencent.mm.plugin.priority.model.c2c.img;

import android.database.Cursor;
import bf3.h;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.database.SQLiteStatement;
import wq4.ub;

/* loaded from: classes7.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final h f144379a;

    /* renamed from: b, reason: collision with root package name */
    public final SQLiteStatement f144380b;

    /* renamed from: c, reason: collision with root package name */
    public final SQLiteStatement f144381c;

    /* renamed from: d, reason: collision with root package name */
    public final SQLiteStatement f144382d;

    /* renamed from: e, reason: collision with root package name */
    public final SQLiteStatement f144383e;

    /* renamed from: f, reason: collision with root package name */
    public final SQLiteStatement f144384f;

    /* renamed from: g, reason: collision with root package name */
    public final SQLiteStatement f144385g;

    /* renamed from: h, reason: collision with root package name */
    public final SQLiteStatement f144386h;

    public e(h hVar) {
        this.f144379a = hVar;
        if (hVar.e(1L, 0L) != 1) {
            if (hVar.g("C2CMsgAutoDownloadRes")) {
                hVar.b("C2CMsgAutoDownloadRes");
            }
            hVar.c(String.format("CREATE TABLE IF NOT EXISTS %s (msgid INTEGER PRIMARY KEY, fromuser TEXT, realuser TEXT, restype INTEGER, createtime INTEGER, reason INTEGER, status INTEGER, downloadtime INTEGER, msgsvrid LONG, imgsize INTEGER, opentime INTEGER, priority FLOAT, prioritytype INTEGER);", "C2CMsgAutoDownloadRes"));
            hVar.c(String.format("CREATE INDEX IF NOT EXISTS %s ON %s(priority, createtime);", "C2CMsgAutoDownloadRes_Priority_CreateTime", "C2CMsgAutoDownloadRes"));
            hVar.i(1L, 1L);
        } else {
            m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgStorage", "Exist Table %s Count %d", "C2CMsgAutoDownloadRes", Integer.valueOf(hVar.f("C2CMsgAutoDownloadRes")));
        }
        this.f144380b = hVar.a(String.format("INSERT OR IGNORE INTO %s (msgid, fromuser, realuser, restype, createtime, reason, status, downloadtime, msgsvrid, imgsize, opentime, priority, prioritytype) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?);", "C2CMsgAutoDownloadRes"));
        this.f144381c = hVar.a(String.format("DELETE FROM %s WHERE msgid = ?", "C2CMsgAutoDownloadRes"));
        this.f144382d = hVar.a(String.format("DELETE FROM %s WHERE fromuser = ?;", "C2CMsgAutoDownloadRes"));
        this.f144383e = hVar.a(String.format("UPDATE %s SET status = ? WHERE msgid = ?", "C2CMsgAutoDownloadRes"));
        this.f144384f = hVar.a(String.format("UPDATE %s SET reason = reason | ?, status = ? WHERE msgid = ?", "C2CMsgAutoDownloadRes"));
        this.f144385g = hVar.a(String.format("UPDATE %s SET downloadtime = ?, status = ?, imgsize = ? WHERE msgid = ? AND downloadtime = 0", "C2CMsgAutoDownloadRes"));
        this.f144386h = hVar.a(String.format("UPDATE %s SET opentime = ? WHERE msgid = ?", "C2CMsgAutoDownloadRes"));
    }

    public final ub a(Cursor cursor) {
        ub ubVar = new ub();
        ubVar.f411451d = cursor.getLong(0);
        ubVar.f411452e = cursor.getString(1);
        ubVar.f411453f = cursor.getString(2);
        ubVar.f411454g = cursor.getInt(3);
        ubVar.f411455h = cursor.getLong(4);
        ubVar.f411456i = cursor.getInt(5);
        ubVar.f411457m = cursor.getInt(6);
        ubVar.f411458n = cursor.getLong(7);
        ubVar.f411459o = cursor.getLong(8);
        ubVar.f411460p = cursor.getInt(9);
        ubVar.f411461q = cursor.getLong(10);
        ubVar.f411462r = cursor.getFloat(11);
        ubVar.f411463s = cursor.getInt(12);
        return ubVar;
    }

    public ub b(int i16, float f16) {
        long jCurrentTimeMillis = System.currentTimeMillis() - 432000000;
        Cursor cursorH = this.f144379a.h(String.format("SELECT * FROM %s Img, %s Chat WHERE Chat.rank <= ? AND Chat.totallsp > ? AND Chat.chat = Img.fromuser AND createtime > ? AND Img.status = ? ORDER BY Img.createtime DESC LIMIT 1;", "C2CMsgAutoDownloadRes", "C2CChatUsageResult"), new String[]{String.valueOf(i16), String.valueOf(f16), String.valueOf(jCurrentTimeMillis), String.valueOf(1)});
        try {
            if (cursorH.moveToNext()) {
                return a(cursorH);
            }
            cursorH.close();
            return null;
        } finally {
            cursorH.close();
        }
    }

    public ub c(long j16) {
        Cursor cursorH = this.f144379a.h(String.format("SELECT * FROM %s WHERE msgid = ?;", "C2CMsgAutoDownloadRes"), new String[]{String.valueOf(j16)});
        try {
            if (cursorH.moveToNext()) {
                return a(cursorH);
            }
            cursorH.close();
            return null;
        } finally {
            cursorH.close();
        }
    }

    public ub d(int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis() - 432000000;
        Cursor cursorH = this.f144379a.h(String.format("SELECT * FROM %s WHERE status = ? AND (reason & ?) > 0 AND createtime > ? ORDER BY createtime DESC LIMIT 1;", "C2CMsgAutoDownloadRes"), new String[]{String.valueOf(1), String.valueOf(i16), String.valueOf(jCurrentTimeMillis)});
        try {
            if (cursorH.moveToNext()) {
                return a(cursorH);
            }
            cursorH.close();
            return null;
        } finally {
            cursorH.close();
        }
    }

    public boolean e(long j16) {
        Cursor cursorH = this.f144379a.h(String.format("SELECT 1 FROM %s WHERE msgid = ?", "C2CMsgAutoDownloadRes"), new String[]{String.valueOf(j16)});
        try {
            return cursorH.moveToNext();
        } finally {
            cursorH.close();
        }
    }

    public void f(long j16, int i16) {
        SQLiteStatement sQLiteStatement = this.f144383e;
        sQLiteStatement.bindLong(1, i16);
        sQLiteStatement.bindLong(2, j16);
        m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgStorage", "updateStatus %d res %d %d", Integer.valueOf(sQLiteStatement.executeUpdateDelete()), Long.valueOf(j16), Integer.valueOf(i16));
    }

    public void g(long j16, int i16, int i17) {
        SQLiteStatement sQLiteStatement = this.f144384f;
        sQLiteStatement.bindLong(1, i16);
        sQLiteStatement.bindLong(2, i17);
        sQLiteStatement.bindLong(3, j16);
        m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgStorage", "updateStatusAndReason %d res %d %d %d", Integer.valueOf(sQLiteStatement.executeUpdateDelete()), Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17));
    }
}
