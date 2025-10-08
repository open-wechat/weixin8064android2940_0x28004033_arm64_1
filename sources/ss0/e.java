package ss0;

import com.tencent.maas.export.MJExportManager;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import ls0.g5;
import oh5.f0;

/* loaded from: classes4.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d */
    public final /* synthetic */ String f358556d;

    /* renamed from: e */
    public final /* synthetic */ MJExportManager f358557e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, MJExportManager mJExportManager, Continuation continuation) {
        super(2, continuation);
        this.f358556d = str;
        this.f358557e = mJExportManager;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f358556d, this.f358557e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m.f358584a.a(this.f358556d);
        g5.f299614a.u(this.f358557e);
        return f0.f319900a;
    }
}
