package u52;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import com.tencent.mm.plugin.finder.assist.j8;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import f82.j0;
import java.util.HashMap;
import oh5.f0;
import ph5.c1;
import wq4.jp1;
import y00.n0;
import y00.y0;

/* loaded from: classes9.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f370065d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f370066e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ga1.f f370067f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, String str, ga1.f fVar) {
        super(0);
        this.f370065d = dVar;
        this.f370066e = str;
        this.f370067f = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        y72.d dVar;
        FinderItem finderItem;
        FinderObject feedObject;
        FinderObject feedObject2;
        jp1 liveInfo;
        FinderObject feedObject3;
        jp1 liveInfo2;
        FinderObject feedObject4;
        jp1 liveInfo3;
        d dVar2 = this.f370065d;
        String str = dVar2.f370094c;
        StringBuilder sb6 = new StringBuilder("on Action ");
        String str2 = this.f370066e;
        sb6.append(str2);
        m2.j(str, sb6.toString(), null);
        if (kotlin.jvm.internal.o.b(str2, "enterLive")) {
            ga1.f fVar = this.f370067f;
            fVar.m();
            c0 c0Var = dVar2.f370095d;
            c0Var.getClass();
            j8 j8Var = j8.f96799a;
            int iC = j8Var.c();
            int iA = j8Var.a();
            c0Var.f370075d = iC;
            c0Var.f370076e = iA;
            xh0.w wVar = c0Var.f370080i;
            if (wVar != null) {
                wVar.r(iC, iA);
            }
            n0 n0Var = (n0) bv4.n0.c(n0.class);
            long j16 = 0;
            FinderObject finderObject = c0Var.f370073b;
            long id6 = finderObject != null ? finderObject.getId() : 0L;
            boolean zQ9 = ((j0) n0Var).q9();
            Context context = c0Var.f370072a;
            if (!zQ9 || c0Var.f370080i == null) {
                up2.f fVar2 = up2.f.f374696e;
                up2.d dVar3 = up2.d.f374670h;
                up2.a aVar = up2.a.f374664r;
                up2.g.f374700a = new up2.e(id6, fVar2, dVar3, 13, -1L);
                xh0.w wVar2 = c0Var.f370080i;
                boolean z16 = wVar2 != null && ((xh0.t) wVar2).u();
                FinderItem finderItem2 = c0Var.f370078g;
                boolean z17 = (finderItem2 == null || (feedObject4 = finderItem2.getFeedObject()) == null || (liveInfo3 = feedObject4.getLiveInfo()) == null || liveInfo3.getInteger(2) != 1) ? false : true;
                FinderItem finderItem3 = c0Var.f370078g;
                if (finderItem3 != null && (feedObject3 = finderItem3.getFeedObject()) != null && (liveInfo2 = feedObject3.getLiveInfo()) != null) {
                    liveInfo2.getLong(32);
                }
                m2.j(c0Var.f370077f, "getSwitchDirector, isPlaying = " + z16 + ", liveStatusOpen = " + z17, null);
                if (!z16 || (finderItem = c0Var.f370078g) == null || (feedObject = finderItem.getFeedObject()) == null) {
                    dVar = null;
                } else {
                    long id7 = feedObject.getId();
                    FinderItem finderItem4 = c0Var.f370078g;
                    if (finderItem4 != null && (feedObject2 = finderItem4.getFeedObject()) != null && (liveInfo = feedObject2.getLiveInfo()) != null) {
                        j16 = liveInfo.getLong(0);
                    }
                    y72.n nVar = new y72.n(aVar, id7, j16, null, c0Var.f370081j, c0Var.f370082k, c0Var.f370083l, c0Var.f370080i);
                    c0Var.f370080i = null;
                    y72.m mVar = y72.m.f432745a;
                    kotlin.jvm.internal.o.g(context, "context");
                    long j17 = nVar.f432755b;
                    dVar = new y72.d();
                    dVar.f432720d = nVar;
                    m2.j("FinderFluentSwitchManager", "startSwitchOutFromShopWindow feedId: " + j17 + " director: " + dVar + ' ', null);
                    mVar.g();
                    y72.m.f432752h.put(Long.valueOf(j17), dVar);
                    up2.g.f374700a = new up2.e(j17, fVar2, dVar3, nVar.f432754a.ordinal(), -1L);
                }
                c0Var.f370086o = dVar;
                y72.d dVar4 = dVar instanceof y72.d ? dVar : null;
                if (dVar4 != null) {
                    dVar4.f432721e = new s(fVar);
                }
                if (dVar != null) {
                    new t(c0Var).invoke();
                }
            } else {
                up2.f fVar3 = up2.f.f374697f;
                up2.d dVar5 = up2.d.f374670h;
                up2.a aVar2 = up2.a.f374664r;
                up2.g.f374700a = new up2.e(id6, fVar3, dVar5, 13, -1L);
                xh0.w wVar3 = c0Var.f370080i;
                c0Var.f370080i = null;
                Rect rectB = g82.a.f236748a.b(c0Var.f370081j, c0Var.f370082k);
                j0 j0Var = (j0) bv4.n0.c(j0.class);
                Activity activity = context instanceof Activity ? (Activity) context : null;
                int i16 = c0Var.f370081j;
                int i17 = c0Var.f370082k;
                kotlin.jvm.internal.o.d(wVar3);
                HashMap mapH = c1.h(new oh5.l("key_enter_type", 2), new oh5.l("key_enter_scene", aVar2));
                y0 y0Var = new y0(0, 0L, 0.0f, 0, 12, null);
                r rVar = new r(c0Var);
                j0Var.getClass();
                j0Var.Ca(y0Var, rectB, rectB, activity, id6, i16, i17, wVar3, mapH, rVar);
            }
        }
        return f0.f319900a;
    }
}
