package hk1;

import c75.r;
import ik1.a;
import ik1.b;
import jk1.n;
import pb3.t0;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f262367d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(o oVar) {
        super(0);
        this.f262367d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new t0(this.f262367d.C3(), new c75.s() { // from class: com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadRvUIC$buildItemConvertFactory$1
            @Override // c75.s
            public r getItemConvert(int type) {
                n nVar = n.f280516e;
                return type == 1 ? new a() : new b();
            }
        }, true);
    }
}
