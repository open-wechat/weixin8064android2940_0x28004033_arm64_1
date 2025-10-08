package ot3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import oh5.f0;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f322334d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(WeakReference weakReference) {
        super(1);
        this.f322334d = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$1");
        b r16 = (b) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$1");
        kotlin.jvm.internal.o.g(r16, "r");
        di5.l lVar = (di5.l) this.f322334d.get();
        if (lVar != null) {
            lVar.invoke(r16);
        }
        m2.j("CgiRequestHelper", "callback ref is invoke ".concat(lVar == null ? "null" : "func"), null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$1");
        return f0Var;
    }
}
