package xs0;

import com.tencent.mm.mj_template.sns.compose.widget.l5;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f427348d;

    /* renamed from: e */
    public Object f427349e;

    /* renamed from: f */
    public int f427350f;

    /* renamed from: g */
    public /* synthetic */ Object f427351g;

    /* renamed from: h */
    public final /* synthetic */ l5 f427352h;

    /* renamed from: i */
    public final /* synthetic */ b2 f427353i;

    /* renamed from: m */
    public final /* synthetic */ os0.l f427354m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(l5 l5Var, b2 b2Var, os0.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f427352h = l5Var;
        this.f427353i = b2Var;
        this.f427354m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e1 e1Var = new e1(this.f427352h, this.f427353i, this.f427354m, continuation);
        e1Var.f427351g = obj;
        return e1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x013f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0173  */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Object, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r14v4, types: [com.tencent.mm.autogen.mmdata.rpt.MaasAITemplateMakeReportStruct, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r14v7 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xs0.e1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
