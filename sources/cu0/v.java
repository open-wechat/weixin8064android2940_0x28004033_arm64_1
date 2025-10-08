package cu0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.t0;

/* loaded from: classes7.dex */
public class v extends ht4.l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f206092f = {ht4.l0.getCreateSQLs(s.f206091p, "BizChatMyUserInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f206093d;

    /* renamed from: e, reason: collision with root package name */
    public final t0 f206094e;

    public v(ht4.i0 i0Var) {
        super(i0Var, s.f206091p, "BizChatMyUserInfo", null);
        this.f206094e = new t(this);
        this.f206093d = i0Var;
        i0Var.i("BizChatMyUserInfo", "CREATE INDEX IF NOT EXISTS bizChatbrandUserNameIndex ON BizChatMyUserInfo ( brandUserName )");
    }

    public s G0(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.BizChatMyUserInfoStorage", "get\uff1a wrong argument", null);
            return null;
        }
        s sVar = new s();
        sVar.field_brandUserName = str;
        super.get(sVar, new String[0]);
        return sVar;
    }

    public boolean O0(s sVar) {
        if (sVar == null) {
            m2.s("MicroMsg.BizChatMyUserInfoStorage", "insert wrong argument", null);
            return false;
        }
        boolean zInsert = super.insert(sVar);
        if (zInsert) {
            u uVar = new u();
            t0 t0Var = this.f206094e;
            t0Var.d(uVar);
            t0Var.c();
        } else {
            m2.s("MicroMsg.BizChatMyUserInfoStorage", "BizChatMyUserInfoStorage insert fail", null);
        }
        return zInsert;
    }

    public boolean R0(s sVar) {
        if (sVar == null) {
            m2.s("MicroMsg.BizChatMyUserInfoStorage", "update wrong argument", null);
            return false;
        }
        boolean zReplace = super.replace(sVar);
        if (zReplace) {
            u uVar = new u();
            t0 t0Var = this.f206094e;
            t0Var.d(uVar);
            t0Var.c();
        } else {
            m2.s("MicroMsg.BizChatMyUserInfoStorage", "BizChatMyUserInfoStorage update fail", null);
        }
        return zReplace;
    }

    @Override // ht4.l0
    public int getCount() {
        Cursor cursorA = this.f206093d.a("SELECT COUNT(*) FROM BizChatMyUserInfo", null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public boolean x0(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.BizChatMyUserInfoStorage", "delete wrong argument", null);
            return false;
        }
        s sVar = new s();
        sVar.field_brandUserName = str;
        boolean zDelete = super.delete(sVar, "brandUserName");
        if (zDelete) {
            u uVar = new u();
            t0 t0Var = this.f206094e;
            t0Var.d(uVar);
            t0Var.c();
        }
        return zDelete;
    }
}
