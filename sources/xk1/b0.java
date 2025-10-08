package xk1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import ph5.p0;
import rd5.t0;
import wk5.n0;

/* loaded from: classes6.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f424356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f424357e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f424358f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f424359g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var, long j16, kotlin.jvm.internal.c0 c0Var, long j17) {
        super(1);
        this.f424356d = d0Var;
        this.f424357e = j16;
        this.f424358f = c0Var;
        this.f424359g = j17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Collection collectionI0;
        String value = (String) obj;
        kotlin.jvm.internal.o.g(value, "value");
        m2.j(this.f424356d.B1(), "onReceivePageData, jsContent evaluateJavascript cb, ret = " + value + ", view " + this.f424356d.f171880a.getRandomStr(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f424356d.f424365a2 = n0.y(value, "ok", false);
        uk1.l lVar = uk1.l.f373586a;
        d0 d0Var = this.f424356d;
        lVar.k(d0Var.K1, d0Var.f424365a2);
        d0 d0Var2 = this.f424356d;
        tj4.a.b(d0Var2.K1.f404791o, d0Var2.f424365a2 ? 130 : 129, 1, true);
        this.f424356d.U.a("onInjectEnd", jCurrentTimeMillis);
        List listE = new wk5.t(",").e(wk5.i0.r(value, "\"", "", false), 0);
        if (listE.isEmpty()) {
            collectionI0 = p0.f327427d;
        } else {
            ListIterator listIterator = listE.listIterator(listE.size());
            while (listIterator.hasPrevious()) {
                if (!(((String) listIterator.previous()).length() == 0)) {
                    collectionI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                    break;
                }
            }
            collectionI0 = p0.f327427d;
        }
        String[] strArr = (String[]) collectionI0.toArray(new String[0]);
        if (!(strArr.length == 0)) {
            String input = strArr[strArr.length - 1];
            Pattern patternCompile = Pattern.compile("[0-9\\.]+");
            kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
            kotlin.jvm.internal.o.g(input, "input");
            if (patternCompile.matcher(input).matches()) {
                this.f424356d.U.a("onWebInjectEnd", (long) Double.valueOf(strArr[strArr.length - 1]).doubleValue());
            }
        }
        m2.j(this.f424356d.B1(), "terry trace 2.1 onReceivePageData ret:" + value + " eval:" + (jCurrentTimeMillis - this.f424357e), null);
        d0 d0Var3 = this.f424356d;
        if (d0Var3.f424365a2) {
            d0Var3.J(-112);
        } else {
            d0Var3.J(-113);
        }
        ((t0) t0.f344539d).B(new a0(this.f424356d));
        tj4.a.d(this.f424358f.f292771d ? 126 : 122, jCurrentTimeMillis - this.f424359g);
        return oh5.f0.f319900a;
    }
}
