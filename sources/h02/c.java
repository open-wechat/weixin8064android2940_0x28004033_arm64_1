package h02;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.List;
import vz1.m3;
import vz1.y1;
import wq4.dl0;

/* loaded from: classes6.dex */
public class c extends l0 implements m3 {

    /* renamed from: d, reason: collision with root package name */
    public final i0 f257222d;

    public c(i0 i0Var) {
        super(i0Var, y1.f387479v, "FavEditInfo", null);
        this.f257222d = i0Var;
        i0Var.i("FavEditInfo", "CREATE INDEX IF NOT EXISTS IndexLocalId_Type ON FavEditInfo(localId,type);");
    }

    @Override // vz1.m3
    public /* bridge */ /* synthetic */ boolean A9(y1 y1Var) {
        return super.insert(y1Var);
    }

    @Override // vz1.m3
    public void F0(long j16, int i16) {
        this.f257222d.delete("FavEditInfo", "localId=? and type=?", new String[]{String.valueOf(j16), String.valueOf(i16)});
    }

    @Override // vz1.m3
    public /* bridge */ /* synthetic */ boolean N3(y1 y1Var, String[] strArr) {
        return super.update(y1Var, strArr);
    }

    @Override // vz1.m3
    public List R2() {
        i0 i0Var = this.f257222d;
        Cursor cursorA = i0Var.a("select count(*) from FavEditInfo", null, 2);
        if (cursorA == null) {
            m2.e("MicroMsg.Fav.FavEditInfoStorage", "count all edit info, cursor is null", null);
            return null;
        }
        try {
            if (cursorA.moveToFirst()) {
                m2.j("MicroMsg.Fav.FavEditInfoStorage", "get all edit infos, count %d", Integer.valueOf(cursorA.getInt(0)));
            }
            cursorA.close();
            Cursor cursorA2 = i0Var.a("select * from FavEditInfo", null, 2);
            if (cursorA2 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            try {
                if (cursorA2.moveToFirst()) {
                    do {
                        y1 y1Var = new y1();
                        y1Var.convertFrom(cursorA2);
                        if (y1Var.field_modItem == null) {
                            y1Var.field_modItem = new dl0();
                        }
                        arrayList.add(y1Var);
                    } while (cursorA2.moveToNext());
                }
                cursorA2.close();
                return arrayList;
            } catch (Exception e16) {
                m2.n("MicroMsg.Fav.FavEditInfoStorage", e16, "", new Object[0]);
                cursorA2.close();
                return null;
            }
        } catch (Exception e17) {
            m2.n("MicroMsg.Fav.FavEditInfoStorage", e17, "", new Object[0]);
            cursorA.close();
            return null;
        }
    }

    @Override // vz1.m3
    public y1 n0(long j16, int i16) {
        Cursor cursorA = this.f257222d.a("select * from FavEditInfo where localId =  ? and type =  ?", new String[]{String.valueOf(j16), String.valueOf(i16)}, 2);
        y1 y1Var = null;
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            y1Var = new y1();
            y1Var.convertFrom(cursorA);
        }
        cursorA.close();
        return y1Var;
    }
}
