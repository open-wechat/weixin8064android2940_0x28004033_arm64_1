package bi2;

import android.content.res.Configuration;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.ui.special.factory.ThemeLivingItemConvertFactory;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import fg2.i0;
import fg2.s0;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.y0;
import org.json.JSONException;
import wq4.d22;
import wq4.dr2;

/* loaded from: classes9.dex */
public final class y extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public x f16377d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.azy;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        x xVar = this.f16377d;
        if (xVar == null) {
            kotlin.jvm.internal.o.o("liveThemeCallback");
            throw null;
        }
        m2.j(xVar.f16357g, "onConfigurationChanged orientation: " + newConfig.orientation, null);
        WxRecyclerView wxRecyclerView = xVar.f16363m;
        if (wxRecyclerView != null) {
            wxRecyclerView.post(new t(xVar, newConfig));
        } else {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        x xVar = this.f16377d;
        if (xVar == null) {
            kotlin.jvm.internal.o.o("liveThemeCallback");
            throw null;
        }
        xVar.C.dead();
        y0.e(xVar.f16361k, null, 1, null);
        y0.e(xVar.f16362l, null, 1, null);
        ArrayList arrayList = xVar.f16367q;
        if (!arrayList.isEmpty()) {
            yf2.e eVar = xVar.f16376z;
            int i16 = eVar != null ? eVar.f435360b : 0;
            int i17 = eVar != null ? eVar.f435361c : 0;
            m2.j(xVar.f16357g, "onDestroy position: " + i16 + " offset: " + i17, null);
            wh2.b bVar = xVar.f16375y;
            String str = xVar.f16355e;
            String str2 = xVar.f16356f;
            dr2 dr2Var = xVar.f16370t;
            bVar.D3(str, str2, i16, i17, arrayList, dr2Var != null ? dr2Var.f397529i : null, dr2Var);
        }
        i0 i0Var = xVar.A;
        if (i0Var != null) {
            i0Var.o();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        x xVar = this.f16377d;
        if (xVar == null) {
            kotlin.jvm.internal.o.o("liveThemeCallback");
            throw null;
        }
        i0 i0Var = xVar.A;
        if (i0Var != null) {
            i0Var.m();
        }
        i0 i0Var2 = xVar.A;
        if (i0Var2 != null) {
            y00.i0.a(i0Var2, null, 1, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        x xVar = this.f16377d;
        if (xVar == null) {
            kotlin.jvm.internal.o.o("liveThemeCallback");
            throw null;
        }
        i0 i0Var = xVar.A;
        if (i0Var != null) {
            i0Var.g();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        if (this.f16377d != null) {
            return;
        }
        kotlin.jvm.internal.o.o("liveThemeCallback");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        x xVar = this.f16377d;
        if (xVar == null) {
            kotlin.jvm.internal.o.o("liveThemeCallback");
            throw null;
        }
        m2.j(xVar.f16357g, "onStop", null);
        i0 i0Var = xVar.A;
        if (i0Var != null) {
            i0Var.m();
        }
        i0 i0Var2 = xVar.A;
        if (i0Var2 != null) {
            y00.i0.a(i0Var2, null, 1, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() throws JSONException {
        Object[] objArr;
        boolean z16;
        d22 d22Var;
        super.onUserVisibleFocused();
        x xVar = this.f16377d;
        if (xVar == null) {
            kotlin.jvm.internal.o.o("liveThemeCallback");
            throw null;
        }
        d05.u uVar = d05.u.f207372a;
        s0 s0Var = (s0) uVar.e(vf2.k.class).a(s0.class);
        MMActivity mMActivity = xVar.f16351a;
        s0Var.A3(mMActivity);
        c1 c1VarA = uVar.c(mMActivity).a(jz.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        jz.X3((jz) c1VarA, xVar.b(), 0, null, 6, null);
        ArrayList arrayList = xVar.f16367q;
        if (arrayList == null || arrayList.isEmpty()) {
            wh2.b bVar = xVar.f16375y;
            String str = xVar.f16355e;
            String str2 = xVar.f16356f;
            if (bVar.C3(str, str2)) {
                objArr = null;
                z16 = false;
            } else {
                wh2.a aVarA3 = bVar.A3(str, str2);
                if (aVarA3.f392065c.isEmpty()) {
                    z16 = false;
                    objArr = null;
                } else {
                    arrayList.clear();
                    arrayList.addAll(aVarA3.f392065c);
                    int i16 = aVarA3.f392067e;
                    int i17 = aVarA3.f392068f;
                    xVar.f16370t = aVarA3.f392070h;
                    yf2.e eVar = xVar.f16376z;
                    if (eVar != null) {
                        eVar.f435360b = i16;
                        eVar.f435361c = i17;
                    }
                    WxRecyclerView wxRecyclerView = xVar.f16363m;
                    if (wxRecyclerView == null) {
                        kotlin.jvm.internal.o.o("recyclerView");
                        throw null;
                    }
                    RecyclerView.LayoutManager layoutManager = wxRecyclerView.getLayoutManager();
                    if (layoutManager instanceof StaggeredGridLayoutManager) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(Integer.valueOf(i17));
                        arrayList2.add(Integer.valueOf(i16));
                        Collections.reverse(arrayList2);
                        ie0.a.d(staggeredGridLayoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/fragment/LiveThemeFragmentViewCallback", "loadCacheData", "()Z", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        staggeredGridLayoutManager.O(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
                        ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/nearby/ui/special/fragment/LiveThemeFragmentViewCallback", "loadCacheData", "()Z", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        WxRecyclerView wxRecyclerView2 = xVar.f16363m;
                        if (wxRecyclerView2 == null) {
                            kotlin.jvm.internal.o.o("recyclerView");
                            throw null;
                        }
                        wxRecyclerView2.post(new o(layoutManager, i16, i17));
                    }
                    objArr = null;
                    z16 = true;
                }
            }
            String str3 = xVar.f16357g;
            m2.j(str3, "#onCreate loadCacheData=" + z16, objArr);
            if (!z16) {
                WxRefreshLayout wxRefreshLayout = xVar.f16364n;
                if (wxRefreshLayout == null) {
                    kotlin.jvm.internal.o.o("refreshLayout");
                    throw null;
                }
                wxRefreshLayout.c();
            } else if (!arrayList.isEmpty()) {
                dr2 dr2Var = xVar.f16370t;
                if (dr2Var != null && (d22Var = dr2Var.f397536s) != null) {
                    xVar.a(d22Var.getInteger(0));
                    m2.j(str3, "notifyCacheUse: bottomExtraInfo=" + d22Var.getInteger(1), null);
                    ThemeLivingItemConvertFactory themeLivingItemConvertFactory = xVar.f16369s;
                    if (themeLivingItemConvertFactory != null) {
                        themeLivingItemConvertFactory.setBottomExtraInfo(d22Var.getInteger(1));
                    }
                }
                a aVar = xVar.f16368r;
                if (aVar != null) {
                    aVar.notifyItemInserted(arrayList.size() - 1);
                }
                kotlinx.coroutines.l.d(xVar.f16361k, null, null, new s(xVar, null), 3, null);
            }
        }
        xVar.C.alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        x xVar = this.f16377d;
        if (xVar == null) {
            kotlin.jvm.internal.o.o("liveThemeCallback");
            throw null;
        }
        xVar.C.dead();
        m2.j(xVar.f16357g, "onUserVisibleUnFocused", null);
        i0 i0Var = xVar.A;
        if (i0Var != null) {
            i0Var.I(false);
        }
        i0 i0Var2 = xVar.A;
        if (i0Var2 != null) {
            i0Var2.m();
        }
        i0 i0Var3 = xVar.A;
        if (i0Var3 != null) {
            y00.i0.a(i0Var3, null, 1, null);
        }
    }
}
