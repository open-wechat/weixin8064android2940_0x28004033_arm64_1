package qb2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.List;
import wq4.a22;

/* loaded from: classes3.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final k0 f334519d = new k0();

    public k0() {
        super(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    @Override // di5.a
    public Object invoke() {
        zc2.g gVar;
        ?? arrayList;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null && (gVar = (zc2.g) liveRoomControllerStore.controller(zc2.g.class)) != null) {
            if (((zd2.v0) gVar.business(zd2.v0.class)).Q) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShortcutWordingController", "isAssistant, ignore", null);
            } else {
                ad2.c cVarA = ad2.c.f2524b.a((a22) ph5.n0.X(((zd2.v0) gVar.business(zd2.v0.class)).Y3));
                synchronized (gVar.f443533m) {
                    gVar.f443533m.clear();
                    List list = gVar.f443533m;
                    ArrayList arrayList2 = cVarA.f2525a;
                    if (arrayList2 != null) {
                        arrayList = new ArrayList();
                        for (Object obj : arrayList2) {
                            Integer num = ((ad2.d) obj).f2527b;
                            if (num != null && num.intValue() == 3) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        arrayList = ph5.p0.f327427d;
                    }
                    list.addAll(arrayList);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShortcutWordingController", "shortCutWordingList.count:" + gVar.f443533m.size(), null);
                }
                gVar.f443536p = -1;
                if (!gVar.f443537q && gVar.P3() != 0) {
                    gVar.f443537q = true;
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShortcutWordingController", "startAutoLooping", null);
                    gVar.R3();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
