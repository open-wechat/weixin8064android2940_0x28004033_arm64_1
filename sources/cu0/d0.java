package cu0;

import bu0.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.t0;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class d0 extends ht4.l0 {

    /* renamed from: g */
    public static final String[] f206020g = {ht4.l0.getCreateSQLs(a0.F, "BizChatUserInfo")};

    /* renamed from: d */
    public final Map f206021d;

    /* renamed from: e */
    public final ht4.i0 f206022e;

    /* renamed from: f */
    public final t0 f206023f;

    public d0(ht4.i0 i0Var) {
        super(i0Var, a0.F, "BizChatUserInfo", null);
        HashMap map = new HashMap();
        this.f206021d = map;
        this.f206023f = new b0(this);
        this.f206022e = i0Var;
        i0Var.i("BizChatUserInfo", "CREATE INDEX IF NOT EXISTS bizUserIdIndex ON BizChatUserInfo ( userId )");
        map.clear();
    }

    public String G0(String str) {
        if (str == null) {
            m2.j("MicroMsg.BizChatUserInfoStorage", "getMyUserId brandUserName is null", null);
            return null;
        }
        m2.j("MicroMsg.BizChatUserInfoStorage", "getMyUserId:%s", str);
        Map map = this.f206021d;
        if (((HashMap) map).containsKey(str) && ((HashMap) map).get(str) != null) {
            return (String) ((HashMap) map).get(str);
        }
        s sVarG0 = x2.ga().G0(str);
        if (sVarG0 == null) {
            m2.s("MicroMsg.BizChatUserInfoStorage", "getMyUserId bizChatMyUserInfo == null brandUserName:%s", str);
            return null;
        }
        ((HashMap) map).put(str, sVarG0.field_userId);
        return sVarG0.field_userId;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: O0 */
    public boolean insert(a0 a0Var) {
        if (a0Var == null) {
            m2.s("MicroMsg.BizChatUserInfoStorage", "insert wrong argument", null);
            return false;
        }
        boolean zInsert = super.insert(a0Var);
        if (zInsert) {
            c0 c0Var = new c0();
            t0 t0Var = this.f206023f;
            t0Var.d(c0Var);
            t0Var.c();
        }
        return zInsert;
    }

    public boolean R0(a0 a0Var) {
        if (a0Var == null) {
            m2.s("MicroMsg.BizChatUserInfoStorage", "update wrong argument", null);
            return false;
        }
        if (x8.K0(a0Var.field_userName)) {
            m2.j("MicroMsg.BizChatUserInfoStorage", "dealWithChatNamePY null", null);
        } else {
            a0Var.field_userNamePY = yy0.k.a(a0Var.field_userName);
        }
        boolean zReplace = super.replace(a0Var);
        if (zReplace) {
            c0 c0Var = new c0();
            t0 t0Var = this.f206023f;
            t0Var.d(c0Var);
            t0Var.c();
        }
        return zReplace;
    }

    public a0 x0(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.BizChatUserInfoStorage", "get  wrong argument", null);
            return null;
        }
        a0 a0Var = new a0();
        a0Var.field_userId = str;
        super.get(a0Var, new String[0]);
        return a0Var;
    }
}
