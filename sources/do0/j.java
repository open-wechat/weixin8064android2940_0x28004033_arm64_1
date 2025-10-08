package do0;

import java.util.List;
import oh5.f0;
import org.json.JSONObject;
import wq4.n34;

/* loaded from: classes9.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n34 f215138d;

    /* renamed from: e */
    public final /* synthetic */ long f215139e;

    /* renamed from: f */
    public final /* synthetic */ long f215140f;

    /* renamed from: g */
    public final /* synthetic */ float f215141g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n34 n34Var, long j16, long j17, float f16) {
        super(1);
        this.f215138d = n34Var;
        this.f215139e = j16;
        this.f215140f = j17;
        this.f215141g = f16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject translation = (JSONObject) obj;
        kotlin.jvm.internal.o.g(translation, "translation");
        String strOptString = translation.optString("lang");
        if (strOptString != null) {
            n34 n34Var = this.f215138d;
            n34Var.f405351i = strOptString;
            kotlin.jvm.internal.o.d(strOptString);
            List listD = m.d(translation, strOptString, this.f215139e, this.f215140f, this.f215141g);
            if (listD != null) {
                n34Var.f405349g.addAll(listD);
            }
        }
        return f0.f319900a;
    }
}
