package ti3;

import android.os.Bundle;
import di5.p;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ui3.y;

/* loaded from: classes10.dex */
public final class c extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f364763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f364764e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f364765f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e0 e0Var, int i16, e eVar) {
        super(2);
        this.f364763d = e0Var;
        this.f364764e = i16;
        this.f364765f = eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        String source = (String) obj2;
        o.g(source, "source");
        e0 e0Var = this.f364763d;
        if (!(fFloatValue == e0Var.f292774d)) {
            e0Var.f292774d = fFloatValue;
            Bundle bundle = new Bundle();
            bundle.putFloat("PARAM_1_FLOAT", 1.0f - (fFloatValue / this.f364764e));
            this.f364765f.f364768e.l(y.f373262y1, bundle);
        }
        return f0.f319900a;
    }
}
