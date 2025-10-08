package ja2;

import java.util.Iterator;
import java.util.LinkedHashMap;
import wq4.th1;
import wq4.wa1;
import wq4.yf1;
import wq4.zf1;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f278832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yf1 f278833e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(h0 h0Var, yf1 yf1Var) {
        super(0);
        this.f278832d = h0Var;
        this.f278833e = yf1Var;
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = this.f278832d;
        ((LinkedHashMap) h0Var.D).clear();
        Iterator it = this.f278833e.getList(2).iterator();
        while (it.hasNext()) {
            zf1 zf1Var = (zf1) it.next();
            String string = zf1Var.getString(1);
            th1 th1Var = (th1) zf1Var.getCustom(3);
            wa1 wa1Var = th1Var != null ? (wa1) th1Var.getCustom(17) : null;
            if (!(string == null)) {
                if (!(wa1Var == null)) {
                    h0Var.D.put(string, wa1Var);
                }
            }
        }
        h0Var.l();
        return oh5.f0.f319900a;
    }
}
