package xs0;

import wq4.ky5;

/* loaded from: classes6.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f427414d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(v2 v2Var) {
        super(0);
        this.f427414d = v2Var;
    }

    @Override // di5.a
    public Object invoke() {
        ky5 ky5Var = (ky5) this.f427414d.L.getValue();
        if (ky5Var == null) {
            return null;
        }
        String templateId = ky5Var.f403605e;
        kotlin.jvm.internal.o.f(templateId, "templateId");
        String musicId = ky5Var.f403606f;
        kotlin.jvm.internal.o.f(musicId, "musicId");
        return new a(templateId, musicId);
    }
}
