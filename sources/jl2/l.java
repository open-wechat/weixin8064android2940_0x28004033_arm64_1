package jl2;

import com.tencent.mm.ui.widget.picker.b0;
import com.tencent.mm.ui.widget.picker.z;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class l implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f280884a;

    public l(b0 b0Var) {
        this.f280884a = b0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public final void onResult(boolean z16, Object obj, Object obj2) {
        this.f280884a.d();
        if (z16) {
            boolean zB = o.b(obj2, "s\u7ea7\u7ea2\u70b9");
            if (o.b(obj, "\u89c6\u9891\u53f7")) {
                m mVar = m.f280885a;
                o.e(obj, "null cannot be cast to non-null type kotlin.String");
                m.a(mVar, "FinderEntrance", (String) obj, 10, 1, zB);
                return;
            }
            if (o.b(obj, "\u76f4\u64ad")) {
                m mVar2 = m.f280885a;
                o.e(obj, "null cannot be cast to non-null type kotlin.String");
                m.a(mVar2, "FinderLiveEntrance", (String) obj, 13, 2, zB);
                return;
            }
            if (o.b(obj, "\u542c\u4e00\u542c")) {
                m mVar3 = m.f280885a;
                o.e(obj, "null cannot be cast to non-null type kotlin.String");
                m.a(mVar3, "Listen.Entrance", (String) obj, 600000, 10, zB);
                return;
            }
            if (o.b(obj, "\u770b\u4e00\u770b")) {
                m mVar4 = m.f280885a;
                o.e(obj, "null cannot be cast to non-null type kotlin.String");
                m.a(mVar4, "NewLife.Entrance", (String) obj, 300000, 6, zB);
                return;
            }
            if (o.b(obj, "\u957f\u89c6\u9891")) {
                m mVar5 = m.f280885a;
                o.e(obj, "null cannot be cast to non-null type kotlin.String");
                m.a(mVar5, "NewLife.Entrance", (String) obj, 400000, 8, zB);
                return;
            }
            if (o.b(obj, "\u56fe\u6587(\u4e0b\u7ebf)")) {
                m mVar6 = m.f280885a;
                o.e(obj, "null cannot be cast to non-null type kotlin.String");
                m.a(mVar6, "NewLife.Entrance", (String) obj, 100001, 4, zB);
            } else if (o.b(obj, "\u641c\u4e00\u641c")) {
                m mVar7 = m.f280885a;
                o.e(obj, "null cannot be cast to non-null type kotlin.String");
                m.a(mVar7, "Search.Entrance", (String) obj, 500000, 9, zB);
            } else if (o.b(obj, "\u6e38\u620f")) {
                m mVar8 = m.f280885a;
                o.e(obj, "null cannot be cast to non-null type kotlin.String");
                m.a(mVar8, "Game.Entrance", (String) obj, 800000, 13, zB);
            }
        }
    }
}
