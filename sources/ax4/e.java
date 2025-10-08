package ax4;

import hl.i1;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f10281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(0);
        this.f10281d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new i1(this.f10281d.getRootView());
    }
}
