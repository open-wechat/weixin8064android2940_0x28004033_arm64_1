package p62;

import android.content.Context;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.mm.plugin.finder.feed.ui.FinderGameLivePostUI;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import qb2.be;
import qb2.dd;
import qb2.nc;
import wq4.j47;
import wq4.lg1;
import wq4.su1;

/* loaded from: classes3.dex */
public final class p1 implements j0 {

    /* renamed from: d */
    public final View f325031d;

    /* renamed from: e */
    public final tb2.e f325032e;

    /* renamed from: f */
    public final aj0.c f325033f;

    /* renamed from: g */
    public final com.tencent.mm.plugin.finder.live.plugin.i f325034g;

    /* renamed from: h */
    public k0 f325035h;

    /* renamed from: i */
    public od2.l f325036i;

    /* renamed from: m */
    public su1 f325037m;

    /* renamed from: n */
    public kotlinx.coroutines.q2 f325038n;

    /* renamed from: o */
    public final int f325039o;

    /* renamed from: p */
    public final int f325040p;

    /* renamed from: q */
    public long f325041q;

    /* renamed from: r */
    public final oh5.g f325042r;

    public p1(View rootView, tb2.e liveData, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f325031d = rootView;
        this.f325032e = liveData;
        this.f325033f = statusMonitor;
        this.f325034g = basePlugin;
        this.f325039o = 1000;
        this.f325040p = 1001;
        this.f325042r = oh5.h.a(new h1(this));
    }

    public static Object t(p1 p1Var, int i16, Integer num, lg1 lg1Var, int i17, Continuation continuation, int i18, Object obj) {
        if ((i18 & 8) != 0) {
            i17 = ((zd2.v0) p1Var.f325032e.a(zd2.v0.class)).f444242w4;
        }
        return p1Var.s(i16, num, lg1Var, i17, continuation);
    }

    @Override // p62.l0
    public void M(boolean z16, j47 j47Var, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        tb2.e eVar = this.f325032e;
        LinkedList linkedListG = ((zd2.v0) eVar.a(zd2.v0.class)).N3().g(z16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicPresenter", "loadMoreData loadAll:" + z16 + " udpateMusicList:" + linkedListG, null);
        if (!(linkedListG.isEmpty())) {
            com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f325034g;
            if (iVar.V0() != null) {
                dd ddVarV0 = iVar.V0();
                if (ddVarV0 != null) {
                    long j16 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
                    byte[] bArr = ((zd2.x0) eVar.a(zd2.x0.class)).f444314n;
                    Context context = this.f325031d.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    ((qb2.e4) ddVarV0).L(j16, bArr, np2.c.e(context), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, 1, linkedListG, new r0(this, callback));
                    return;
                }
                return;
            }
        }
        callback.invoke(0);
    }

    public final com.tencent.mm.sdk.platformtools.q3 c() {
        return (com.tencent.mm.sdk.platformtools.q3) ((oh5.n) this.f325042r).getValue();
    }

    public final boolean e() {
        View view = this.f325031d;
        if (view.getContext() instanceof FinderGameLivePostUI) {
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!((com.tencent.mm.plugin.finder.live.viewmodel.a1) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.live.viewmodel.a1.class)).K3()) {
                return true;
            }
        }
        return false;
    }

    public void f(be musicItem, int i16) {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarX0;
        kotlin.jvm.internal.o.g(musicItem, "musicItem");
        this.f325037m = null;
        md2.k4 k4Var = md2.k4.f304092a;
        tb2.e eVar = this.f325032e;
        if (k4Var.w1(eVar)) {
            ld2.u.n(this.f325034g, null, null, new w0(this, musicItem, null), 3, null);
        } else {
            ei0.v0 v0VarF = nc.f334681a.f();
            if (v0VarF != null) {
                StringBuilder sb6 = new StringBuilder("pauseBgMusic path:");
                TXAudioEffectManager.AudioMusicParam audioMusicParam = v0VarF.L;
                sb6.append(audioMusicParam != null ? audioMusicParam.path : null);
                sb6.append(", publish:");
                TXAudioEffectManager.AudioMusicParam audioMusicParam2 = v0VarF.L;
                sb6.append(audioMusicParam2 != null ? Boolean.valueOf(audioMusicParam2.publish) : null);
                sb6.append(", loopCount:");
                TXAudioEffectManager.AudioMusicParam audioMusicParam3 = v0VarF.L;
                sb6.append(audioMusicParam3 != null ? Integer.valueOf(audioMusicParam3.loopCount) : null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCore", sb6.toString(), null);
                TXAudioEffectManager.AudioMusicParam audioMusicParam4 = v0VarF.L;
                if (audioMusicParam4 != null) {
                    v0VarF.R().getAudioEffectManager().pausePlayMusic(audioMusicParam4.f27776id);
                    v0VarF.N = false;
                }
            }
            if (e() && (k0VarX0 = this.f325034g.X0()) != null) {
                ld2.u.o(k0VarX0, null, null, new x0(this, musicItem, null), 3, null);
            }
        }
        ((zd2.v0) eVar.a(zd2.v0.class)).N3().i(musicItem, i16);
        a4 a4Var = a4.f324613a;
        boolean zW4 = ((zd2.v0) eVar.a(zd2.v0.class)).W4();
        yc2.q2[] q2VarArr = yc2.q2.f434343d;
        a4Var.a(zW4, 9, ((zd2.v0) eVar.a(zd2.v0.class)).N3().e());
    }

    public void i(be musicItem, int i16, boolean z16) {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarX0;
        kotlin.jvm.internal.o.g(musicItem, "musicItem");
        su1 su1Var = this.f325037m;
        su1 su1Var2 = musicItem.f334206a;
        boolean z17 = !(su1Var != null && qb2.q.d(su1Var, su1Var2));
        this.f325037m = su1Var2;
        StringBuilder sb6 = new StringBuilder("playMusic ");
        sb6.append(musicItem);
        sb6.append(", forcePlay:");
        sb6.append(z16);
        sb6.append(", stack:");
        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicPresenter", sb6.toString(), null);
        if (md2.k4.f304092a.w1(this.f325032e)) {
            nc.f334681a.J(musicItem, i16, z16, new b1(this, z17, musicItem));
            return;
        }
        nc.f334681a.J(musicItem, i16, z16, null);
        if (!e() || (k0VarX0 = this.f325034g.X0()) == null) {
            return;
        }
        ld2.u.o(k0VarX0, null, null, new c1(this, z17, musicItem, null), 3, null);
    }

    @Override // p62.l0
    public boolean i1(int i16, j47 j47Var) {
        tb2.e eVar = this.f325032e;
        int size = ((zd2.v0) eVar.a(zd2.v0.class)).N3().f334755f.size();
        return size < ((zd2.v0) eVar.a(zd2.v0.class)).N3().f334754e.size() && i16 >= 0 && i16 >= size + (-25);
    }

    public void k(be musicItem, int i16) {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarX0;
        kotlin.jvm.internal.o.g(musicItem, "musicItem");
        this.f325037m = musicItem.f334206a;
        md2.k4 k4Var = md2.k4.f304092a;
        tb2.e eVar = this.f325032e;
        if (k4Var.w1(eVar)) {
            ld2.u.n(this.f325034g, null, null, new e1(this, musicItem, null), 3, null);
        } else {
            ei0.v0 v0VarF = nc.f334681a.f();
            if (v0VarF != null) {
                StringBuilder sb6 = new StringBuilder("resumeBgMusic path:");
                TXAudioEffectManager.AudioMusicParam audioMusicParam = v0VarF.L;
                sb6.append(audioMusicParam != null ? audioMusicParam.path : null);
                sb6.append(", publish:");
                TXAudioEffectManager.AudioMusicParam audioMusicParam2 = v0VarF.L;
                sb6.append(audioMusicParam2 != null ? Boolean.valueOf(audioMusicParam2.publish) : null);
                sb6.append(", loopCount:");
                TXAudioEffectManager.AudioMusicParam audioMusicParam3 = v0VarF.L;
                sb6.append(audioMusicParam3 != null ? Integer.valueOf(audioMusicParam3.loopCount) : null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCore", sb6.toString(), null);
                TXAudioEffectManager.AudioMusicParam audioMusicParam4 = v0VarF.L;
                if (audioMusicParam4 != null) {
                    v0VarF.R().getAudioEffectManager().resumePlayMusic(audioMusicParam4.f27776id);
                    v0VarF.N = true;
                }
            }
            if (e() && (k0VarX0 = this.f325034g.X0()) != null) {
                ld2.u.o(k0VarX0, null, null, new f1(this, musicItem, null), 3, null);
            }
        }
        qb2.p pVarN3 = ((zd2.v0) eVar.a(zd2.v0.class)).N3();
        pVarN3.getClass();
        if (musicItem.f334207b != 1) {
            musicItem.f334207b = 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", "resumeMusicItem " + musicItem + " songId size:" + pVarN3.f334754e.size() + ", musicList id size:" + pVarN3.f334755f.size() + ", pos:" + i16 + ", curPlayPos:" + pVarN3.f334753d, null);
    }

    public void n(int i16, boolean z16) {
        boolean zW1 = md2.k4.f304092a.w1(this.f325032e);
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        if (zW1 && z16) {
            kotlinx.coroutines.q2 q2Var = this.f325038n;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            this.f325038n = kotlinx.coroutines.l.d(h2Var, null, null, new j1(this, i16, null), 3, null);
            return;
        }
        if (e() && z16) {
            kotlinx.coroutines.q2 q2Var2 = this.f325038n;
            if (q2Var2 != null) {
                kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
            }
            this.f325038n = kotlinx.coroutines.l.d(h2Var, null, null, new l1(this, i16, null), 3, null);
        }
        ei0.v0 v0VarF = nc.f334681a.f();
        if (v0VarF != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCore", "setMusicVolume level:" + i16, null);
            if (i16 < 0) {
                i16 = 0;
            }
            if (i16 > 100) {
                i16 = 100;
            }
            v0VarF.f221495p0 = i16;
            v0VarF.f221512x0 = true;
            v0VarF.R().getAudioEffectManager().setAllMusicVolume(v0VarF.f221495p0);
        }
    }

    public void o() {
        com.tencent.mm.plugin.finder.live.widget.u5 u5Var;
        tb2.e eVar = this.f325032e;
        ArrayList arrayList = ((zd2.v0) eVar.a(zd2.v0.class)).N3().f334755f;
        if (((zd2.v0) eVar.a(zd2.v0.class)).N3().f334754e.isEmpty()) {
            k0 k0Var = this.f325035h;
            if (k0Var != null) {
                ((q1) k0Var).a(true);
                return;
            }
            return;
        }
        if (!arrayList.isEmpty()) {
            k0 k0Var2 = this.f325035h;
            if (k0Var2 != null) {
                ((q1) k0Var2).e(arrayList);
            }
            od2.l lVar = this.f325036i;
            if (lVar != null) {
                lVar.v(true);
                return;
            }
            return;
        }
        l0.w0(this, false, null, new p0(this), 3, null);
        k0 k0Var3 = this.f325035h;
        if (k0Var3 == null || (u5Var = ((q1) k0Var3).f325072i) == null) {
            return;
        }
        com.tencent.mm.plugin.finder.live.widget.d0.J(u5Var, null, true, (int) (nk.b(u5Var.f111497e).y * 0.75f), 1, null);
        View view = u5Var.P;
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = u5Var.T;
        if (view2 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = u5Var.U;
        if (view3 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        WxRecyclerView wxRecyclerView = u5Var.f113281y0;
        if (wxRecyclerView != null) {
            wxRecyclerView.setVisibility(8);
        }
        ProgressBar progressBar = u5Var.f113280x0;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        u5Var.Q(false);
    }

    @Override // gj2.a
    public void onDetach() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicPresenter", "onDetach", null);
        c().removeCallbacksAndMessages(null);
    }

    public void r() {
        ei0.v0 v0VarF = nc.f334681a.f();
        if (v0VarF != null) {
            v0VarF.A0();
        }
        this.f325037m = null;
        qb2.p pVarN3 = ((zd2.v0) this.f325032e.a(zd2.v0.class)).N3();
        be beVarD = pVarN3.d();
        int i16 = pVarN3.f334753d;
        pVarN3.getClass();
        if (!(beVarD != null && beVarD.f334207b == 3) && beVarD != null) {
            beVarD.f334207b = 3;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", "stopMusicItem " + beVarD + " songId size:" + pVarN3.f334754e.size() + ", musicList id size:" + pVarN3.f334755f.size() + ", pos:" + i16 + ", curPlayPos:" + pVarN3.f334753d, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object s(int r18, java.lang.Integer r19, wq4.lg1 r20, int r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p62.p1.s(int, java.lang.Integer, wq4.lg1, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
