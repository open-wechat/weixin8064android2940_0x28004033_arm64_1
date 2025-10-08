package c6;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class k0 implements i0 {

    /* renamed from: a */
    public final e5.q f19727a;

    /* renamed from: b */
    public final e5.b f19728b;

    public k0(e5.q qVar) {
        this.f19727a = qVar;
        this.f19728b = new j0(this, qVar);
    }

    public List a(String str) {
        e5.u uVarC = e5.u.c("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            uVarC.bindNull(1);
        } else {
            uVarC.bindString(1, str);
        }
        e5.q qVar = this.f19727a;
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
}
