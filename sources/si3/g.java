package si3;

import android.media.ImageReader;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ n0 f356558d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f356558d = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f356558d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g gVar = (g) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        gVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("closeImageReader:");
        n0 n0Var = this.f356558d;
        sb6.append(n0Var.f356602p);
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", sb6.toString(), null);
        ImageReader imageReader = n0Var.f356602p;
        if (imageReader != null) {
            imageReader.close();
        }
        n0Var.f356602p = null;
        return oh5.f0.f319900a;
    }
}
