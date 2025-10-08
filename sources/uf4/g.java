package uf4;

import android.database.Cursor;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import rf4.j1;

/* loaded from: classes6.dex */
public class g extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f372646e = {l0.getCreateSQLs(j1.f345048x, "WalletKindInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f372647d;

    public g(i0 i0Var) {
        super(i0Var, j1.f345048x, "WalletKindInfo", null);
        this.f372647d = i0Var;
    }

    public ArrayList x0() {
        ArrayList arrayList = null;
        Cursor cursorA = this.f372647d.a("select * from WalletKindInfo", null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            ArrayList arrayList2 = new ArrayList();
            do {
                j1 j1Var = new j1();
                j1Var.convertFrom(cursorA);
                arrayList2.add(j1Var);
            } while (cursorA.moveToNext());
            arrayList = arrayList2;
        }
        cursorA.close();
        return arrayList;
    }
}
