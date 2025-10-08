package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426484d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f426485e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(ShootComposingPluginLayout shootComposingPluginLayout, List list, Continuation continuation) {
        super(2, continuation);
        this.f426484d = shootComposingPluginLayout;
        this.f426485e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k7(this.f426484d, this.f426485e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k7 k7Var = (k7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ma templateUIPlugin = this.f426484d.getTemplateUIPlugin();
        templateUIPlugin.getClass();
        List newData = this.f426485e;
        kotlin.jvm.internal.o.g(newData, "newData");
        templateUIPlugin.f426562i.addAll(newData);
        x9 x9Var = templateUIPlugin.f426561h;
        x9Var.getClass();
        ArrayList arrayList = x9Var.f426836f;
        arrayList.addAll(newData);
        x9Var.notifyItemRangeChanged(0, arrayList.size());
        return oh5.f0.f319900a;
    }
}
