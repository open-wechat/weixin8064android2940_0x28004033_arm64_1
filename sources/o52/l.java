package o52;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.finder.service.t1;
import com.tencent.mm.plugin.fts.d0;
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
public class l extends com.tencent.mm.plugin.fts.ui.a {

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f316647o;

    public l(Context context, is2.j jVar, int i16) {
        super(context, jVar, i16);
        this.f316647o = new ArrayList();
    }

    @Override // is2.k
    public int getType() {
        return 8224;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        o oVar;
        int i17 = (i16 - iVar.f272329a) - 1;
        if (i17 >= iVar.f272334f.size() || i17 < 0) {
            oVar = null;
        } else {
            w wVar = (w) iVar.f272334f.get(i17);
            oVar = new o(i16);
            oVar.f316657s = wVar;
            oVar.f283907e = iVar.f272335g;
            oVar.l(wVar.f233142b, wVar.f233143c);
        }
        if (oVar != null) {
            oVar.f283912j = i17 + 1;
        }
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
        return ((d0) ((z) n0.c(z.class))).ob(13, tVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        List list = uVar.f233130e;
        ArrayList arrayList = this.f316647o;
        arrayList.clear();
        if (k(uVar.f233130e)) {
            is2.i iVar = new is2.i();
            iVar.f272333e = -23;
            iVar.f272335g = uVar.f233129d;
            iVar.f272334f = uVar.f233130e;
            this.f129690m.add(iVar);
            Iterator it = iVar.f272334f.iterator();
            while (it.hasNext()) {
                String str = ((w) it.next()).f233145e;
                if (str != null) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ((t1) ((i5) n0.c(i5.class))).Ba(arrayList, ((oy1.e) ((e0) n0.c(e0.class))).Ba(iw1.d0.clicfg_search_finder_follow_expired_time_threshold, 300000L), null);
    }
}
