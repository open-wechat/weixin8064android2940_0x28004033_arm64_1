package q11;

import com.tencent.mm.sdk.platformtools.x8;
import gl.ic;
import ht4.i0;
import ht4.l0;

/* loaded from: classes4.dex */
public class j extends l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f332189d = {l0.getCreateSQLs(i.f332188t, "WxaAttrVersionServerNotifyRecord")};

    public j(i0 i0Var) {
        super(i0Var, i.f332188t, "WxaAttrVersionServerNotifyRecord", ic.f250200i);
    }

    public i x0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        i iVar = new i();
        iVar.field_username = str;
        if (get(iVar, new String[0])) {
            return iVar;
        }
        return null;
    }
}
