package h84;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class j extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f259914d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar) {
        super(0);
        this.f259914d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        l lVar = this.f259914d;
        Boolean bool = lVar.f259922i;
        if (bool == null || o.b(bool, Boolean.FALSE)) {
            m2.j("MicroMsg.TingMinimizeModule", "onEnterForeground", null);
            lVar.f259922i = Boolean.TRUE;
            a aVar = lVar.f259920g;
            if (aVar != null) {
                aVar.p();
            }
        }
        return f0.f319900a;
    }
}
