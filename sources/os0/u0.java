package os0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f322045d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ls0.e f322046e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f322047f;

    public u0(float f16, ls0.e eVar, String str) {
        this.f322045d = f16;
        this.f322046e = eVar;
        this.f322047f = str;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ls0.e eVar;
        float fFloatValue = ((Number) obj).floatValue();
        if (fFloatValue >= this.f322045d && (eVar = this.f322046e) != null) {
            ((xs0.w1) eVar).a(this.f322047f, fFloatValue);
        }
        return oh5.f0.f319900a;
    }
}
