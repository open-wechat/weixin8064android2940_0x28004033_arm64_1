package h82;

import com.tencent.mm.sdk.platformtools.z2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f259851d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, Continuation continuation) {
        super(2, continuation);
        this.f259851d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f259851d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String str = this.f259851d;
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        x xVar = x.f259883a;
        sb6.append((String) ((oh5.n) x.f259885c).getValue());
        sb6.append(z2.a(str));
        sb6.append(".zip");
        return sb6.toString();
    }
}
