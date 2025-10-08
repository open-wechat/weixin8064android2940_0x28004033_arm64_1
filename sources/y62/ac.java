package y62;

import org.json.JSONException;

/* loaded from: classes.dex */
public final class ac extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ec f430218d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(ec ecVar) {
        super(0);
        this.f430218d = ecVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        com.tencent.mm.plugin.finder.live.plugin.nr nrVar = (com.tencent.mm.plugin.finder.live.plugin.nr) this.f430218d.E3(com.tencent.mm.plugin.finder.live.plugin.nr.class);
        if (nrVar != null) {
            int i16 = com.tencent.mm.plugin.finder.live.plugin.nr.C1;
            nrVar.C1(true);
        }
        ec.f430524p = true;
        return oh5.f0.f319900a;
    }
}
