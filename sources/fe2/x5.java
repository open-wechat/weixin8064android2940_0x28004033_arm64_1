package fe2;

import android.os.SystemClock;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.plugin.finder.live.plugin.m6;
import com.tencent.mm.plugin.finder.live.plugin.n6;
import com.tencent.mm.plugin.finder.live.plugin.sg;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import com.tencent.mm.plugin.finder.live.widget.k30;
import com.tencent.mm.plugin.finder.live.widget.v30;
import com.tencent.wcdb.core.Database;
import dl.ka;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import zd2.q6;

/* loaded from: classes3.dex */
public final class x5 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final String f228384d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f228385e;

    public x5(l5 pluginLayout, String tag, tb2.e liveData) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f228384d = tag;
        this.f228385e = new WeakReference(pluginLayout);
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        n6 n6Var;
        l5 l5Var = (l5) this.f228385e.get();
        String str = this.f228384d;
        boolean z16 = false;
        if (l5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "VisitorTimerCallbackImpl onTimerExpired curPluginLayout is empty!", null);
            return false;
        }
        sg sgVar = l5Var.f228190p;
        ld0 ld0Var = l5Var.f228200s0;
        if (sgVar != null && sgVar.u0() == 0) {
            if (((zd2.v0) l5Var.c(zd2.v0.class)).Q3) {
                za0 za0Var = l5Var.f228187o;
                if (!(za0Var != null && za0Var.u0() == 0)) {
                    return true;
                }
            }
            LinkedList linkedList = new LinkedList();
            boolean z17 = ((zd2.x0) l5Var.c(zd2.x0.class)).N3() && ((zd2.v0) l5Var.c(zd2.v0.class)).J1 > 0 && ((ae2.j) l5Var.c(ae2.j.class)).f2644g;
            md2.k4 k4Var = md2.k4.f304092a;
            if (k4Var.g2(l5Var.f389186a)) {
                linkedList.add(new oh5.l(6, null));
            } else if (((zd2.x0) l5Var.c(zd2.x0.class)).f4()) {
                linkedList.add(new oh5.l(3, null));
            } else {
                oh5.l lVar = new oh5.l(2, null);
                oh5.l lVar2 = new oh5.l(3, null);
                oh5.l lVar3 = new oh5.l(4, null);
                linkedList.add(lVar);
                if (((q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) l5Var.c(zd2.z0.class)).f444372s).getValue()).f444036i || ((zd2.v0) l5Var.c(zd2.v0.class)).Q) {
                    linkedList.add(lVar2);
                }
                if (((zd2.v0) l5Var.c(zd2.v0.class)).f444145f3 && ((zd2.v0) l5Var.c(zd2.v0.class)).a4() && (((q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) l5Var.c(zd2.z0.class)).f444372s).getValue()).f444036i || k4Var.I0(((zd2.x0) l5Var.c(zd2.x0.class)).f444317q) > 0)) {
                    linkedList.add(lVar3);
                }
                if (z17) {
                    linkedList.add(new oh5.l(7, null));
                    if (linkedList.size() >= 4) {
                        linkedList.remove(lVar);
                    }
                }
                z16 = false;
            }
            sgVar.z1(linkedList, z16, z16);
        }
        n6 n6Var2 = l5Var.G;
        if ((n6Var2 != null && n6Var2.u0() == 0) && (n6Var = l5Var.G) != null) {
            ah0.v.V(new m6(n6Var, ((zd2.v0) l5Var.c(zd2.v0.class)).f444259z1));
        }
        if (ld0Var != null) {
            v30 v30Var = ld0Var.f107313z;
            if (v30Var.f3734d.getVisibility() == 0) {
                long j16 = ((zd2.v0) ld0Var.P0(zd2.v0.class)).f444259z1;
                v30Var.getClass();
                v30Var.f3734d.post(new k30(v30Var, j16));
            }
        }
        if (((zd2.v0) l5Var.c(zd2.v0.class)).f444176l2 <= 0) {
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - ((zd2.v0) l5Var.c(zd2.v0.class)).f444176l2;
        if (jElapsedRealtime < xd2.n.f422704o || !((zd2.v0) l5Var.c(zd2.v0.class)).W4()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "visitor join time:" + ((zd2.v0) l5Var.c(zd2.v0.class)).f444176l2 + ",watch live duration:" + jElapsedRealtime + '!', null);
        ((zd2.v0) l5Var.c(zd2.v0.class)).L6(Database.DictDefaultMatchValue);
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        long j17 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0);
        ka kaVar = feedUpdateEvent.f51600g;
        kaVar.f213389a = j17;
        kaVar.f213390b = 21;
        feedUpdateEvent.e();
        return true;
    }
}
