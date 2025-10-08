package ke2;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.live.widget.bv;
import com.tencent.mm.plugin.finder.live.widget.requestsong.FinderLiveRequestedSongPlayListTabView;
import java.util.List;
import kotlinx.coroutines.x0;
import od2.y7;
import s65.a1;

/* loaded from: classes9.dex */
public final class j0 implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f288876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f288877e;

    public j0(k0 k0Var, List list) {
        this.f288876d = k0Var;
        this.f288877e = list;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        bv bvVar;
        k0 k0Var = this.f288876d;
        k0Var.N = i16;
        l0 l0Var = k0Var.M;
        FinderLiveRequestedSongPlayListTabView finderLiveRequestedSongPlayListTabView = l0Var != null ? (FinderLiveRequestedSongPlayListTabView) l0Var.f288885f.get(i16) : null;
        Integer num = (Integer) ph5.n0.Y(this.f288877e, i16);
        if (num != null) {
            int iIntValue = num.intValue();
            if (finderLiveRequestedSongPlayListTabView != null) {
                x0 x0Var = k0Var.E;
                k72.r0 controller = k0Var.H;
                kotlin.jvm.internal.o.g(controller, "controller");
                if (!finderLiveRequestedSongPlayListTabView.f113050h) {
                    finderLiveRequestedSongPlayListTabView.f113050h = true;
                    finderLiveRequestedSongPlayListTabView.f113048f = controller;
                    finderLiveRequestedSongPlayListTabView.f113051i = Integer.valueOf(iIntValue);
                    finderLiveRequestedSongPlayListTabView.f113047e = new bv(finderLiveRequestedSongPlayListTabView, controller, x0Var, new m0(finderLiveRequestedSongPlayListTabView, iIntValue));
                    Context context = finderLiveRequestedSongPlayListTabView.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    y7 y7Var = new y7(context, controller, iIntValue, finderLiveRequestedSongPlayListTabView.songRv, x0Var);
                    finderLiveRequestedSongPlayListTabView.f113049g = y7Var;
                    RecyclerView recyclerView = finderLiveRequestedSongPlayListTabView.songRv;
                    recyclerView.setAdapter(y7Var);
                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                    a1.g(recyclerView, new n0(finderLiveRequestedSongPlayListTabView, iIntValue));
                    if (iIntValue != 0 && (bvVar = finderLiveRequestedSongPlayListTabView.f113047e) != null) {
                        o0 o0Var = new o0(controller, finderLiveRequestedSongPlayListTabView, null);
                        p0 p0Var = new p0(finderLiveRequestedSongPlayListTabView);
                        bvVar.f111376l = o0Var;
                        bvVar.f111377m = p0Var;
                    }
                    finderLiveRequestedSongPlayListTabView.b(x0Var, true);
                }
            }
            if (finderLiveRequestedSongPlayListTabView != null) {
                FinderLiveRequestedSongPlayListTabView finderLiveRequestedSongPlayListTabView2 = finderLiveRequestedSongPlayListTabView.getMarkNeedRefresh() ? finderLiveRequestedSongPlayListTabView : null;
                if (finderLiveRequestedSongPlayListTabView2 != null) {
                    finderLiveRequestedSongPlayListTabView2.setMarkNeedRefresh(false);
                    finderLiveRequestedSongPlayListTabView2.b(k0Var.E, false);
                }
            }
        }
        k0.Q(k0Var);
    }
}
