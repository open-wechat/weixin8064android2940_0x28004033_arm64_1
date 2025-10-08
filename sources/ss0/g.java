package ss0;

import com.tencent.mm.mj_template.sns.backgroundwork.TemplateBackgroundWork;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f358560d;

    /* renamed from: e */
    public final /* synthetic */ TemplateBackgroundWork f358561e;

    /* renamed from: f */
    public int f358562f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(TemplateBackgroundWork templateBackgroundWork, Continuation continuation) {
        super(continuation);
        this.f358561e = templateBackgroundWork;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358560d = obj;
        this.f358562f |= Integer.MIN_VALUE;
        return this.f358561e.h(this);
    }
}
