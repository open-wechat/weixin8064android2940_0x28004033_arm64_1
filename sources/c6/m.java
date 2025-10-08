package c6;

import android.database.Cursor;

/* loaded from: classes11.dex */
public final class m implements j {

    /* renamed from: a, reason: collision with root package name */
    public final e5.q f19729a;

    /* renamed from: b, reason: collision with root package name */
    public final e5.b f19730b;

    /* renamed from: c, reason: collision with root package name */
    public final e5.w f19731c;

    public m(e5.q qVar) {
        this.f19729a = qVar;
        this.f19730b = new k(this, qVar);
        this.f19731c = new l(this, qVar);
    }

    public i a(String str) {
        e5.u uVarC = e5.u.c("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            uVarC.bindNull(1);
        } else {
            uVarC.bindString(1, str);
        }
        e5.q qVar = this.f19729a;
        qVar.b();
        Cursor cursorA = g5.b.a(qVar, uVarC, false, null);
        try {
            return cursorA.moveToFirst() ? new i(cursorA.getString(g5.a.a(cursorA, "work_spec_id")), cursorA.getInt(g5.a.a(cursorA, "system_id"))) : null;
        } finally {
            cursorA.close();
            uVarC.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(String str) {
        e5.q qVar = this.f19729a;
        qVar.b();
        e5.w wVar = this.f19731c;
        i5.i iVarA = wVar.a();
        if (str == null) {
            ((j5.h) iVarA).bindNull(1);
        } else {
            ((j5.h) iVarA).bindString(1, str);
        }
        qVar.c();
        try {
            j5.i iVar = (j5.i) iVarA;
            iVar.a();
            qVar.h();
            qVar.f();
            wVar.c(iVar);
        } catch (Throwable th6) {
            qVar.f();
            wVar.c(iVarA);
            throw th6;
        }
    }
}
