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
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TemplateTestUI f17755d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yr0.e f17756e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(TemplateTestUI templateTestUI, yr0.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f17755d = templateTestUI;
        this.f17756e = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f17755d, this.f17756e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = TemplateTestUI.f66249f;
        TemplateTestUI templateTestUI = this.f17755d;
        TextView textViewK6 = templateTestUI.K6();
        StringBuilder sb6 = new StringBuilder("task id ");
        yr0.e eVar = this.f17756e;
        sb6.append(eVar.f438929a);
        sb6.append('\n');
        textViewK6.append(sb6.toString());
        for (String str : eVar.f438930b) {
            templateTestUI.K6().append("local path " + str + '\n');
        }
        return f0.f319900a;
    }
}
