package j12;

import ah0.v;
import com.tencent.mm.vfs.w6;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes9.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f276026d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar) {
        super(0);
        this.f276026d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        q12.h hVar = new q12.h();
        v12.a aVar = (v12.a) ((oh5.n) this.f276026d.f276032i).getValue();
        aVar.getClass();
        q12.e eVar = new q12.e();
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStreamD = w6.D(aVar.f377803a);
            kotlin.jvm.internal.o.f(inputStreamD, "openRead(...)");
            Result.m311constructorimpl(eVar.parseFrom(ai5.a.c(inputStreamD)));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        hVar.f332218e = eVar;
        v.V(new q12.g(hVar, eVar));
        return hVar;
    }
}
