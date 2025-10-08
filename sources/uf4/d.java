package uf4;

import android.database.Cursor;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import ht4.e0;
import ht4.f0;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class d extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f372639f = {l0.getCreateSQLs(Bankcard.f169543t3, "WalletBankcard")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f372640d;

    /* renamed from: e, reason: collision with root package name */
    public final List f372641e;

    public d(i0 i0Var) {
        super(i0Var, Bankcard.f169543t3, "WalletBankcard", null);
        this.f372641e = new LinkedList();
        this.f372640d = i0Var;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public boolean insert(Bankcard bankcard) {
        if (!super.insert(bankcard)) {
            return false;
        }
        Iterator it = this.f372641e.iterator();
        if (!it.hasNext()) {
            return true;
        }
        s.e.a(it.next());
        throw null;
    }

    public boolean O0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            super.insert((Bankcard) it.next());
        }
        Iterator it5 = this.f372641e.iterator();
        if (!it5.hasNext()) {
            return true;
        }
        s.e.a(it5.next());
        throw null;
    }

    @Override // ht4.l0
    public boolean delete(f0 f0Var, String[] strArr) {
        if (!super.delete((Bankcard) f0Var, strArr)) {
            return false;
        }
        Iterator it = this.f372641e.iterator();
        if (!it.hasNext()) {
            return true;
        }
        s.e.a(it.next());
        throw null;
    }

    @Override // ht4.l0, ht4.g0
    public boolean update(f0 f0Var, String[] strArr) {
        if (!super.update((Bankcard) f0Var, strArr)) {
            return false;
        }
        Iterator it = this.f372641e.iterator();
        if (!it.hasNext()) {
            return true;
        }
        s.e.a(it.next());
        throw null;
    }

    public ArrayList x0() {
        e0 e0Var = Bankcard.f169543t3;
        ArrayList arrayList = null;
        Cursor cursorA = this.f372640d.a("select * from WalletBankcard where cardType <= 7 OR cardType & 128 != 0", null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            ArrayList arrayList2 = new ArrayList();
            do {
                Bankcard bankcard = new Bankcard();
                bankcard.convertFrom(cursorA);
                arrayList2.add(bankcard);
            } while (cursorA.moveToNext());
            arrayList = arrayList2;
        }
        cursorA.close();
        return arrayList;
    }
}
