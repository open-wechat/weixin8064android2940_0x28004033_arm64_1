package q11;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import gl.f9;
import ht4.i0;
import ht4.l0;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public final class d extends gc1.e {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f332181f = {l0.getCreateSQLs(c.Z, "PredownloadCmdGetCodePersistentInfo2"), "DROP TABLE IF EXISTS PredownloadCmdGetCodePersistentInfo"};

    /* renamed from: e, reason: collision with root package name */
    public final i0 f332182e;

    public d(i0 i0Var) {
        super(i0Var, c.Z, "PredownloadCmdGetCodePersistentInfo2", f9.A);
        this.f332182e = i0Var;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public boolean insert(c cVar) {
        boolean zInsert = super.insert(cVar);
        m2.j("MicroMsg.Appbrand.Predownload.CmdGetCodePersistentStorage", "insert(%b) %s", Boolean.valueOf(zInsert), cVar);
        return zInsert;
    }

    public final List O0(String str, String... strArr) {
        Cursor cursorL = this.f332182e.l("PredownloadCmdGetCodePersistentInfo2", null, str, strArr, null, null, null);
        if (cursorL == null || cursorL.isClosed()) {
            return Collections.emptyList();
        }
        LinkedList linkedList = new LinkedList();
        if (cursorL.moveToFirst()) {
            do {
                c cVar = new c();
                cVar.convertFrom(cursorL);
                linkedList.add(cVar);
            } while (cursorL.moveToNext());
        }
        cursorL.close();
        return linkedList;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public boolean update(c cVar, String... strArr) {
        boolean zUpdate = super.update(cVar, strArr);
        m2.j("MicroMsg.Appbrand.Predownload.CmdGetCodePersistentStorage", "update(%b) %s", Boolean.valueOf(zUpdate), cVar);
        return zUpdate;
    }

    @Override // ht4.l0
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public boolean delete(c cVar, String... strArr) {
        boolean zDelete = super.delete(cVar, strArr);
        m2.j("MicroMsg.Appbrand.Predownload.CmdGetCodePersistentStorage", "delete(%b) %s", Boolean.valueOf(zDelete), cVar);
        return zDelete;
    }
}
