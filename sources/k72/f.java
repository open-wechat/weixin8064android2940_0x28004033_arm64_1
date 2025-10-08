package k72;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.live.view.BaseLivePluginLayout;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.widget.p7;
import com.tencent.mm.plugin.finder.live.widget.u7;
import com.tencent.mm.plugin.finder.live.widget.v6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import md2.k4;
import od2.o1;
import qb2.dd;
import qb2.e4;
import qb2.ee;
import qb2.nc;
import zd2.e6;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class f extends d72.b implements d72.e {

    /* renamed from: m */
    public o1 f286761m;

    /* renamed from: n */
    public u7 f286762n;

    /* renamed from: o */
    public p7 f286763o;

    /* renamed from: p */
    public v6 f286764p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // d72.e
    public void L1(boolean z16, int i16) {
        p7 p7Var = this.f286763o;
        if (p7Var != null) {
            p7Var.Q(i16);
        }
    }

    public final void N3() {
        u7 u7Var = this.f286762n;
        if (u7Var != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.h(u7Var, false, 1, null);
        }
        p7 p7Var = this.f286763o;
        if (p7Var != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.h(p7Var, false, 1, null);
        }
    }

    public final void O3(boolean z16, i62.f fVar) {
        if (!((v0) business(v0.class)).W4()) {
            ((e6) business(e6.class)).f443754i.postValue(Boolean.valueOf(z16));
            Q3(z16);
            return;
        }
        nc ncVar = nc.f334681a;
        Object obj = this.f208501e;
        dd ddVarJ = ncVar.j(obj instanceof BaseLivePluginLayout ? (BaseLivePluginLayout) obj : null);
        if (ddVarJ != null) {
            dd.a(ddVarJ, ((x0) business(x0.class)).f444317q.getLong(0), ((x0) business(x0.class)).f444313m, ((v0) business(v0.class)).f444195p, 32768L, 0, fVar, 16, null);
        }
    }

    public final void P3(ee musicItem) {
        kotlin.jvm.internal.o.g(musicItem, "musicItem");
        qb2.s sVar = ((e6) business(e6.class)).f443751f;
        androidx.lifecycle.j0 j0Var = sVar.f334878a;
        try {
            if (musicItem.f334313c != 3) {
                musicItem.f334313c = 3;
                musicItem.f334316f = true;
                musicItem.f334318h = "";
                j0Var.postValue(-1);
            }
        } catch (Exception e16) {
            j42.c.a(e16, "FinderLiveAnchorMusicData playsongItem");
        }
        m2.j("FinderLiveAnchorMusicData", "resumesongItem " + musicItem + " songId size:" + sVar.f334879b.size() + ", curPlayPos:" + j0Var, null);
        jd2.d.a(jd2.d.f279352a, B3(), musicItem.f334311a, 2, ((x0) business(x0.class)).f444313m, ((x0) business(x0.class)).f444317q.getLong(0), ((v0) business(v0.class)).f444185n, null, 64, null);
    }

    public final void Q3(boolean z16) {
        if (z16) {
            k4 k4Var = k4.f304092a;
            tb2.e liveRoomData = getStore().getLiveRoomData();
            if (liveRoomData != null) {
                v0 v0Var = (v0) liveRoomData.a(v0.class);
                int i16 = v0Var.f444195p;
                Pattern pattern = ah0.v.f3296a;
                v0Var.n5(i16 | 32768);
            }
        } else {
            k4 k4Var2 = k4.f304092a;
            tb2.e liveRoomData2 = getStore().getLiveRoomData();
            if (liveRoomData2 != null) {
                v0 v0Var2 = (v0) liveRoomData2.a(v0.class);
                int i17 = v0Var2.f444195p;
                Pattern pattern2 = ah0.v.f3296a;
                v0Var2.n5(i17 & (-32769));
            }
        }
        o1 o1Var = this.f286761m;
        if (o1Var != null) {
            o1Var.y(z16);
        }
    }

    public final void R3(boolean z16) {
        v6 v6Var = this.f286764p;
        if (v6Var != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.J(v6Var, null, false, 0, 7, null);
            View view = v6Var.V;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "showLoadingView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "showLoadingView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ConstraintLayout constraintLayout = v6Var.Y;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            View view2 = v6Var.f113395l1;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "showLoadingView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "showLoadingView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            FrameLayout frameLayout = v6Var.N;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            WxRecyclerView wxRecyclerView = v6Var.f113397p1;
            if (wxRecyclerView != null) {
                wxRecyclerView.setVisibility(8);
            }
            ProgressBar progressBar = v6Var.f113404y0;
            if (progressBar == null) {
                return;
            }
            progressBar.setVisibility(0);
        }
    }

    public final void S3(boolean z16) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        R3(true);
        if (!z16) {
            e eVar = new e(this);
            if (C3() == null) {
                eVar.invoke(0);
                return;
            }
            dd ddVarC3 = C3();
            if (ddVarC3 != null) {
                ((e4) ddVarC3).O(np2.c.e(B3()), ((x0) business(x0.class)).f444313m, new c(this, eVar));
                return;
            }
            return;
        }
        if (((e6) business(e6.class)).f443751f.f334879b.size() <= 0) {
            v6 v6Var = this.f286764p;
            if (v6Var != null) {
                v6Var.R(true);
                return;
            }
            return;
        }
        if (((v0) business(v0.class)).W4()) {
            v6 v6Var2 = this.f286764p;
            if (v6Var2 != null && (frameLayout = v6Var2.f113396p0) != null) {
                frameLayout.setVisibility(0);
            }
        } else {
            v6 v6Var3 = this.f286764p;
            if (v6Var3 != null && (frameLayout2 = v6Var3.f113396p0) != null) {
                frameLayout2.setVisibility(8);
            }
        }
        v6 v6Var4 = this.f286764p;
        if (v6Var4 != null) {
            v6Var4.S(((e6) business(e6.class)).f443751f.f334879b);
        }
        o1 o1Var = this.f286761m;
        if (o1Var != null) {
            o1Var.A(true);
        }
    }

    public final void T3() {
        S3(false);
        if (nc.f334681a.x()) {
            xc2.e.b(xc2.e.f422337a, "anchorlive.bottom.music.song", false, false, 6, null);
        } else {
            xc2.e.b(xc2.e.f422337a, "startlive.bottom.music.song", false, false, 6, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001e  */
    @Override // d72.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onBackPress() {
        /*
            r4 = this;
            com.tencent.mm.plugin.finder.live.widget.v6 r0 = r4.f286764p
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L1e
            com.tencent.mm.ui.widget.dialog.v1 r0 = r0.f198375d
            if (r0 == 0) goto Le
            android.view.ViewGroup r0 = r0.C
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L1e
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L19
            r0 = r2
            goto L1a
        L19:
            r0 = r3
        L1a:
            if (r0 != r2) goto L1e
            r0 = r2
            goto L1f
        L1e:
            r0 = r3
        L1f:
            if (r0 == 0) goto L29
            com.tencent.mm.plugin.finder.live.widget.v6 r0 = r4.f286764p
            if (r0 == 0) goto L28
            com.tencent.mm.plugin.finder.live.widget.d0.h(r0, r3, r2, r1)
        L28:
            return r2
        L29:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: k72.f.onBackPress():boolean");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveEnd() {
        super.onLiveEnd();
        ((e6) business(e6.class)).f443756n.clear();
        ee eeVarC = ((e6) business(e6.class)).f443751f.c();
        Integer num = (Integer) ((e6) business(e6.class)).f443751f.f334878a.getValue();
        if (eeVarC == null || num == null) {
            return;
        }
        P3(eeVarC);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ((e6) business(e6.class)).f443753h.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new d(this));
        m2.j("FinderLiveAnchorMusicSingSongController", "initView", null);
        this.f286762n = new u7(B3(), getStore().getLiveRoomData(), this);
        this.f286763o = new p7(B3(), getStore().getLiveRoomData(), this);
        this.f286764p = new v6(B3(), getStore().getLiveRoomData(), this);
        this.f286761m = new o1(getStore().getLiveRoomData(), B3());
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        N3();
    }
}
