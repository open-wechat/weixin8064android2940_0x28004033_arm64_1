package df3;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.wcdb.database.SQLiteStatement;
import nt0.b2;
import r53.i3;
import rg0.j1;
import we3.n;

/* loaded from: classes7.dex */
public class a extends kf3.a {

    /* renamed from: d */
    public final String f210927d;

    /* renamed from: e */
    public final int f210928e;

    /* renamed from: f */
    public final long f210929f;

    /* renamed from: g */
    public int f210930g;

    /* renamed from: h */
    public final int f210931h;

    public a(b bVar, String str, int i16) {
        this.f210927d = str;
        this.f210928e = i16;
    }

    @Override // kf3.a
    public String a() {
        return String.format("Priority.UpdateTask[%s][%d][%d][%d][%d]", this.f210927d, Integer.valueOf(this.f210928e), Long.valueOf(this.f210929f), Integer.valueOf(this.f210930g), Integer.valueOf(this.f210931h));
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f210927d;
        boolean z16 = false;
        if (!x8.K0(str) && !str.endsWith("@stranger") && !str.endsWith("@qqim") && !str.endsWith("@app") && !str.startsWith("fake_") && !b2.E(str)) {
            z16 = true;
        }
        if (!z16) {
            m2.j("MicroMsg.Priority.C2CChatUsageLogic", "filterByUsername %s", str);
            return;
        }
        if (((u1) ((i3) j1.s(i3.class))).fa().n(str, true).x2()) {
            m2.j("MicroMsg.Priority.C2CChatUsageLogic", "Hidden %s", str);
            return;
        }
        if (d3.E4(str)) {
            this.f210930g = 2;
        } else {
            this.f210930g = 3;
        }
        int i16 = this.f210928e;
        if (i16 == 0) {
            n nVar = (n) n0.c(n.class);
            nVar.requireAccountInitialized();
            d dVar = nVar.f391482s;
            String str2 = this.f210927d;
            long j16 = this.f210930g;
            dVar.getClass();
            long jA = ye3.a.a();
            boolean zA = dVar.a(str2, jA, j16);
            SQLiteStatement sQLiteStatement = dVar.f210935c;
            sQLiteStatement.bindLong(1, this.f210929f);
            sQLiteStatement.bindString(2, str2);
            sQLiteStatement.bindLong(3, jA);
            m2.j("MicroMsg.Priority.C2CChatUsageStorage", "updateOpen chat %s insert %b update %b", str2, Boolean.valueOf(zA), Integer.valueOf(sQLiteStatement.executeUpdateDelete()));
            return;
        }
        if (i16 == 1) {
            n nVar2 = (n) n0.c(n.class);
            nVar2.requireAccountInitialized();
            d dVar2 = nVar2.f391482s;
            String str3 = this.f210927d;
            long j17 = this.f210930g;
            dVar2.getClass();
            long jA2 = ye3.a.a();
            boolean zA2 = dVar2.a(str3, jA2, j17);
            SQLiteStatement sQLiteStatement2 = dVar2.f210936d;
            sQLiteStatement2.bindString(1, str3);
            sQLiteStatement2.bindLong(2, jA2);
            m2.j("MicroMsg.Priority.C2CChatUsageStorage", "%s chat %s insert %b update %b", "updateSendMsg", str3, Boolean.valueOf(zA2), Integer.valueOf(sQLiteStatement2.executeUpdateDelete()));
            return;
        }
        if (i16 != 2) {
            if (i16 != 3) {
                return;
            }
            n nVar3 = (n) n0.c(n.class);
            nVar3.requireAccountInitialized();
            nVar3.f391482s.a(this.f210927d, ye3.a.a(), this.f210930g);
            return;
        }
        n nVar4 = (n) n0.c(n.class);
        nVar4.requireAccountInitialized();
        d dVar3 = nVar4.f391482s;
        long j18 = this.f210930g;
        dVar3.getClass();
        dVar3.f210933a.d(String.format("UPDATE %s SET consumemsgcount = consumemsgcount + ? WHERE chat = ? AND date = ?", "C2CChatUsage"), new String[]{String.valueOf(this.f210931h), str, String.valueOf(j18)});
    }

    public a(b bVar, String str, int i16, int i17) {
        this.f210927d = str;
        this.f210928e = i16;
        this.f210931h = i17;
    }

    public a(b bVar, String str, int i16, long j16) {
        this.f210927d = str;
        this.f210928e = i16;
        this.f210931h = this.f210931h;
        this.f210929f = j16;
    }
}
