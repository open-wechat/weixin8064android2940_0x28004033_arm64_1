package av1;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes10.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f9582d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(v vVar) {
        super(0);
        this.f9582d = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.EditorPresenter", "video play callback", null);
        v vVar = this.f9582d;
        vVar.f9599i = true;
        ah0.v.V(new q(vVar));
        return f0.f319900a;
    }
}
