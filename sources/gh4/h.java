package gh4;

import bv4.n0;
import java.util.Iterator;
import java.util.List;
import nt0.x1;
import p53.u0;
import wq4.xv6;
import wq4.yv6;

/* loaded from: classes8.dex */
public class h extends b {

    /* renamed from: d, reason: collision with root package name */
    public final long f247215d;

    /* renamed from: e, reason: collision with root package name */
    public final long f247216e;

    /* renamed from: f, reason: collision with root package name */
    public final String f247217f;

    /* renamed from: g, reason: collision with root package name */
    public final List f247218g;

    public h(long j16, long j17, String str, List list) {
        this.f247215d = j16;
        this.f247216e = j17;
        this.f247217f = str;
        this.f247218g = list;
    }

    @Override // gh4.d
    public String b() {
        return "WearLuckyReceiveTask";
    }

    @Override // gh4.c
    public void c() {
        xv6 xv6Var = new xv6();
        long j16 = this.f247216e;
        xv6Var.f414687d = j16;
        xv6Var.f414688e = this.f247215d;
        xv6Var.f414689f = this.f247217f;
        try {
            List list = this.f247218g;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String[] strArrSplit = ((String) it.next()).split("=");
                    yv6 yv6Var = new yv6();
                    yv6Var.f415568d = strArrSplit[0];
                    String str = strArrSplit[1];
                    yv6Var.f415569e = str;
                    if (str.startsWith("wxid")) {
                        u0 u0Var = (u0) n0.c(u0.class);
                        String str2 = yv6Var.f415569e;
                        ((o53.a) u0Var).getClass();
                        yv6Var.f415569e = x1.c(str2);
                    }
                    yv6Var.f415570f = Long.valueOf(strArrSplit[2]).longValue();
                    xv6Var.f414690g.add(yv6Var);
                }
            }
            com.tencent.mm.plugin.wear.model.g.sa().b(20015, xv6Var.toByteArray(), true);
        } catch (Exception unused) {
        }
        if (j16 > 0) {
            dh4.a.c(true);
        } else {
            dh4.a.c(false);
        }
    }
}
