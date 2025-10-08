package j35;

import ph5.p0;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f276571d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar) {
        super(0);
        this.f276571d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f276571d.getIntent().getStringExtra("chatroomlist");
        if (stringExtra != null) {
            if (!(!wk5.n0.K(stringExtra))) {
                stringExtra = null;
            }
            String str = stringExtra;
            if (str != null) {
                return wk5.n0.b0(str, new String[]{","}, false, 0, 6, null);
            }
        }
        return p0.f327427d;
    }
}
