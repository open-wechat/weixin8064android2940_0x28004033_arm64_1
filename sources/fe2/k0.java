package fe2;

import com.tencent.mm.plugin.finder.live.plugin.dc;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.c f228128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f228129e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(td2.c cVar, l5 l5Var) {
        super(0);
        this.f228128d = cVar;
        this.f228129e = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228128d;
        return new dc(cVar, cVar, (MMActivity) this.f228129e.f389182b, null, 8, null);
    }
}
