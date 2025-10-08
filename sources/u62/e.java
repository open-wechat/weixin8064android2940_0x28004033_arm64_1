package u62;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import qb2.nc;
import r62.v;
import wq4.g21;
import wq4.jp1;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class e implements v {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f370269a;

    /* renamed from: b, reason: collision with root package name */
    public final String f370270b;

    public e(tb2.e liveContext) {
        o.g(liveContext, "liveContext");
        this.f370269a = liveContext;
        this.f370270b = "LiveMsgRespLegalInterceptor";
    }

    @Override // r62.v
    public boolean a(r62.c cgiResp) {
        g21 g21Var;
        o.g(cgiResp, "cgiResp");
        int i16 = cgiResp.f342817a;
        r62.b bVar = cgiResp.f342819c;
        jp1 jp1Var = (bVar == null || (g21Var = bVar.f342815a) == null) ? null : (jp1) g21Var.getCustom(3);
        String str = cgiResp.f342820d;
        r62.b bVar2 = cgiResp.f342819c;
        Integer numValueOf = bVar2 != null ? Integer.valueOf(bVar2.f342816b) : null;
        StringBuilder sb6 = new StringBuilder("handleLiveMsgResp errCode:");
        sb6.append(i16);
        sb6.append(" curData:");
        tb2.e eVar = this.f370269a;
        jp1 jp1Var2 = ((x0) eVar.a(x0.class)).f444317q;
        sb6.append(jp1Var2 != null ? Long.valueOf(jp1Var2.getLong(0)) : null);
        sb6.append(", resp.liveId:");
        sb6.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
        sb6.append(",reqVisitorRoleType:");
        sb6.append(numValueOf);
        String string = sb6.toString();
        String str2 = this.f370270b;
        m2.j(str2, string, null);
        Long lValueOf = jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null;
        jp1 jp1Var3 = ((x0) eVar.a(x0.class)).f444317q;
        if (!o.b(lValueOf, jp1Var3 != null ? Long.valueOf(jp1Var3.getLong(0)) : null)) {
            StringBuilder sb7 = new StringBuilder("handleLiveMsgResp invalid live resp, curData:");
            jp1 jp1Var4 = ((x0) eVar.a(x0.class)).f444317q;
            sb7.append(jp1Var4 != null ? Long.valueOf(jp1Var4.getLong(0)) : null);
            sb7.append(", resp.liveId:");
            sb7.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
            m2.j(str2, sb7.toString(), null);
            return false;
        }
        x0 x0Var = (x0) nc.f334681a.i(x0.class);
        if (!((str == null || str.length() == 0) || !x8.D0(str, x0Var != null ? x0Var.f444324x : null))) {
            if (!(((v0) eVar.a(v0.class)).Q4())) {
                return true;
            }
            m2.j(str2, "handleLiveMsgResp live has finished", null);
            return false;
        }
        StringBuilder sb8 = new StringBuilder("handleLiveMsgResp invalid live id, curData:");
        jp1 jp1Var5 = ((x0) eVar.a(x0.class)).f444317q;
        sb8.append(jp1Var5 != null ? Long.valueOf(jp1Var5.getLong(0)) : null);
        sb8.append(", resp.liveId:");
        sb8.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
        sb8.append(", curUniqueId:");
        sb8.append(((x0) eVar.a(x0.class)).f444324x);
        sb8.append(", cgi.uniqueId:");
        sb8.append(str);
        m2.j(str2, sb8.toString(), null);
        return false;
    }
}
