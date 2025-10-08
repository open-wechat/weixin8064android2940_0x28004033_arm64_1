package kh2;

import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMProcessBar;
import d05.u;
import dh2.b;
import fg2.i0;
import fg2.s0;
import fh2.j;
import hh2.w;
import hh2.z;
import java.util.ArrayList;
import jh2.c;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.y0;
import vf2.k;

/* loaded from: classes9.dex */
public final class a extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public String f289502d;

    /* renamed from: e, reason: collision with root package name */
    public z f289503e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f289502d = "LiveStreamTabFragmentUIC";
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.azv;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        z zVar = this.f289503e;
        if (zVar == null) {
            o.o("liveThemeCallback");
            throw null;
        }
        zVar.G.dead();
        zVar.H.dead();
        zVar.I.dead();
        y0.e(zVar.f261698h, null, 1, null);
        y0.e(zVar.f261699i, null, 1, null);
        StringBuilder sb6 = new StringBuilder("onDestroy isManaualDestroy: ");
        sb6.append(zVar.f261716z);
        sb6.append(" pos: ");
        ih2.a aVar = zVar.f261693c;
        sb6.append(aVar.f270039a);
        m2.j(zVar.f261695e, sb6.toString(), null);
        if (!(zVar.f261716z && aVar.f270039a == 0)) {
            zVar.k();
        }
        i0 i0Var = zVar.D;
        if (i0Var != null) {
            i0Var.o();
        }
        zVar.f261715y = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        z zVar = this.f289503e;
        if (zVar == null) {
            o.o("liveThemeCallback");
            throw null;
        }
        boolean zIsPaused = zVar.f261691a.isPaused();
        m2.j(zVar.f261695e, "onPause: activityIsPause=" + zIsPaused, null);
        zVar.j("onPause", zIsPaused);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        z zVar = this.f289503e;
        if (zVar == null) {
            o.o("liveThemeCallback");
            throw null;
        }
        m2.j(zVar.f261695e, "onResume: ", null);
        zVar.c("onResume");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        if (this.f289503e != null) {
            return;
        }
        o.o("liveThemeCallback");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        z zVar = this.f289503e;
        if (zVar == null) {
            o.o("liveThemeCallback");
            throw null;
        }
        m2.j(zVar.f261695e, "onStop", null);
        zVar.j("onStop", true);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        boolean zF;
        super.onUserVisibleFocused();
        z zVar = this.f289503e;
        if (zVar == null) {
            o.o("liveThemeCallback");
            throw null;
        }
        String str = "onUserVisibleFocused: isFirstUserVisibleFocus=" + zVar.f261715y;
        String str2 = zVar.f261695e;
        m2.j(str2, str, null);
        zVar.f261714x = true;
        System.currentTimeMillis();
        ((ArrayList) ((j) zVar.f261693c.f270045g).f229340f.f345857a).add(zVar.K);
        if (zVar.f261715y) {
            ((s0) u.f207372a.e(k.class).a(s0.class)).A3(zVar.f261691a);
            ArrayList arrayList = zVar.f261706p;
            if (arrayList == null || arrayList.isEmpty()) {
                int iE = zVar.e();
                b bVar = zVar.B;
                int i16 = zVar.f261694d;
                if (!(System.currentTimeMillis() - bVar.A3(i16, iE).f211491e > ((long) bVar.f211495g)) || i16 == 88890) {
                    Integer num = (Integer) bVar.f211494f.get(Integer.valueOf(i16));
                    int iIntValue = num == null ? 0 : num.intValue();
                    c cVar = zVar.f261705o;
                    if (cVar != null) {
                        cVar.f280039e = iIntValue;
                    }
                    zF = zVar.f(zVar.e());
                    m2.j(str2, "#onCreate loadCacheData=" + zF + " pullType: 0", null);
                } else {
                    m2.j(str2, "#onCreate cache timeout =false pullType: 0", null);
                    zF = false;
                }
                if (zF) {
                    zVar.h();
                } else {
                    MMProcessBar mMProcessBar = zVar.f261711u;
                    if (mMProcessBar == null) {
                        o.o("loadingView");
                        throw null;
                    }
                    mMProcessBar.setVisibility(0);
                    zVar.b(0);
                }
            }
            zVar.f261715y = false;
        }
        zVar.I.alive();
        zVar.G.alive();
        zVar.H.alive();
        zVar.c("onUserVisibleFocused");
        l.d(zVar.f261698h, null, null, new w(zVar, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        z zVar = this.f289503e;
        if (zVar == null) {
            o.o("liveThemeCallback");
            throw null;
        }
        zVar.G.dead();
        zVar.H.dead();
        zVar.I.dead();
        zVar.f261714x = false;
        m2.j(zVar.f261695e, "onUserVisibleUnFocused", null);
        zVar.j("onUserVisibleUnFocused", false);
        ((ArrayList) ((j) zVar.f261693c.f270045g).f229340f.f345857a).remove(zVar.K);
    }
}
