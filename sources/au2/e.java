package au2;

import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import vt2.h1;
import vv2.t3;

/* loaded from: classes9.dex */
public class e implements v {

    /* renamed from: a */
    public final /* synthetic */ h1 f9296a;

    /* renamed from: b */
    public final /* synthetic */ int f9297b;

    /* renamed from: c */
    public final /* synthetic */ String f9298c;

    /* renamed from: d */
    public final /* synthetic */ String f9299d;

    /* renamed from: e */
    public final /* synthetic */ t3 f9300e;

    public e(f fVar, h1 h1Var, int i16, String str, String str2, t3 t3Var) {
        this.f9296a = h1Var;
        this.f9297b = i16;
        this.f9298c = str;
        this.f9299d = str2;
        this.f9300e = t3Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, o oVar) {
        h1 h1Var = this.f9296a;
        if (i16 != 0 || i17 != 0 || oVar.f66621b.f66604a == null) {
            m2.e("MicroMsg.CgiGetLaunchGameInfo", "ReportDistributeStainId cgi failed, errType = %d, errCode = %d, errMsg = %s, rr.resp = %s", Integer.valueOf(i16), Integer.valueOf(i17), str, oVar.f66621b.f66604a);
            HashMap map = new HashMap();
            map.put("error", "ReportDistributeStainId cgi failed");
            h1Var.a(map);
            return;
        }
        Integer numValueOf = Integer.valueOf(this.f9297b);
        String str2 = this.f9298c;
        String str3 = this.f9299d;
        t3 t3Var = this.f9300e;
        m2.j("MicroMsg.CgiGetLaunchGameInfo", "ReportDistributeStainId cgi success, actionType = %d, bizAppId = %s, url = %s, gameName = %s, gameAppId = %s, gameIconUrl = %s", numValueOf, str2, str3, t3Var.f386786e, t3Var.f386785d, t3Var.f386787f);
        h1Var.b(new HashMap());
    }
}
