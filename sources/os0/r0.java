package os0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.model.MJTemplateBuildResult;
import ls0.wb;

/* loaded from: classes6.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wb f322020d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f322021e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(wb wbVar, kotlin.jvm.internal.h0 h0Var) {
        super(2);
        this.f322020d = wbVar;
        this.f322021e = h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        this.f322020d.f300143b = (MJTemplateBuildResult) obj;
        this.f322021e.f292782d = (MJError) obj2;
        return oh5.f0.f319900a;
    }
}
