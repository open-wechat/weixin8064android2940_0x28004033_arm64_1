package n64;

import kotlin.jvm.internal.q;
import s44.d1;

/* loaded from: classes7.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f309171d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f309171d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        e eVar = this.f309171d;
        if (!eVar.getIntent().hasExtra("KEY_SET_STATUS_PARAM_FROM_EDIT")) {
            return null;
        }
        d1 d1Var = new d1();
        d1Var.parseFrom(eVar.getIntent().getByteArrayExtra("KEY_SET_STATUS_PARAM_FROM_EDIT"));
        return d1Var;
    }
}
