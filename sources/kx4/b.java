package kx4;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class b extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v35.a f294511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f294512e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.p f294513f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(v35.a aVar, l lVar, nx4.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f294511d = aVar;
        this.f294512e = lVar;
        this.f294513f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f294511d, this.f294512e, this.f294513f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        l lVar = this.f294512e;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            v35.a aVar2 = this.f294511d;
            nx4.c cVar = lVar.f186947d;
            o.f(cVar, "access$getMChattingContext$p$s699518984(...)");
            nx4.p talkerInfo = this.f294513f;
            o.f(talkerInfo, "$talkerInfo");
            aVar2.getClass();
            List listI = aVar2.i(cVar, talkerInfo);
            aVar2.f378072e = listI;
            return listI;
        } catch (Throwable th6) {
            m2.n(lVar.f294539e, th6, "prepare tipsbar data err", new Object[0]);
            return null;
        }
    }
}
