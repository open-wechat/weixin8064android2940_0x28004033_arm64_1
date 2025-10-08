package i35;

import hl.i1;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f266614d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f266614d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new i1(this.f266614d.getRootView());
    }
}
