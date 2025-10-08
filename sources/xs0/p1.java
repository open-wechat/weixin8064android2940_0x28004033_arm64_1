package xs0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f427433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c f427434e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f427435f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c cVar, String str, Continuation continuation) {
        super(3, continuation);
        this.f427434e = cVar;
        this.f427435f = str;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        p1 p1Var = new p1(this.f427434e, this.f427435f, (Continuation) obj3);
        p1Var.f427433d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        p1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f427433d;
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Template.TemplateControlUIC", th6, "maas error", new Object[0]);
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c cVar = this.f427434e;
        if (cVar != null) {
            ((com.tencent.mm.plugin.recordvideo.ui.editor.music.component.e1) cVar).a(new jk3.e(th6), this.f427435f);
        }
        return oh5.f0.f319900a;
    }
}
