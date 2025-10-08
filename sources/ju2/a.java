package ju2;

import bu2.j0;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.z2;
import rg0.j1;

/* loaded from: classes9.dex */
public final class a implements sj0.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f284300d;

    /* renamed from: e, reason: collision with root package name */
    public final String f284301e;

    public a(String str) {
        this.f284300d = str;
        str = str == null ? "" : str;
        char[] cArr = z2.f182641a;
        this.f284301e = z2.b(str.getBytes());
    }

    public final String getPath() {
        StringBuilder sb6 = new StringBuilder();
        j0 j0Var = (j0) n0.c(j0.class);
        if (j0Var.f18058d == null && j1.a()) {
            j0Var.f18058d = j1.u().e() + "gamechatroom/avatar/";
        }
        sb6.append(j0Var.f18058d);
        sb6.append(m());
        return sb6.toString();
    }

    @Override // sj0.c
    public String m() {
        return "gamechatroom_avatar_" + this.f284301e;
    }
}
