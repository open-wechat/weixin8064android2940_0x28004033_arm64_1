package f03;

import android.graphics.Insets;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f224905d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(z zVar) {
        super(0);
        this.f224905d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f224905d;
        zVar.f224927g.setVisibility(8);
        zVar.f224924d.clearFocus();
        o oVar = (o) zVar.f224926f;
        oVar.getClass();
        oVar.f224867a.e(Insets.of(0, 0, 0, 0));
        zVar.f224927g.post(new u(zVar));
        return oh5.f0.f319900a;
    }
}
