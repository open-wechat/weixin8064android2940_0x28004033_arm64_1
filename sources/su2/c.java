package su2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;

/* loaded from: classes6.dex */
public class c extends l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f359024d = {l0.getCreateSQLs(b.f359023p, "PBCache")};

    public c(i0 i0Var) {
        super(i0Var, b.f359023p, "PBCache", null);
    }

    public byte[] G0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        b bVar = new b();
        bVar.field_key = str;
        if (super.get(bVar, new String[0])) {
            return bVar.field_value;
        }
        return null;
    }

    public boolean O0(String str, byte[] bArr) {
        boolean zInsert;
        if (bArr == null || bArr.length == 0) {
            return false;
        }
        b bVar = new b();
        bVar.field_key = str;
        if (super.get(bVar, new String[0])) {
            bVar.field_value = bArr;
            zInsert = super.update(bVar, new String[0]);
        } else {
            bVar.field_value = bArr;
            zInsert = super.insert(bVar);
        }
        if (!zInsert) {
            m2.e("MicroMsg.PBCacheStorage", "Saving cache failed (update or insert)", null);
        }
        return zInsert;
    }

    public void x0(String str) {
        b bVar = new b();
        bVar.field_key = str;
        super.delete(bVar, new String[0]);
    }
}
