package df3;

import android.database.Cursor;
import bf3.h;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.lw;

/* loaded from: classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final h f210932a;

    public c(h hVar) {
        this.f210932a = hVar;
        if (hVar.e(65L, 0L) == 7) {
            m2.j("MicroMsg.Priority.C2CChatUsageResultStorage", "Exist Table %s Count %d", "C2CChatUsageResult", Integer.valueOf(hVar.f("C2CChatUsageResult")));
            return;
        }
        if (hVar.g("C2CChatUsageResult")) {
            hVar.b("C2CChatUsageResult");
        }
        hVar.c(String.format("CREATE TABLE IF NOT EXISTS %s (chat TEXT, openrmf DOUBLE DEFAULT 0, staytimedev DOUBLE DEFAULT 0,sendmsgrmf DOUBLE DEFAULT 0, consumemsgrmf DOUBLE DEFAULT 0, totallsp DOUBLE DEFAULT 0, rank INTEGER DEFAULT -1, PRIMARY KEY(chat));", "C2CChatUsageResult"));
        hVar.i(65L, 7L);
    }

    public final lw a(Cursor cursor) {
        lw lwVar = new lw();
        lwVar.f404468d = cursor.getString(0);
        lwVar.f404469e = cursor.getDouble(1);
        lwVar.f404470f = cursor.getDouble(2);
        lwVar.f404471g = cursor.getDouble(3);
        lwVar.f404472h = cursor.getDouble(4);
        lwVar.f404473i = cursor.getDouble(5);
        lwVar.f404474m = cursor.getInt(6);
        return lwVar;
    }

    public lw b(String str) {
        Cursor cursorH = this.f210932a.h(String.format("SELECT * FROM %s WHERE chat = ?", "C2CChatUsageResult"), new String[]{str});
        try {
            if (!cursorH.moveToNext()) {
                cursorH.close();
                return null;
            }
            lw lwVarA = a(cursorH);
            cursorH.close();
            return lwVarA;
        } catch (Throwable th6) {
            if (cursorH != null) {
                cursorH.close();
            }
            throw th6;
        }
    }
}
