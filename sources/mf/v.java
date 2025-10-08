package mf;

import com.tencent.mm.plugin.appbrand.page.ha;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b0 f304710d;

    /* renamed from: e */
    public final /* synthetic */ g f304711e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(b0 b0Var, g gVar) {
        super(1);
        this.f304710d = b0Var;
        this.f304711e = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b0 b0Var = this.f304710d;
        m2.j(b0Var.f304623a, "onInputDone#onShowKeyboard, fromDoneButton: %b, confirmHold: %b", Boolean.valueOf(zBooleanValue), Boolean.valueOf(b0Var.f304638p));
        b0Var.a(false, this.f304711e);
        ze.c cVar = ze.c.f444400a;
        ha haVar = b0Var.f304626d;
        kotlin.jvm.internal.o.d(haVar);
        com.tencent.mm.plugin.appbrand.jsapi.t tVarA = haVar.a();
        ha haVar2 = b0Var.f304626d;
        kotlin.jvm.internal.o.d(haVar2);
        cVar.a(tVarA, haVar2.b(), new ze.b(0, 0, b0Var.f304634l, new u(b0Var)));
        return oh5.f0.f319900a;
    }
}
