package i32;

import ah0.v;
import ah0.z;
import androidx.lifecycle.c1;
import bv4.n0;
import cj2.i1;
import cj2.x;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import dz0.w6;
import g32.s2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import wq4.hq2;
import wq4.kr2;
import wq4.n50;
import wq4.nk2;
import wq4.qa;
import wq4.rq0;
import wq4.yo2;

/* loaded from: classes2.dex */
public final class c implements k {
    @Override // i32.k
    public boolean a(com.tencent.mm.plugin.finder.feed.model.e loadedInfo, int i16) {
        o.g(loadedInfo, "loadedInfo");
        return false;
    }

    @Override // i32.k
    public boolean b(com.tencent.mm.plugin.finder.feed.model.e loadedInfo, int i16) {
        o.g(loadedInfo, "loadedInfo");
        return false;
    }

    @Override // i32.k
    public boolean c(s2 resp, int i16, int i17) {
        x xVar;
        s2 s2Var;
        nk2 nk2Var;
        nk2 nk2Var2;
        qa qaVar;
        n50 n50Var;
        o.g(resp, "resp");
        if (i16 == 4 && i17 == 0) {
            ra raVarS0 = ((w6) n0.c(w6.class)).ke().s0();
            kr2 kr2VarP0 = raVarS0 != null ? raVarS0.P0("FinderEntrance") : null;
            c1 c1VarA = u.f207372a.e(w6.class).a(FinderStreamTabPreloadCore.class);
            o.f(c1VarA, "get(...)");
            FinderStreamTabPreloadCore finderStreamTabPreloadCore = (FinderStreamTabPreloadCore) c1VarA;
            StringBuilder sb6 = new StringBuilder("[onIntercept] tipsId=");
            sb6.append(raVarS0 != null ? raVarS0.field_tipsId : null);
            sb6.append(" title=[");
            sb6.append(kr2VarP0 != null ? kr2VarP0.f403374f : null);
            sb6.append('-');
            sb6.append((kr2VarP0 == null || (qaVar = kr2VarP0.f403389x) == null || (n50Var = qaVar.f408150d) == null) ? null : n50Var.f405394d);
            sb6.append("] sync_show_info is null? ");
            sb6.append(((raVarS0 == null || (nk2Var2 = raVarS0.N) == null) ? null : (hq2) nk2Var2.getCustom(23)) == null);
            sb6.append(", respShowInfo is null? ");
            sb6.append(((yo2) resp.getCustom(24)) != null);
            m2.j("Finder.TipBubbleInterceptor", sb6.toString(), null);
            if (((raVarS0 == null || (nk2Var = raVarS0.N) == null) ? null : (hq2) nk2Var.getCustom(23)) != null) {
                hq2 hq2Var = (hq2) raVarS0.N.getCustom(23);
                o.d(hq2Var);
                yo2 yo2Var = new yo2();
                yo2Var.set(0, Integer.valueOf(hq2Var.f400960d));
                yo2Var.set(1, hq2Var.f400961e);
                yo2Var.set(3, Long.valueOf(hq2Var.f400963g));
                yo2Var.set(4, hq2Var.f400964h);
                resp.set(24, yo2Var);
                if (m2.g() <= 1) {
                    JSONObject json = hq2Var.toJSON();
                    if (json.toString().length() > 4000) {
                        String string = json.toString();
                        o.f(string, "toString(...)");
                        o.f(string.substring(0, 4000), "substring(...)");
                        String string2 = json.toString();
                        o.f(string2, "toString(...)");
                        o.f(string2.substring(4000), "substring(...)");
                    }
                }
                i1 i1VarD3 = finderStreamTabPreloadCore.D3(4);
                if (i1VarD3 != null && (xVar = i1VarD3.f24112s) != null && (s2Var = xVar.f24186b) != null) {
                    LinkedList list = s2Var.getList(1);
                    o.f(list, "getObject(...)");
                    Iterator it = list.iterator();
                    int i18 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i18 = -1;
                            break;
                        }
                        if (((FinderObject) it.next()).getId() == resp.d().getLong(12)) {
                            break;
                        }
                        i18++;
                    }
                    if (i18 >= 0) {
                        StringBuilder sb7 = new StringBuilder("requestId=");
                        rq0 rq0Var = (rq0) resp.d().getCustom(4);
                        sb7.append(rq0Var != null ? Long.valueOf(rq0Var.getLong(5)) : null);
                        sb7.append(" index=");
                        sb7.append(i18);
                        sb7.append(" feedId=");
                        sb7.append(v.t(resp.d().getLong(12)));
                        String string3 = sb7.toString();
                        m2.e("Finder.TipBubbleInterceptor", "\u70ed\u95e8\u9884\u62c9\u53d6\u5b58\u5728\u4e00\u6761\u8ddf\u670b\u53cb\u6c14\u6ce1\u7ea2\u70b9\u4e00\u6837\u7684feed. " + string3, null);
                        z.a(np2.b.f313277b, "", false, null, null, false, false, new b(string3), 60, null);
                    }
                }
            } else {
                resp.set(24, null);
            }
        } else if (i16 == 4) {
            m2.s("Finder.TipBubbleInterceptor", " pullType(" + i17 + ") invalid.", null);
        }
        return false;
    }
}
