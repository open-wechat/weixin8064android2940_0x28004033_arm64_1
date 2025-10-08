package sb0;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f354367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f354368e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(w1 w1Var, JSONObject jSONObject) {
        super(0);
        this.f354367d = w1Var;
        this.f354368e = jSONObject;
    }

    @Override // di5.a
    public Object invoke() {
        w1 w1Var = this.f354367d;
        ph5.h0.A(w1Var.f354394i, q1.f354363d);
        Iterator it = ((ArrayList) w1Var.f354394i).iterator();
        while (it.hasNext()) {
            ((g1) it.next()).getClass();
            JSONObject ret = this.f354368e;
            kotlin.jvm.internal.o.g(ret, "ret");
        }
        return oh5.f0.f319900a;
    }
}
