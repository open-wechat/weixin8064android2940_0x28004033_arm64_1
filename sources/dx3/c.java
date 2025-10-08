package dx3;

import com.tencent.mm.plugin.sns.model.m0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class c extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f216956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f216957e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m0 m0Var, d dVar) {
        super(1);
        this.f216956d = m0Var;
        this.f216957e = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2$1$1");
        this.f216956d.w(this.f216957e);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2$1$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2$1$1");
        return f0Var;
    }
}
