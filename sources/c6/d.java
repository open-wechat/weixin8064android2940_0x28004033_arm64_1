package c6;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class d implements b {

    /* renamed from: a */
    public final e5.q f19708a;

    /* renamed from: b */
    public final e5.b f19709b;

    public d(e5.q qVar) {
        this.f19708a = qVar;
        this.f19709b = new c(this, qVar);
    }

    public List a(String str) {
        e5.u uVarC = e5.u.c("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            uVarC.bindNull(1);
        } else {
            uVarC.bindString(1, str);
        }
        e5.q qVar = this.f19708a;
        qVar.b();
        Cursor cursorA = g5.b.a(qVar, uVarC, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(cursorA.getString(0));
            }
            return arrayList;
        } finally {
            cursorA.close();
            uVarC.f();
        }
    }

    public boolean b(String str) {
        e5.u uVarC = e5.u.c("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            uVarC.bindNull(1);
        } else {
            uVarC.bindString(1, str);
        }
        e5.q qVar = this.f19708a;
        qVar.b();
        boolean z16 = false;
        Cursor cursorA = g5.b.a(qVar, uVarC, false, null);
        try {
            if (cursorA.moveToFirst()) {
                z16 = cursorA.getInt(0) != 0;
            }
            return z16;
        } finally {
            cursorA.close();
            uVarC.f();
        }
    }
}
