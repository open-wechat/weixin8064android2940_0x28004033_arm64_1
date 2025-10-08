package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f426854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426855e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(String str, ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426854d = str;
        this.f426855e = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y7(this.f426854d, this.f426855e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y7 y7Var = (y7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ir0.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("onTemplateDownloadFinished templateId:");
        String templateId = this.f426854d;
        sb6.append(templateId);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", sb6.toString(), null);
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426855e;
        ma templateUIPlugin = shootComposingPluginLayout.getTemplateUIPlugin();
        templateUIPlugin.getClass();
        kotlin.jvm.internal.o.g(templateId, "templateId");
        templateUIPlugin.f426561h.H(templateId);
        ir0.n nVar = shootComposingPluginLayout.D1;
        if (nVar != null) {
            kotlin.jvm.internal.o.g(templateId, "templateId");
            ir0.c cVarA = nVar.a();
            if (cVarA != null && (f0Var = cVarA.f272076g) != null) {
                Iterator it = ((LinkedHashMap) f0Var.f272111h).values().iterator();
                while (it.hasNext()) {
                    ir0.d0 d0Var = ((ir0.e0) it.next()).f272100a;
                    d0Var.getClass();
                    d0Var.f272093i.w(templateId);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
