package o52;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.service.t1;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import es2.z;
import fs2.w;
import iw1.e0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import pp2.i5;

/* loaded from: classes9.dex */
public class r extends com.tencent.mm.plugin.fts.ui.a {

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f316664o;

    public r(Context context, is2.j jVar, int i16) {
        super(context, jVar, i16);
        this.f316664o = new ArrayList();
    }

    @Override // is2.k
    public int getType() {
        return 133;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.e l(int i16, long j16, is2.i iVar) {
        if (i16 >= iVar.f272334f.size() || i16 < 0) {
            return null;
        }
        w wVar = (w) iVar.f272334f.get(i16);
        fs2.e eVar = new fs2.e();
        eVar.f233052g = String.valueOf(wVar.hashCode());
        eVar.f233048c = 31;
        eVar.f233055j = wVar.f233145e;
        return eVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        int i17 = (i16 - iVar.f272329a) - 1;
        js2.g gVarP = (i17 >= iVar.f272334f.size() || i17 < 0) ? null : p(589824, i16, (w) iVar.f272334f.get(i17), iVar);
        if (gVarP != null) {
            gVarP.f283912j = i17 + 1;
            if (i17 == iVar.f272334f.size() - 1) {
                gVarP.f283906d = false;
            }
        }
        return gVarP;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g p(int i16, int i17, w wVar, is2.i iVar) {
        o oVar = new o(i17);
        oVar.f316657s = wVar;
        oVar.f283907e = iVar.f272335g;
        if (wVar.f233163w) {
            oVar.f316661w = this.f272324e.getResources().getString(R.string.ito);
        }
        oVar.l(wVar.f233142b, wVar.f233143c);
        return oVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        fs2.t tVar = new fs2.t();
        tVar.f233111c = this.f129688h;
        tVar.f233120l = hs2.d.f264701d;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        tVar.f233118j = hashSet;
        m2.j("MicroMsg.FTSFinderFollowerUIUnit", "doSearch, request.query = " + tVar.f233111c, null);
        return ((d0) ((z) n0.c(z.class))).ob(13, tVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        m2.j("MicroMsg.FTSFinderFollowerUIUnit", "setResult, ftsResult.", null);
        ArrayList arrayList = this.f316664o;
        arrayList.clear();
        if (k(uVar.f233130e)) {
            uVar.f233130e.size();
            is2.i iVar = new is2.i();
            iVar.f272333e = -23;
            List list = uVar.f233130e;
            iVar.f272334f = list;
            iVar.f272335g = uVar.f233129d;
            if (list.size() > 1) {
                iVar.f272332d = true;
                iVar.f272334f = new ArrayList(iVar.f272334f.subList(0, 1));
            }
            this.f129690m.add(iVar);
            Iterator it = iVar.f272334f.iterator();
            while (it.hasNext()) {
                arrayList.add(((w) it.next()).f233145e);
            }
            m2.j("MicroMsg.FTSFinderFollowerUIUnit", "setResult, userNames = " + arrayList, null);
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ((t1) ((i5) n0.c(i5.class))).Ba(arrayList, ((oy1.e) ((e0) n0.c(e0.class))).Ba(iw1.d0.clicfg_search_finder_follow_expired_time_threshold, 300000L), null);
    }
}
