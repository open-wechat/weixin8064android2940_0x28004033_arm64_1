package y62;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class gd extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd f430724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f430725e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(xd xdVar, LiveRoomControllerStore liveRoomControllerStore) {
        super(2);
        this.f430724d = xdVar;
        this.f430725e = liveRoomControllerStore;
    }

    public static final void a(xd xdVar, LiveRoomControllerStore liveRoomControllerStore, qb2.fd fdVar, View view, uo.h hVar) {
        String strE = fdVar.e();
        if (strE != null) {
            ((zd2.b2) liveRoomControllerStore.getLiveRoomData().a(zd2.b2.class)).T3(new oh5.l(strE, 2));
        }
        o62.u uVar = o62.u.f316865a;
        com.tencent.mm.plugin.finder.live.view.kc kcVar = xdVar.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        n82.b viewScope = k0Var != null ? k0Var.getViewScope() : null;
        tb2.e liveRoomData = liveRoomControllerStore.getLiveRoomData();
        Object obj = xdVar.f208501e;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type android.view.View");
        Context context = ((View) obj).getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        uVar.l(viewScope, fdVar, view, liveRoomData, context, false);
        yj2.u uVar2 = xdVar.f432150q;
        if (uVar2 != null) {
            uVar2.b(hVar);
        }
    }

    public static final void d(xo.m mVar, xd xdVar, yj2.n0 n0Var) {
        long j16 = mVar.f425683a;
        float f16 = n0Var.f374531i - vo.d.d().f385245e;
        long j17 = n0Var.f374526d;
        float f17 = f16 - ((j16 - j17) * n0Var.D);
        if (f17 <= 0.0f) {
            com.tencent.mm.sdk.platformtools.m2.j(xdVar.f432146m, "showEntireDanmaku waitToShowWidth:" + f17, null);
            return;
        }
        ud2.c1 c1Var = ud2.c1.f372194a;
        oh5.g gVar = ud2.c1.f372206m;
        float fIntValue = ((Number) ((oh5.n) gVar).getValue()).intValue() + f17;
        n0Var.f374526d -= (long) ((((Number) ((oh5.n) gVar).getValue()).intValue() + f17) / n0Var.D);
        com.tencent.mm.sdk.platformtools.m2.j(xdVar.f432146m, "showEntireDanmaku waitToShowWidth:" + f17 + ",forwardDistance:" + fIntValue + ",sourceFirstDrawTime:" + j17 + ",after forward firstDrawTime:" + n0Var.f374526d, null);
        yj2.u uVar = xdVar.f432150q;
        if (uVar != null) {
            uVar.d(n0Var);
        }
        float f18 = mVar.f425686d - fIntValue;
        float f19 = mVar.f425687e;
        mVar.f425686d = f18;
        mVar.f425687e = f19;
    }

    public static final boolean e(xo.m mVar, View view) {
        if (view.getVisibility() == 0 && mVar.f425684b.x - mVar.f425686d >= view.getLeft()) {
            Point point = mVar.f425684b;
            if (point.x - mVar.f425686d <= view.getRight() && point.y - mVar.f425687e >= view.getTop() && point.y - mVar.f425687e <= view.getBottom()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0800  */
    @Override // di5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r57, java.lang.Object r58) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2080
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.gd.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
