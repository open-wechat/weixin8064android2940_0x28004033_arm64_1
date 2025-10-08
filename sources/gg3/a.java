package gg3;

import com.tencent.mm.sdk.platformtools.m2;
import eg3.b;
import gl.d4;
import ht4.i0;
import ht4.l0;

/* loaded from: classes4.dex */
public class a extends l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f246885d = {l0.getCreateSQLs(b.U, "ProfileInfo")};

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f246886e = new String[0];

    public a(i0 i0Var) {
        super(i0Var, b.U, "ProfileInfo", f246886e);
    }

    public b x0(String str) {
        b bVar = new b();
        bVar.field_username = str;
        if (get(bVar, d4.COL_USERNAME)) {
            m2.j("MicroMsg.ProfileInfoStorage", "get username:%s", bVar.field_username);
            return bVar;
        }
        m2.e("MicroMsg.ProfileInfoStorage", "profileInfo is null", null);
        return null;
    }
}
