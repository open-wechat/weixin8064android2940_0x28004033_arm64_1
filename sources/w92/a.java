package w92;

import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes14.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f389913d;

    /* renamed from: e */
    public final /* synthetic */ b f389914e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z16, b bVar) {
        super(0);
        this.f389913d = z16;
        this.f389914e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f389913d;
        b bVar = this.f389914e;
        if (z16) {
            bVar.getWaveViewCallback().a();
        } else {
            bVar.getWaveViewCallback().b();
        }
        return f0.f319900a;
    }
}
