package xg;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import dh.n1;
import dh.t0;
import java.util.Locale;
import yg.f1;
import yg.o2;

/* loaded from: classes11.dex */
public class h implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f423283a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n1 f423284b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f423285c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f423286d;

    public h(t tVar, o2 o2Var, n1 n1Var, u uVar, long j16) {
        this.f423283a = o2Var;
        this.f423284b = n1Var;
        this.f423285c = uVar;
        this.f423286d = j16;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        o2 o2Var = (o2) obj;
        o2 o2Var2 = this.f423283a;
        f1 f1Var = (f1) o2Var2.f436474a;
        long jLongValue = ((Long) ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436474a).f33974g.f436542a).longValue();
        n1 n1Var = this.f423284b;
        double dC = f1Var.c(n1Var, jLongValue);
        double dC2 = ((f1) o2Var2.f436475b).c(n1Var, ((Long) ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436475b).f33974g.f436542a).longValue());
        Locale locale = Locale.US;
        String str = String.format(locale, "%.2f(mAh)/min", Double.valueOf((dC2 - dC) / this.f423286d));
        u uVar = this.f423285c;
        uVar.h("inc_prc_sip", str);
        uVar.h("cur_prc_sip", String.format(locale, "%.2f(mAh)", Double.valueOf(dC2)));
    }
}
