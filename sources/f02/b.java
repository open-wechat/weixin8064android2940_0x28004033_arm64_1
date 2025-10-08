package f02;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Table;
import da5.n;
import ht4.q0;
import rg0.j1;
import vz1.j3;
import vz1.x1;

/* loaded from: classes10.dex */
public class b extends q0 implements j3 {

    /* renamed from: d, reason: collision with root package name */
    public final Database f224793d;

    /* renamed from: e, reason: collision with root package name */
    public final Table f224794e;

    public b(Database database) {
        this.f224793d = database;
        this.f224794e = database.getTable("FavConfigInfo", da5.c.f209596b);
    }

    @Override // vz1.j3
    public void J0(byte[] bArr) {
        n nVar = new n();
        nVar.f209690a = 8216;
        nVar.f209691b = x8.l(bArr);
        try {
            this.f224794e.insertOrReplaceObject(nVar);
            String string = Integer.toString(nVar.f209690a);
            x1 x1Var = new x1();
            x1Var.field_configId = nVar.f209690a;
            x1Var.field_value = nVar.f209691b;
            doNotify(string, 2, x1Var);
        } catch (Exception e16) {
            m2.e("MicroMsg.FavConfigStorage", "Operation failed: " + e16.getMessage(), null);
        }
    }

    @Override // vz1.j3
    public byte[] K7() {
        Value value;
        try {
            value = this.f224794e.getValue(da5.c.f209598d, da5.c.f209597c.eq(8216));
        } catch (Exception e16) {
            m2.e("MicroMsg.FavConfigStorage", "Operation failed: " + e16.getMessage(), null);
            value = null;
        }
        if (value != null) {
            String text = value.getText();
            m2.j("MicroMsg.FavConfigStorage", "get sync key, id %d, value %s", 8216, text);
            return x8.h(text);
        }
        m2.s("MicroMsg.FavConfigStorage", "get sync key from fav db fail, try to load from mmdb", null);
        j1.i();
        if (((Boolean) j1.u().d().l(8224, Boolean.FALSE)).booleanValue()) {
            m2.s("MicroMsg.FavConfigStorage", "get sync from mmdb fail, has trans", null);
            return new byte[0];
        }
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
}
