package mm2;

import di5.l;
import java.util.List;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes10.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ e0 f305886d;

    /* renamed from: e */
    public final /* synthetic */ b f305887e;

    /* renamed from: f */
    public final /* synthetic */ int f305888f;

    /* renamed from: g */
    public final /* synthetic */ List f305889g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e0 e0Var, b bVar, int i16, List list) {
        super(1);
        this.f305886d = e0Var;
        this.f305887e = bVar;
        this.f305888f = i16;
        this.f305889g = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        e0 e0Var = this.f305886d;
        if (fFloatValue - e0Var.f292774d > 0.1f) {
            this.f305887e.u((this.f305888f + fFloatValue) / this.f305889g.size());
            e0Var.f292774d = fFloatValue;
        }
        return f0.f319900a;
    }
}
