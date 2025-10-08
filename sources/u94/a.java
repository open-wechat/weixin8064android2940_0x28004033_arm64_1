package u94;

import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import kotlin.jvm.internal.o;
import l94.b;
import l94.c;
import pp2.f5;
import pp2.z8;
import wb3.v;
import wq4.kq2;
import wq4.kr2;
import wq4.nk2;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f371617a = new a();

    public final b a(String path) {
        o.g(path, "path");
        b bVar = new b();
        if (!((v) ((f60.v) n0.c(f60.v.class))).sa()) {
            bVar.o(false);
            return bVar;
        }
        if (x8.K0(path)) {
            bVar.o(false);
        } else {
            bVar.k(path);
            z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
            ra raVarI0 = z8VarKe.I0(path);
            kr2 kr2VarG0 = z8VarKe.G0(path);
            if (kr2VarG0 == null || raVarI0 == null) {
                bVar.o(false);
            } else {
                c cVar = new c();
                try {
                    String str = kr2VarG0.f403377i;
                    if (str == null) {
                        str = "";
                    }
                    cVar.r(str);
                    String field_tipsId = raVarI0.field_tipsId;
                    o.f(field_tipsId, "field_tipsId");
                    cVar.u(field_tipsId);
                    cVar.s(kr2VarG0.f403372d);
                    String str2 = kr2VarG0.f403374f;
                    if (str2 == null) {
                        str2 = "";
                    }
                    cVar.w(str2);
                    String str3 = kr2VarG0.f403375g;
                    cVar.o(str3 != null ? str3 : "");
                    cVar.p(kr2VarG0.f403373e);
                    if (raVarI0.K0() != null) {
                        kq2 kq2VarK0 = raVarI0.K0();
                        o.d(kq2VarK0);
                        if (kq2VarK0.getByteString(4) != null) {
                            kq2 kq2VarK02 = raVarI0.K0();
                            o.d(kq2VarK02);
                            g byteString = kq2VarK02.getByteString(4);
                            o.d(byteString);
                            cVar.m(byteString.i());
                        }
                    }
                    nk2 nk2Var = new nk2();
                    g gVar = raVarI0.field_ctrInfo.f404136f;
                    if (gVar != null) {
                        nk2Var.parseFrom(gVar.f181696a);
                    }
                    cVar.t(nk2Var.getInteger(9));
                    cVar.k(raVarI0.V0(false));
                } catch (Exception e16) {
                    m2.n("MicroMsg.TopStoryRedDotUtils", e16, "createRedDotDetail", new Object[0]);
                }
                bVar.m(cVar);
                bVar.o(true);
            }
        }
        return bVar;
    }
}
