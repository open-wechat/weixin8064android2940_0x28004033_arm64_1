package c6;

import android.database.Cursor;

/* loaded from: classes11.dex */
public final class h implements f {

    /* renamed from: a */
    public final e5.q f19721a;

    /* renamed from: b */
    public final e5.b f19722b;

    public h(e5.q qVar) {
        this.f19721a = qVar;
        this.f19722b = new g(this, qVar);
    }

    public Long a(String str) {
        e5.u uVarC = e5.u.c("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            uVarC.bindNull(1);
        } else {
            uVarC.bindString(1, str);
        }
        e5.q qVar = this.f19721a;
        qVar.b();
        Long lValueOf = null;
        Cursor cursorA = g5.b.a(qVar, uVarC, false, null);
        try {
            if (cursorA.moveToFirst() && !cursorA.isNull(0)) {
                lValueOf = Long.valueOf(cursorA.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorA.close();
            uVarC.f();
        }
    }

    public void b(e eVar) {
        e5.q qVar = this.f19721a;
        qVar.b();
        qVar.c();
        try {
            this.f19722b.e(eVar);
            qVar.h();
        } finally {
            qVar.f();
        }
    }
}
