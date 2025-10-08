package pz2;

import kotlin.jvm.internal.q;
import ph5.p0;
import wk5.n0;

/* loaded from: classes.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f331929d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(0);
        this.f331929d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f331929d.getIntent().getStringExtra("chatroomlist");
        if (stringExtra != null) {
            if (!(!n0.K(stringExtra))) {
                stringExtra = null;
            }
            String str = stringExtra;
            if (str != null) {
                return n0.b0(str, new String[]{","}, false, 0, 6, null);
            }
        }
        return p0.f327427d;
    }
}
