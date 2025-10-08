package lt1;

import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f300370d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mv0.d0 f300371e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, mv0.d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f300370d = str;
        this.f300371e = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f300370d, this.f300371e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder();
        String str = this.f300370d;
        sb6.append(str);
        sb6.append('/');
        mv0.d0 d0Var = this.f300371e;
        sb6.append(d0Var.f307190o);
        if (!w6.k(sb6.toString())) {
            return null;
        }
        return com.tencent.mm.sdk.platformtools.x.F(str + '/' + d0Var.f307190o, null);
    }
}
