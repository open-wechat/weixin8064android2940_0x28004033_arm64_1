package cu0;

import bu0.x2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.x0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import vj.q6;

/* loaded from: classes7.dex */
public class h extends x0 {
    public static final ht4.e0 S = x0.initAutoDBInfo(h.class);
    public final Map Q = new HashMap();
    public List R;

    public a0 D0(String str) {
        HashMap map = (HashMap) this.Q;
        if (!map.containsKey(str) || map.get(str) == null) {
            System.currentTimeMillis();
            ((nt0.b0) ((q6) bv4.n0.c(q6.class))).getClass();
            a0 a0VarX0 = x2.Ba().x0(str);
            if (a0VarX0 != null) {
                map.put(a0VarX0.field_userId, a0VarX0);
            }
            System.currentTimeMillis();
        }
        if (map.containsKey(str)) {
            return (a0) map.get(str);
        }
        return null;
    }

    public String E0(String str) {
        a0 a0VarD0 = D0(str);
        if (a0VarD0 == null) {
            return "";
        }
        String str2 = a0VarD0.field_userName;
        boolean z16 = x8.f182599a;
        return str2 == null ? "" : str2;
    }

    public List F0() {
        List list = this.R;
        if (list != null) {
            return list;
        }
        String str = this.field_userList;
        if (x8.K0(str)) {
            return new LinkedList();
        }
        ArrayList arrayListP1 = x8.P1(str.split(";"));
        this.R = arrayListP1;
        return arrayListP1;
    }

    public boolean G0() {
        String str = this.field_bizChatServId;
        if (str == null) {
            return false;
        }
        return str.endsWith("@qy_g");
    }

    public boolean I0() {
        if (this.field_needToUpdate) {
            return true;
        }
        if (G0() && x8.K0(this.field_userList)) {
            return true;
        }
        return x8.K0(this.field_chatNamePY) && !x8.K0(this.field_chatName);
    }

    @Override // gl.x0, ht4.f0
    public ht4.e0 getDBInfo() {
        return S;
    }

    public boolean y0(int i16) {
        return (i16 & this.field_bitFlag) != 0;
    }
}
