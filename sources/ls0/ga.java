package ls0;

import com.tencent.maas.camstudio.MJCamoSession;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes15.dex */
public final class ga extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f299645d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vb f299646e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga(Integer num, vb vbVar) {
        super(1);
        this.f299645d = num;
        this.f299646e = vbVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJCamoSession mJCamoSession;
        oh5.f0 f0Var = oh5.f0.f319900a;
        vb vbVar = this.f299646e;
        try {
            Result.Companion companion = Result.INSTANCE;
            Integer num = this.f299645d;
            if (num != null && (mJCamoSession = vbVar.f300092i) != null) {
                mJCamoSession.j(num.intValue());
            }
            Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        return f0Var;
    }
}
