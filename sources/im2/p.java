package im2;

import android.database.Cursor;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import dz0.w6;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;

/* loaded from: classes2.dex */
public final class p implements n {
    @Override // im2.n
    public List a() {
        int i16;
        ArrayList arrayList = new ArrayList();
        q.c(q.f271016a, j1.u().d().m(y2.USERINFO_FINDER_OPEN_UPLOAD_DRAFT_STRING_SYNC, "").toString(), arrayList);
        dl2.m mVarWc = ((w6) bv4.n0.c(w6.class)).Wc();
        mVarWc.getClass();
        ArrayList<e30> arrayList2 = new ArrayList();
        Cursor cursorA = mVarWc.f214855i.a("SELECT * FROM FinderDraftItem  WHERE " + mVarWc.f214851e + " ORDER BY " + mVarWc.f214850d + ".localId DESC", null, 2);
        while (cursorA.moveToNext()) {
            e30 e30Var = new e30();
            e30Var.convertFrom(cursorA);
            arrayList2.add(e30Var);
        }
        cursorA.close();
        for (e30 e30Var2 : arrayList2) {
            if (!x8.K0(e30Var2.field_postIntent) && ((i16 = e30Var2.field_objectType) == 1 || i16 == 0)) {
                q qVar = q.f271016a;
                String field_postIntent = e30Var2.field_postIntent;
                kotlin.jvm.internal.o.f(field_postIntent, "field_postIntent");
                q.c(qVar, field_postIntent, arrayList);
            }
            q.b(q.f271016a, e30Var2.y0(), arrayList);
        }
        return arrayList;
    }

    @Override // im2.n
    public String name() {
        return "draftFileClaimer";
    }
}
