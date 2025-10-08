package pp0;

import com.tencent.maas.base.MJID;
import kotlin.jvm.internal.q;
import np0.j2;
import oh5.f0;

/* loaded from: classes6.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f329361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f329362e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJID f329363f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar, a aVar, MJID mjid) {
        super(0);
        this.f329361d = oVar;
        this.f329362e = aVar;
        this.f329363f = mjid;
    }

    @Override // di5.a
    public Object invoke() {
        if (((j2) ((oh5.n) this.f329361d.E).getValue()).R3() && this.f329362e.getSelectedTabPage() == zo0.e.f446465e) {
            o oVar = this.f329361d;
            d05.e.launchUI$default(oVar, null, null, new h(oVar, this.f329363f, null), 3, null);
        }
        return f0.f319900a;
    }
}
