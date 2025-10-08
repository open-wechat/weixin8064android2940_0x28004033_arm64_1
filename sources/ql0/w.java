package ql0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f337963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f337964e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f337965f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(int i16, int i17, x xVar, Continuation continuation) {
        super(2, continuation);
        this.f337963d = i16;
        this.f337964e = i17;
        this.f337965f = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f337963d, this.f337964e, this.f337965f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w wVar = (w) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        wVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("setPreviewSize:[");
        int i16 = this.f337963d;
        sb6.append(i16);
        sb6.append(' ');
        int i17 = this.f337964e;
        sb6.append(i17);
        sb6.append(']');
        m2.j("MicroMsg.Camera.GLEnvBuilder", sb6.toString(), null);
        x xVar = this.f337965f;
        xVar.f337972m.b(i16, i17);
        Continuation continuation = xVar.f337976q;
        f0 f0Var = f0.f319900a;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(f0Var));
        }
        xVar.f337976q = null;
        return f0Var;
    }
}
