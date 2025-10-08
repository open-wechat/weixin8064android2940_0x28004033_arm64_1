package uf4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.f0;
import ht4.i0;
import ht4.l0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rf4.v1;

/* loaded from: classes10.dex */
public class z extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f372713f = {l0.getCreateSQLs(v1.L1, "WalletUserInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f372714d;

    /* renamed from: e, reason: collision with root package name */
    public final List f372715e;

    public z(i0 i0Var) {
        super(i0Var, v1.L1, "WalletUserInfo", null);
        this.f372715e = new LinkedList();
        m2.j("MicroMsg.WalletUserInfoStorage", "already call constructor.", null);
        this.f372714d = i0Var;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public boolean insert(v1 v1Var) {
        if (!super.insert(v1Var)) {
            return false;
        }
        Iterator it = this.f372715e.iterator();
        if (!it.hasNext()) {
            return true;
        }
        s.e.a(it.next());
        throw null;
    }

    @Override // ht4.l0
    public boolean delete(f0 f0Var, String[] strArr) {
        if (!super.delete((v1) f0Var, strArr)) {
            return false;
        }
        Iterator it = this.f372715e.iterator();
        if (!it.hasNext()) {
            return true;
        }
        s.e.a(it.next());
        throw null;
    }

    @Override // ht4.l0, ht4.g0
    public boolean update(f0 f0Var, String[] strArr) {
        if (!super.update((v1) f0Var, strArr)) {
            return false;
        }
        Iterator it = this.f372715e.iterator();
        if (!it.hasNext()) {
            return true;
        }
        s.e.a(it.next());
        throw null;
    }

    public v1 x0() {
        v1 v1Var = new v1();
        Cursor cursorA = this.f372714d.a("select * from WalletUserInfo", null, 2);
        v1Var.field_is_reg = -1;
        if (cursorA == null) {
            return v1Var;
        }
        if (cursorA.moveToNext()) {
            v1Var.convertFrom(cursorA);
        }
        cursorA.close();
        return v1Var;
    }
}
