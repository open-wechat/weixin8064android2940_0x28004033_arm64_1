package ar0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.jvm.internal.h0;
import oh5.f0;
import wq4.vt2;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f8758d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f8759e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(h0 h0Var, kotlinx.coroutines.q qVar) {
        super(2);
        this.f8758d = h0Var;
        this.f8759e = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        vt2 info = (vt2) obj2;
        kotlin.jvm.internal.o.g(info, "info");
        h0 h0Var = this.f8758d;
        h0Var.f292782d = info;
        m2.j("MaterialImportPreviewFragment", "saveAsyncAIGCDraft result " + zBooleanValue + ' ' + h0Var.f292782d, null);
        if (!zBooleanValue) {
            kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) this.f8759e;
            if (rVar.m()) {
                rVar.resumeWith(Result.m311constructorimpl(new oh5.l(null, "saveAsyncAIGCDraft error")));
            }
        }
        return f0.f319900a;
    }
}
