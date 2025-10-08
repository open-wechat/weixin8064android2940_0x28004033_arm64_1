package wc2;

import md2.t4;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f390461d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(1);
        this.f390461d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        if (((Boolean) obj).booleanValue()) {
            uc2.s sVar = uc2.s.f372115a;
            t4 t4Var = t4.f304213q;
            g gVar = this.f390461d;
            sVar.a(t4Var, gVar.f390485v);
            gVar.f390475i.invoke(Boolean.TRUE);
            gVar.a();
        }
        return f0.f319900a;
    }
}
