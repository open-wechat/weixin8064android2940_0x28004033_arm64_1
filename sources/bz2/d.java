package bz2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import xu4.a0;

/* loaded from: classes10.dex */
public class d extends l0 {

    /* renamed from: e */
    public static final String[] f18726e = {l0.getCreateSQLs(c.f18724u, "IPCallAddressItem")};

    /* renamed from: f */
    public static final String[] f18727f = {"*", "rowid"};

    /* renamed from: d */
    public final i0 f18728d;

    public d(i0 i0Var) {
        super(i0Var, c.f18724u, "IPCallAddressItem", null);
        this.f18728d = i0Var;
    }

    public ArrayList G0() {
        Cursor cursorK = this.f18728d.k("IPCallAddressItem", f18727f, null, null, null, null, null, 2);
        try {
            if (cursorK != null) {
                if (cursorK.moveToFirst()) {
                    ArrayList arrayList = new ArrayList();
                    do {
                        c cVar = new c();
                        cVar.convertFrom(cursorK);
                        arrayList.add(cVar);
                    } while (cursorK.moveToNext());
                    return arrayList;
                }
            }
            if (cursorK != null) {
            }
            return null;
        } catch (Exception e16) {
            m2.e("MicroMsg.IPCallAddressStorage", "getAllAddress, error: %s", e16.getMessage());
            return null;
        } finally {
            cursorK.close();
        }
    }

    public c O0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        Cursor cursorK = this.f18728d.k("IPCallAddressItem", f18727f, "contactId=?", new String[]{str}, null, null, null, 2);
        try {
            try {
                if (cursorK.moveToFirst()) {
                    c cVar = new c();
                    cVar.convertFrom(cursorK);
                    cursorK.close();
                    return cVar;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.IPCallAddressStorage", "getByContactId error: %s", e16.getMessage());
                if (cursorK != null) {
                }
            }
            cursorK.close();
            return null;
        } catch (Throwable th6) {
            if (cursorK != null) {
                cursorK.close();
            }
            throw th6;
        }
    }

    public c R0(long j16) {
        Cursor cursorK = this.f18728d.k("IPCallAddressItem", f18727f, "rowid=?", new String[]{j16 + ""}, null, null, null, 2);
        try {
            try {
                if (cursorK.moveToFirst()) {
                    c cVar = new c();
                    cVar.convertFrom(cursorK);
                    cursorK.close();
                    return cVar;
                }
            } catch (Exception e16) {
                e16.getMessage();
                if (cursorK == null) {
                    return null;
                }
            }
            cursorK.close();
            return null;
        } catch (Throwable th6) {
            if (cursorK != null) {
                cursorK.close();
            }
            throw th6;
        }
    }

    public c S0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        Cursor cursorK = this.f18728d.k("IPCallAddressItem", f18727f, "systemAddressBookUsername=?", new String[]{str}, null, null, null, 2);
        try {
            try {
                if (cursorK.moveToFirst()) {
                    c cVar = new c();
                    cVar.convertFrom(cursorK);
                    cursorK.close();
                    return cVar;
                }
            } catch (Exception e16) {
                e16.getMessage();
                if (cursorK != null) {
                }
            }
            cursorK.close();
            return null;
        } catch (Throwable th6) {
            if (cursorK != null) {
                cursorK.close();
            }
            throw th6;
        }
    }

    public Cursor d1(String str) {
        return this.f18728d.l("IPCallAddressItem", f18727f, "systemAddressBookUsername LIKE ? or sortKey LIKE ?", new String[]{"%" + str + "%", "%" + str + "%"}, null, null, "upper(sortKey) asc");
    }

    public void x0(long j16) {
        i0 i0Var = this.f18728d;
        if (!(i0Var instanceof a0) || j16 == -1) {
            return;
        }
        ((a0) i0Var).h(j16);
    }
}
