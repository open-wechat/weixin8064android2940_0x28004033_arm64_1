package j72;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ws1;
import wq4.xa4;
import zd2.r4;

/* loaded from: classes3.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f278363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ws1 f278364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0 f278365f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(m82.h hVar, Continuation continuation, ws1 ws1Var, v0 v0Var) {
        super(2, continuation);
        this.f278363d = hVar;
        this.f278364e = ws1Var;
        this.f278365f = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f278363d, continuation, this.f278364e, this.f278365f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v vVar = (v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        vVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ws1 ws1Var = this.f278364e;
        int i16 = ws1Var.f413674g;
        Pattern pattern = ah0.v.f3296a;
        ws1Var.f413674g = i16 | 1;
        xa4 xa4Var = ws1Var.f413672e;
        Integer num = xa4Var != null ? new Integer(xa4Var.f414165i) : null;
        v0 v0Var = this.f278365f;
        ((r4) v0Var.f278367b.business(r4.class)).F3(ws1Var.f413671d, null);
        xa4 xa4Var2 = ws1Var.f413672e;
        if (xa4Var2 != null) {
            int i17 = xa4Var2.f414165i;
            if (num != null && i17 == num.intValue()) {
                xa4Var2.f414165i++;
                m2.j(v0Var.f278368c, "modify ui data, participate_count++, " + xa4Var2.f414165i, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
