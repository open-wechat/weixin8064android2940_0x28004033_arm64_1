package ks2;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.fts.o;
import com.tencent.mm.plugin.fts.ui.n2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.database.SQLiteException;
import gl.e3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import lt4.h0;
import lt4.i0;
import o10.w;
import q10.r;
import ug0.g;
import wq4.oj5;

/* loaded from: classes9.dex */
public final class a extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ e f293949n;

    public a(e eVar) {
        this.f293949n = eVar;
    }

    @Override // fs2.c
    public boolean i() {
        o oVar = ((d0) n0.c(d0.class)).f129185f;
        e3.createTable(oVar.l());
        i0 i0Var = e3.f249100g;
        this.f293949n.f293964f = i0Var.h(e3.f249101h.h()).a().n(oVar.l());
        List list = n2.f129815a;
        w wVar = (w) ((r) n0.c(r.class));
        wVar.getClass();
        if (!g.class.isAssignableFrom(e.class)) {
            throw new IllegalArgumentException(w.class.getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(wVar.getViewModel(), new ug0.e(wVar)).a(e.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        LinkedList linkedList = new LinkedList();
        try {
            o oVar2 = ((d0) n0.c(d0.class)).f129185f;
            LinkedList linkedList2 = new LinkedList();
            LinkedList linkedList3 = new LinkedList();
            LinkedList linkedList4 = new LinkedList();
            h0 h0VarT = e3.f249102i.t("'net@%'");
            linkedList3.add(e3.f249103m.u());
            lt4.d0 d0VarG = i0Var.g(linkedList2);
            d0VarG.f300465d = h0VarT;
            d0VarG.d(linkedList3);
            d0VarG.b(linkedList4);
            d0VarG.c(30, 0);
            Iterator it = ((ArrayList) d0VarG.a().k(oVar2.l(), e3.class)).iterator();
            while (it.hasNext()) {
                e3 e3Var = (e3) it.next();
                oj5 oj5Var = new oj5();
                oj5Var.f406599d = e3Var.D0();
                oj5Var.f406602g = ((int) e3Var.y0()) == 1;
                oj5Var.f406600e = e3Var.E0();
                linkedList.add(oj5Var);
            }
        } catch (SQLiteException e16) {
            m2.n("MicroMsg.FTSQueryClickRecallPLC", e16, "getLatestQueryClickRecallInfo error", new Object[0]);
        }
        n2.f129815a = linkedList;
        n2.f129816b = true;
        m2.j("MicroMsg.FTS.FTSSearchPrefixUserInfo", "initLatestSearchClickHistory Success, latestSearchClickHistory=" + n2.f129815a.toString(), null);
        return true;
    }

    @Override // fs2.c
    public String j() {
        return "currentDictCount:" + this.f293949n.f293964f;
    }
}
