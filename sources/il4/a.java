package il4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xu4.a0;

/* loaded from: classes9.dex */
public class a extends l0 {

    /* renamed from: d */
    public final i0 f270826d;

    public a(i0 i0Var) {
        super(i0Var, jl4.a.f280922m2, "LabAppInfo", null);
        this.f270826d = i0Var;
    }

    public void G0(List list) {
        a0 a0Var;
        long jN;
        i0 i0Var = this.f270826d;
        if (i0Var instanceof a0) {
            a0Var = (a0) i0Var;
            jN = a0Var.n();
        } else {
            a0Var = null;
            jN = 0;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jl4.a aVar = (jl4.a) it.next();
            if (!replace(aVar)) {
                insert(aVar);
            }
        }
        if (a0Var != null) {
            a0Var.h(jN);
        }
    }

    @Override // ht4.l0
    /* renamed from: O0 */
    public boolean replace(jl4.a aVar) {
        jl4.a aVar2 = new jl4.a();
        aVar2.field_LabsAppId = aVar.field_LabsAppId;
        get(aVar2, new String[0]);
        if (aVar.field_expId != aVar2.field_expId || aVar.field_sequence >= aVar2.field_sequence) {
            return super.replace(aVar);
        }
        m2.j("LabAppInfoStorage", "sequence old origin.seq " + aVar2.field_sequence + " old.seq " + aVar.field_sequence, null);
        return false;
    }

    public List x0() {
        Cursor all = getAll();
        ArrayList arrayList = new ArrayList();
        while (all.moveToNext()) {
            jl4.a aVar = new jl4.a();
            aVar.convertFrom(all);
            arrayList.add(aVar);
        }
        all.close();
        return arrayList;
    }
}
