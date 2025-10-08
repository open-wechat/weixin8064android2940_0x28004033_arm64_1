package rg2;

import android.content.Intent;
import android.content.res.Configuration;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import dz0.qa;
import md2.j4;
import org.json.JSONException;
import pp2.e7;
import wq4.ac2;
import wq4.yb2;

/* loaded from: classes9.dex */
public final class l extends UIComponent {

    /* renamed from: d */
    public z1 f345735d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.c6i;
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x00e8  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBeforeFinish(android.content.Intent r29) {
        /*
            Method dump skipped, instructions count: 1005
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.l.onBeforeFinish(android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        int i16;
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        z1 z1Var = this.f345735d;
        if (z1Var == null) {
            kotlin.jvm.internal.o.o("liveFriendsCallback");
            throw null;
        }
        StringBuilder sb6 = new StringBuilder("onConfigurationChanged orientation: ");
        sb6.append(newConfig.orientation);
        sb6.append(" rv: ");
        FinderParentRecyclerView finderParentRecyclerView = z1Var.f345881j;
        if (finderParentRecyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        sb6.append(finderParentRecyclerView.getWidth());
        sb6.append(" ui: ");
        pg pgVarA = qg.a(a3.f181960a);
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        sb6.append(i17);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", sb6.toString(), null);
        FinderParentRecyclerView finderParentRecyclerView2 = z1Var.f345881j;
        if (finderParentRecyclerView2 != null) {
            finderParentRecyclerView2.post(new f1(newConfig, z1Var));
        } else {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:449:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x0894  */
    /* JADX WARN: Removed duplicated region for block: B:693:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x099a  */
    /* JADX WARN: Removed duplicated region for block: B:727:0x0ac1  */
    /* JADX WARN: Removed duplicated region for block: B:730:0x0aca  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x0ad9  */
    /* JADX WARN: Removed duplicated region for block: B:746:0x0b68  */
    /* JADX WARN: Removed duplicated region for block: B:770:0x0ba9  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r53) {
        /*
            Method dump skipped, instructions count: 2990
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.l.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("NearbyLiveSquareTabUIC", "onDestroy() tab:null", null);
        z1 z1Var = this.f345735d;
        if (z1Var == null) {
            kotlin.jvm.internal.o.o("liveFriendsCallback");
            throw null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "onDestroy: ", null);
        z1Var.f345878h0.dead();
        z1Var.f345872e0.dead();
        z1Var.f345870d0.dead();
        z1Var.V.dead();
        z1Var.f345880i0.dead();
        z1Var.f345882j0.dead();
        boolean z16 = true;
        kotlinx.coroutines.y0.e(z1Var.f345871e, null, 1, null);
        kotlinx.coroutines.y0.e(z1Var.f345873f, null, 1, null);
        Intent intent = z1Var.f345863a.getIntent();
        boolean z17 = (intent != null ? (Intent) intent.getParcelableExtra("KEY_ENTER_LIVE_PARAM_INTENT_DATA") : null) != null;
        String cacheBusinessKey = z1Var.R;
        if (!z17 && !kotlin.jvm.internal.o.b(cacheBusinessKey, "closeGuidePreload") && !kotlin.jvm.internal.o.b(cacheBusinessKey, "liveEndPage")) {
            z16 = false;
        }
        if (!z16) {
            b bVar = b.f345652a;
            ac2 ac2Var = z1Var.f345901y;
            yb2 yb2Var = ac2Var != null ? (yb2) ac2Var.getCustom(16) : null;
            if (j4.f304079a.E()) {
                x52.c2 c2Var = x52.c2.f420104a;
                oh5.g gVar = x52.c2.f420106c;
                if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() != -1 && yb2Var != null) {
                    yb2Var.set(2, Integer.valueOf(((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue()));
                }
                oh5.g gVar2 = x52.c2.f420107d;
                if (((Number) ((o32.g) ((oh5.n) gVar2).getValue()).p()).intValue() != -1 && yb2Var != null) {
                    yb2Var.set(3, Integer.valueOf(((Number) ((o32.g) ((oh5.n) gVar2).getValue()).p()).intValue()));
                }
                oh5.g gVar3 = x52.c2.f420108e;
                if (((Number) ((o32.g) ((oh5.n) gVar3).getValue()).p()).intValue() != -1 && yb2Var != null) {
                    yb2Var.set(4, Integer.valueOf(((Number) ((o32.g) ((oh5.n) gVar3).getValue()).p()).intValue()));
                }
                oh5.g gVar4 = x52.c2.f420109f;
                if (((Number) ((o32.g) ((oh5.n) gVar4).getValue()).p()).intValue() != -1 && yb2Var != null) {
                    yb2Var.set(5, Integer.valueOf(((Number) ((o32.g) ((oh5.n) gVar4).getValue()).p()).intValue()));
                }
            }
            StringBuilder sb6 = new StringBuilder("updateExitEntranceDataInterval client_max_cache_time: ");
            sb6.append(yb2Var != null ? Integer.valueOf(yb2Var.getInteger(2)) : null);
            sb6.append(" client_samll_refresh_max_time: ");
            sb6.append(yb2Var != null ? Integer.valueOf(yb2Var.getInteger(3)) : null);
            sb6.append(" reddot_to_square_client_samll_refresh_max_time: ");
            sb6.append(yb2Var != null ? Integer.valueOf(yb2Var.getInteger(4)) : null);
            sb6.append(" reddot_to_live_client_samll_refresh_max_time: ");
            sb6.append(yb2Var != null ? Integer.valueOf(yb2Var.getInteger(5)) : null);
            sb6.append(' ');
            com.tencent.mm.sdk.platformtools.m2.j("CacheUtils", sb6.toString(), null);
            if (yb2Var != null) {
                b.f345656e = yb2Var.getInteger(2) > 0 ? yb2Var.getInteger(2) * 1000 : ((Number) a20.f118939a.u0().p()).intValue();
            }
            z1Var.D(z1Var.q());
            if (!kotlin.jvm.internal.o.b(z1Var.q(), "7312+0+messageNotify+0") && wk5.n0.A(z1Var.q(), "7312+0+messageNotify+0", false, 2, null)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "onDestroy: duplicate update message notify cache, preloadKey=" + z1Var.q(), null);
                z1Var.D("7312+0+messageNotify+0");
            }
        }
        fg2.i0 i0Var = z1Var.f345898v;
        if (i0Var != null) {
            i0Var.o();
        }
        z1Var.F = null;
        kotlin.jvm.internal.o.g(cacheBusinessKey, "cacheBusinessKey");
        jq1.d dVarA = jq1.c.f282100b.a().a("7312+0+" + cacheBusinessKey + "+0");
        zg2.j jVar = dVarA instanceof zg2.j ? (zg2.j) dVarA : null;
        if (jVar != null) {
            jVar.g();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        String string;
        super.onPause();
        z1 z1Var = this.f345735d;
        if (z1Var == null) {
            kotlin.jvm.internal.o.o("liveFriendsCallback");
            throw null;
        }
        fg2.i0 i0Var = z1Var.f345898v;
        if (i0Var != null) {
            i0Var.m();
        }
        fg2.i0 i0Var2 = z1Var.f345898v;
        if (i0Var2 != null) {
            y00.i0.a(i0Var2, null, 1, null);
        }
        v2.f345841b = null;
        z1Var.F = ((f12.a1) ((qa) bv4.n0.c(qa.class))).Ka();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "recordCurNoticeStatus lastNoticeSnapshot:" + z1Var.F, null);
        e7 e7Var = (e7) bv4.n0.c(e7.class);
        MMActivity mMActivity = z1Var.f345863a;
        int iHashCode = mMActivity.hashCode();
        MMFinderUI mMFinderUI = mMActivity instanceof MMFinderUI ? (MMFinderUI) mMActivity : null;
        if (mMFinderUI == null || (string = Integer.valueOf(mMFinderUI.getA()).toString()) == null) {
            string = "";
        }
        ((f12.a2) e7Var).da(iHashCode, "LiveSquare", string);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        String string;
        tg2.h hVar;
        z1 z1Var = this.f345735d;
        if (z1Var == null) {
            kotlin.jvm.internal.o.o("liveFriendsCallback");
            throw null;
        }
        fg2.i0 i0Var = z1Var.f345898v;
        if (i0Var != null) {
            i0Var.g();
        }
        String str = z1Var.F;
        if (str != null) {
            String strKa = ((f12.a1) ((qa) bv4.n0.c(qa.class))).Ka();
            if (!x8.D0(str, strKa) && (hVar = z1Var.f345889n) != null) {
                hVar.notifyDataSetChanged();
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "checkNoticeStatus lastNoticeSnapshot:" + str + " newSnapshot:" + strKa, null);
        }
        bv4.m mVarC = bv4.n0.c(e7.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        e7 e7Var = (e7) mVarC;
        MMActivity mMActivity = z1Var.f345863a;
        int iHashCode = mMActivity.hashCode();
        MMFinderUI mMFinderUI = mMActivity instanceof MMFinderUI ? (MMFinderUI) mMActivity : null;
        if (mMFinderUI == null || (string = Integer.valueOf(mMFinderUI.getA()).toString()) == null) {
            string = "";
        }
        Window window = mMActivity.getWindow();
        kotlin.jvm.internal.o.f(window, "getWindow(...)");
        ((f12.a2) e7Var).aa(iHashCode, "LiveSquare", string, mMActivity, window, 0L, 0L);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        if (this.f345735d != null) {
            return;
        }
        kotlin.jvm.internal.o.o("liveFriendsCallback");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        if (this.f345735d != null) {
            return;
        }
        kotlin.jvm.internal.o.o("liveFriendsCallback");
        throw null;
    }
}
