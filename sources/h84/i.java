package h84;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f259913d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar) {
        super(0);
        this.f259913d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        l lVar = this.f259913d;
        Boolean bool = lVar.f259922i;
        if (bool == null || o.b(bool, Boolean.TRUE)) {
            m2.j("MicroMsg.TingMinimizeModule", "onEnterBackground", null);
            lVar.f259922i = Boolean.FALSE;
            a aVar = lVar.f259920g;
            if (aVar != null) {
                aVar.Z0(false);
            }
        }
        return f0.f319900a;
    }
}
