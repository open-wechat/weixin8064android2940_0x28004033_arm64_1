package t32;

import android.view.View;
import fk2.o5;

/* loaded from: classes7.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f360427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f360428e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f360429f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f360430g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(t tVar, g0 g0Var, String str, View view) {
        super(4);
        this.f360427d = tVar;
        this.f360428e = g0Var;
        this.f360429f = str;
        this.f360430g = view;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        if (iIntValue == 0 && iIntValue2 == 0) {
            ah0.v.V(new e0(zBooleanValue, this.f360428e, this.f360427d, this.f360429f, this.f360430g));
        }
        fk2.p pVar = fk2.p.f230534a;
        String field_sessionId = this.f360427d.field_sessionId;
        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
        o5 o5Var = fk2.p.f230536c;
        boolean z16 = o5Var.f230527a;
        if (!z16) {
            o5 o5Var2 = fk2.p.f230535b;
            o5Var2.getClass();
            if (o5Var2.f230527a) {
                o5Var2.b(field_sessionId, 2);
            }
        } else if (z16) {
            o5Var.b(field_sessionId, 2);
        }
        fk2.p.f230539f.f230490g = r7.field_unReadCount;
        return oh5.f0.f319900a;
    }
}
