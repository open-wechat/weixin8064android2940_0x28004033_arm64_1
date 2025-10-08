package bt0;

import android.widget.TextView;
import com.tencent.mm.mj_template.test.TemplateTestUI;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TemplateTestUI f17750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xr0.g f17751e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(TemplateTestUI templateTestUI, xr0.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f17750d = templateTestUI;
        this.f17751e = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f17750d, this.f17751e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b bVar = (b) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = TemplateTestUI.f66249f;
        TemplateTestUI templateTestUI = this.f17750d;
        TextView textViewK6 = templateTestUI.K6();
        StringBuilder sb6 = new StringBuilder("task id ");
        xr0.g gVar = this.f17751e;
        sb6.append(gVar.f427213a);
        sb6.append('\n');
        textViewK6.append(sb6.toString());
        templateTestUI.K6().append("local path " + gVar.f427214b + '\n');
        return f0.f319900a;
    }
}
