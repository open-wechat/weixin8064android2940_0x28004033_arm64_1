package jo;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;

/* loaded from: classes7.dex */
public class d implements so4.a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f281537a = 0;

    static {
        so4.b.b(new d(), "//dataclean");
    }

    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        String str2 = z.f182616a;
        int i16 = z.f182623h;
        if ((i16 == 788529167 || i16 == 788529166) || vs4.c.a()) {
            ((ck.f) ((sn0.p) n0.c(sn0.p.class))).aa(context, true);
            return true;
        }
        m2.e("MicroMsg.DBDataClean", "[-] wrong command, please use innerUser version.", null);
        return false;
    }
}
