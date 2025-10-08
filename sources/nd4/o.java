package nd4;

import org.json.JSONObject;
import yg.c1;

/* loaded from: classes11.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f310483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f310484e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(c1 c1Var, int i16) {
        super(1);
        this.f310483d = c1Var;
        this.f310484e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject subJson = (JSONObject) obj;
        kotlin.jvm.internal.o.g(subJson, "$this$subJson");
        int i16 = this.f310484e;
        c1 c1Var = this.f310483d;
        c1Var.r(new n(i16, subJson, c1Var));
        return oh5.f0.f319900a;
    }
}
