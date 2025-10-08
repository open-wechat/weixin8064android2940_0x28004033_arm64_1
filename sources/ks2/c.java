package ks2;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.fts.o;
import com.tencent.mm.plugin.fts.ui.n2;
import com.tencent.mm.sdk.platformtools.m2;
import gl.e3;
import java.util.List;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import nt0.kc;
import wq4.oj5;

/* loaded from: classes9.dex */
public final class c extends fs2.c {

    /* renamed from: n */
    public String f293951n = "";

    /* renamed from: o */
    public long f293952o;

    /* renamed from: p */
    public final /* synthetic */ String f293953p;

    /* renamed from: q */
    public final /* synthetic */ long f293954q;

    /* renamed from: r */
    public final /* synthetic */ e f293955r;

    public c(String str, long j16, e eVar) {
        this.f293953p = str;
        this.f293954q = j16;
        this.f293955r = eVar;
    }

    @Override // fs2.c
    public boolean i() {
        o oVar = ((d0) n0.c(d0.class)).f129185f;
        e3 e3Var = new e3();
        String input = this.f293953p;
        Pattern patternCompile = Pattern.compile("[,|\uff0c']");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        kotlin.jvm.internal.o.g(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        this.f293951n = strReplaceAll;
        e3Var.G0(strReplaceAll);
        e3Var.F0(this.f293954q);
        e3Var.I0(kc.c());
        this.f293952o = e3Var.replaceToDB(oVar.l(), false);
        final oj5 oj5Var = new oj5();
        oj5Var.f406599d = this.f293951n;
        oj5Var.f406600e = kc.c();
        oj5Var.f406602g = this.f293954q == 0;
        List list = n2.f129815a;
        if (list != null) {
            try {
                list.removeIf(new Predicate() { // from class: com.tencent.mm.plugin.fts.ui.n2$$a
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return ((oj5) obj).f406599d.equals(oj5Var.f406599d);
                    }
                });
                list.add(oj5Var);
                while (list.size() > 30) {
                    list.remove(0);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.FTS.FTSSearchPrefixUserInfo", e16, "[fts] updateLatestSearchClickHistory failed.", new Object[0]);
            }
        }
        oVar.d();
        this.f293955r.f293964f = e3.f249100g.h(e3.f249101h.h()).a().n(oVar.l());
        return true;
    }

    @Override // fs2.c
    public String j() {
        return "processQuery:" + this.f293951n + " result:" + this.f293952o;
    }
}
