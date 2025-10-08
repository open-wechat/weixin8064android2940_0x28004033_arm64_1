package au2;

import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import vt2.h1;
import vv2.t3;
import vv2.x4;
import vv2.y4;

/* loaded from: classes9.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f9301a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9302b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9303c;

    /* renamed from: d, reason: collision with root package name */
    public String f9304d;

    public f(String str, String str2, String str3) {
        m2.j("MicroMsg.CgiGetLaunchGameInfo", "CgiGetLaunchGameInfo appId:%s, url:%s", str, str2);
        this.f9301a = str;
        this.f9302b = str2;
        this.f9303c = str3;
    }

    public final void a(int i16, t3 t3Var, h1 h1Var) {
        x4 x4Var = new x4();
        x4Var.f386888d = this.f9304d;
        x4Var.f386890f = t3Var.f386785d;
        x4Var.f386889e = i16;
        l lVar = new l();
        lVar.f66574a = x4Var;
        lVar.f66575b = new y4();
        lVar.f66576c = "/cgi-bin/mmgame-bin/reportdistributestainid";
        lVar.f66577d = 5070;
        o oVarA = lVar.a();
        String str = this.f9301a;
        String str2 = this.f9302b;
        ((z30.i) ((x) n0.c(x.class))).aa(oVarA, new e(this, h1Var, i16, str, str2, t3Var));
    }
}
