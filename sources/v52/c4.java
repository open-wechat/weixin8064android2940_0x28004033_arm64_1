package v52;

import android.content.Context;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager;
import com.tencent.mm.plugin.finder.live.view.FinderLiveRecyclerView;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import java.util.Map;
import java.util.Set;
import x52.nl;

/* loaded from: classes3.dex */
public final class c4 implements i42.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378433a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderLiveRecyclerView f378434b;

    public c4(FinderLiveViewCallback finderLiveViewCallback, FinderLiveRecyclerView finderLiveRecyclerView) {
        this.f378433a = finderLiveViewCallback;
        this.f378434b = finderLiveRecyclerView;
    }

    @Override // i42.c
    public void a(RecyclerView recyclerView, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        FinderLiveViewCallback finderLiveViewCallback = this.f378433a;
        if (finderLiveViewCallback.L) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "selectItemView onPageSelected position:" + i16, null);
        fk2.k1.e(fk2.k1.f230394a, false, finderLiveViewCallback.E, 1, null);
        xh0.d0.H.b("LiveOnPageSelected", SystemClock.elapsedRealtime());
        finderLiveViewCallback.G = false;
        finderLiveViewCallback.E = false;
    }

    @Override // i42.c
    public void b(RecyclerView recyclerView, int i16) {
        xd2.m mVarY;
        int i17;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        FinderLiveViewCallback finderLiveViewCallback = this.f378433a;
        if (finderLiveViewCallback.L) {
            return;
        }
        if (finderLiveViewCallback.f105644f.isFinishing() || finderLiveViewCallback.f105658w) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "onPageScrollStateChanged return with activity finish", null);
            ah0.z.a(np2.b.f313277b, "onPageScrollStateChangedWhenActivityFinish", false, null, null, false, false, null, 124, null);
            return;
        }
        if (i16 == 1) {
            finderLiveViewCallback.f105641J = true;
            nl nlVar = nl.f420402a;
            if (((Number) ((o32.g) ((oh5.n) nl.J3).getValue()).p()).intValue() == 1) {
                fk2.k1.f230401h = false;
                fk2.j1 j1Var = fk2.k1.f230397d;
                if (j1Var != null) {
                    j1Var.f230379g = SystemClock.elapsedRealtime();
                }
                fk2.k1.f230396c = 2L;
            }
        }
        if (i16 == 0) {
            md2.k4 k4Var = md2.k4.f304092a;
            if (((Number) ((o32.g) ((oh5.n) nl.J3).getValue()).p()).intValue() == 1) {
                FinderLiveLayoutManager finderLiveLayoutManager = finderLiveViewCallback.f105653r;
                int iW = finderLiveLayoutManager != null ? finderLiveLayoutManager.w() : -1;
                FinderLiveLayoutManager finderLiveLayoutManager2 = finderLiveViewCallback.f105653r;
                int iY = finderLiveLayoutManager2 != null ? finderLiveLayoutManager2.y() : -1;
                if (finderLiveViewCallback.G) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "firstVisiblePos:" + iW + " lastVisiblePos:" + iY + " lastPlayPos: " + finderLiveViewCallback.F, null);
                    if (iW == iY && iW != (i17 = finderLiveViewCallback.F)) {
                        FinderLiveViewCallback.l(finderLiveViewCallback, i17);
                    }
                }
                if (iW == iY) {
                    androidx.recyclerview.widget.c2 adapter = finderLiveViewCallback.f105652q.getAdapter();
                    if ((adapter instanceof s1) && (mVarY = ((s1) adapter).y(iW)) != null) {
                        ni0.a aVar = ni0.b.T1;
                        long j16 = mVarY.f422690d.f64540e;
                        Set<Map.Entry> setEntrySet = ni0.b.U1.entrySet();
                        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
                        int i18 = 0;
                        for (Map.Entry entry : setEntrySet) {
                            if (((ni0.b) entry.getValue()).G1.f()) {
                                i18++;
                                Long l16 = (Long) entry.getKey();
                                if (l16 == null || l16.longValue() != j16) {
                                    ((ni0.b) entry.getValue()).O0(false);
                                }
                            }
                        }
                        if (i18 > 1) {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "playingCount more thran one playingCount:" + i18 + " liveId:" + mVarY.f422690d.f64540e, null);
                            ah0.z.a(np2.b.f313277b, "LivePlayingCountMoreThanOne", false, null, null, false, false, new m4(i18, mVarY), 60, null);
                        }
                    }
                }
            }
        }
    }

    @Override // i42.c
    public void c(RecyclerView recyclerView, int i16, float f16, int i17) throws Throwable {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        FinderLiveViewCallback finderLiveViewCallback = this.f378433a;
        if (finderLiveViewCallback.L) {
            return;
        }
        if (finderLiveViewCallback.f105644f.isFinishing() || finderLiveViewCallback.f105658w) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "ViewCallback onPageScrolled return with activity finish", null);
            return;
        }
        FinderLiveLayoutManager finderLiveLayoutManager = finderLiveViewCallback.f105653r;
        if (finderLiveLayoutManager != null) {
            int iW = finderLiveLayoutManager.w();
            int iY = finderLiveLayoutManager.y();
            md2.k4 k4Var = md2.k4.f304092a;
            boolean z16 = true;
            if (((Number) ((o32.g) ((oh5.n) nl.J3).getValue()).p()).intValue() == 1) {
                if (FinderLiveViewCallback.N != 0 && !finderLiveViewCallback.f105641J) {
                    z16 = false;
                }
                if (z16) {
                    if (iW != iY) {
                        int i18 = finderLiveViewCallback.H;
                        if (iW < i18) {
                            int i19 = finderLiveViewCallback.I;
                            if (iY < i19) {
                                FinderLiveViewCallback.l(finderLiveViewCallback, i19);
                            }
                            finderLiveViewCallback.F = iW;
                            FinderLiveViewCallback.g(finderLiveViewCallback, iW);
                            FinderLiveViewCallback.j(finderLiveViewCallback, finderLiveViewCallback.F);
                        } else if (iY > finderLiveViewCallback.I) {
                            if (iW > i18) {
                                FinderLiveViewCallback.l(finderLiveViewCallback, i18);
                            }
                            finderLiveViewCallback.F = iY;
                            FinderLiveViewCallback.g(finderLiveViewCallback, iY);
                            FinderLiveViewCallback.j(finderLiveViewCallback, finderLiveViewCallback.F);
                        }
                    } else if (finderLiveViewCallback.H == -1 && iW == 0) {
                        FinderLiveViewCallback.j(finderLiveViewCallback, 0);
                    }
                }
            }
            if (iW != iY && (iW < finderLiveViewCallback.H || iY > finderLiveViewCallback.I)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "notifyNewItemScroll firstVisiblePos:" + iW + ",lastVisiblePos:" + iY, null);
                Context context = finderLiveViewCallback.f105643e.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (!((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e) {
                    float dimensionPixelOffset = this.f378434b.getContext().getResources().getDimensionPixelOffset(R.dimen.f36506cn);
                    FinderLiveLayoutManager finderLiveLayoutManager2 = finderLiveViewCallback.f105653r;
                    View viewFindViewByPosition = finderLiveLayoutManager2 != null ? finderLiveLayoutManager2.findViewByPosition(iW) : null;
                    RoundCornerRelativeLayout roundCornerRelativeLayout = viewFindViewByPosition instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) viewFindViewByPosition : null;
                    if (roundCornerRelativeLayout != null) {
                        roundCornerRelativeLayout.c(0.0f, 0.0f, dimensionPixelOffset, dimensionPixelOffset);
                    }
                    FinderLiveLayoutManager finderLiveLayoutManager3 = finderLiveViewCallback.f105653r;
                    KeyEvent.Callback callbackFindViewByPosition = finderLiveLayoutManager3 != null ? finderLiveLayoutManager3.findViewByPosition(iY) : null;
                    RoundCornerRelativeLayout roundCornerRelativeLayout2 = callbackFindViewByPosition instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) callbackFindViewByPosition : null;
                    if (roundCornerRelativeLayout2 != null) {
                        roundCornerRelativeLayout2.c(dimensionPixelOffset, dimensionPixelOffset, 0.0f, 0.0f);
                    }
                }
            }
            finderLiveViewCallback.H = iW;
            finderLiveViewCallback.I = iY;
        }
    }
}
