package h02;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import rg0.j1;
import vz1.j3;
import vz1.x1;

/* loaded from: classes4.dex */
public class b extends l0 implements j3 {

    /* renamed from: d, reason: collision with root package name */
    public final i0 f257221d;

    public b(i0 i0Var) {
        super(i0Var, x1.f387471p, "FavConfigInfo", null);
        this.f257221d = i0Var;
    }

    @Override // vz1.j3
    public void J0(byte[] bArr) {
        x1 x1VarX0 = x0(8216);
        if (8216 == x1VarX0.field_configId) {
            x1VarX0.field_value = x8.l(bArr);
            m2.j("MicroMsg.FavConfigStorage", "update sync key: %s, result %B", x1VarX0.field_value, Boolean.valueOf(update(x1VarX0, new String[0])));
        } else {
            x1VarX0.field_configId = 8216;
            x1VarX0.field_value = x8.l(bArr);
            m2.j("MicroMsg.FavConfigStorage", "insert sync key: %s, result %B", x1VarX0.field_value, Boolean.valueOf(insert(x1VarX0)));
        }
    }

    @Override // vz1.j3
    public byte[] K7() {
        x1 x1VarX0 = x0(8216);
        if (8216 != x1VarX0.field_configId) {
            m2.s("MicroMsg.FavConfigStorage", "get sync key from fav db fail, try to load from mmdb", null);
            j1.i();
            if (!((Boolean) j1.u().d().l(8224, Boolean.FALSE)).booleanValue()) {
                j1.i();
                String str = (String) j1.u().d().l(8216, "");
                boolean z16 = x8.f182599a;
                String str2 = str != null ? str : "";
                m2.j("MicroMsg.FavConfigStorage", "get sync key(%s) from mmdb, do update fav sync key", str2);
                byte[] bArrH = x8.h(str2);
                J0(bArrH);
                m2.s("MicroMsg.FavConfigStorage", "set fav sync key has trans", null);
                j1.i();
                j1.u().d().w(8224, Boolean.TRUE);
                return bArrH;
            }
            m2.s("MicroMsg.FavConfigStorage", "get sync from mmdb fail, has trans", null);
        }
        m2.j("MicroMsg.FavConfigStorage", "get sync key, id %d, value %s", Integer.valueOf(x1VarX0.field_configId), x1VarX0.field_value);
        return x8.h(x1VarX0.field_value);
    }

    public final x1 x0(int i16) {
        x1 x1Var = new x1();
        Cursor cursorA = this.f257221d.a("select * from FavConfigInfo where configId = " + i16, null, 2);
        if (cursorA != null) {
            if (cursorA.moveToFirst()) {
                x1Var.convertFrom(cursorA);
            }
            cursorA.close();
        }
        return x1Var;
    }
}
