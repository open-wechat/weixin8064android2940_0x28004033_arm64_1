package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321983d;

    public o1(MaasSdkUIC maasSdkUIC) {
        this.f321983d = maasSdkUIC;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        float fFloatValue = ((Number) obj).floatValue();
        k kVar = this.f321983d.f65679f;
        if (kVar != null) {
            Float f16 = new Float(fFloatValue);
            if (!(!Float.isNaN(f16.floatValue()))) {
                f16 = null;
            }
            kVar.m(f16 != null ? f16.floatValue() : 0.0f);
        }
        return oh5.f0.f319900a;
    }
}
