package bg2;

import android.content.res.Resources;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.AbstractCollection;
import s65.q3;
import wq4.i52;
import wq4.k71;

/* loaded from: classes2.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q3 f15484d;

    /* renamed from: e */
    public final /* synthetic */ v0 f15485e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(q3 q3Var, v0 v0Var) {
        super(0);
        this.f15484d = q3Var;
        this.f15485e = v0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        AbstractCollection dataList;
        q3 q3Var = this.f15484d;
        if (q3Var == null) {
            q3Var = new q3(0);
            q3Var.f352590c = a3.f181960a.getResources().getString(R.string.era);
        }
        v0 v0Var = this.f15485e;
        WxRecyclerView wxRecyclerViewE = ((q1) v0Var.x()).e();
        c2 adapter = wxRecyclerViewE != null ? wxRecyclerViewE.getAdapter() : null;
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        boolean z16 = (wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0) <= 0;
        boolean z17 = q3Var.f352588a != 2 && q3Var.f352589b == -2;
        m2.j("Finder.NearbyLivePresenter", "[checkEmptyHeader] isEmpty=" + z16 + " reason=" + q3Var + " refreshAndNoPermission:" + z17, null);
        sf2.q qVar = v0Var.D;
        if (z16 || z17) {
            if (z17) {
                NearbyLiveFeedLoader nearbyLiveFeedLoader = v0Var.f15657w;
                if (nearbyLiveFeedLoader != null && (dataList = nearbyLiveFeedLoader.getDataList()) != null) {
                    dataList.clear();
                }
                if (wxRecyclerAdapter != null) {
                    wxRecyclerAdapter.notifyDataSetChanged();
                }
            }
            g75.a commonConfig = ((q1) v0Var.x()).f().getCommonConfig();
            if (commonConfig != null) {
                commonConfig.f236602d = false;
            }
            String string = a3.f181960a.getResources().getString(R.string.era);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            qVar.getClass();
            qVar.f355526d = string;
            qVar.f355527e = q3Var.f352589b;
            qVar.f355528f = 1001;
            String string2 = a3.f181960a.getResources().getString(R.string.era);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            qVar.f355526d = string2;
            i52 i52Var = v0Var.f15648n;
            if (i52Var != null) {
                String string3 = a3.f181960a.getResources().getString(R.string.h6v, i52Var.getString(1));
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                qVar.getClass();
                qVar.f355526d = string3;
                qVar.f355530h = 1000;
                Object obj = q3Var.f352591d;
                if (obj instanceof k71) {
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderJumpLiveTab");
                    i52 i52Var2 = (i52) ((k71) obj).getCustom(1);
                    if (i52Var2 != null) {
                        if (i52Var.getInteger(0) == i52Var2.getInteger(0)) {
                            qVar.f355530h = 1000;
                            String string4 = a3.f181960a.getResources().getString(R.string.h6v, i52Var.getString(1));
                            kotlin.jvm.internal.o.f(string4, "getString(...)");
                            qVar.f355526d = string4;
                        } else {
                            qVar.f355530h = 2000;
                            qVar.f355526d = String.valueOf(i52Var.getString(1));
                            qVar.f355531i = new z(v0Var, i52Var2);
                        }
                    }
                }
            }
            if ((wxRecyclerAdapter == null || wxRecyclerAdapter.S(qVar)) ? false : true) {
                wxRecyclerAdapter.M(qVar, false);
            } else if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.Z(qVar.hashCode());
            }
        } else if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.e0(qVar.hashCode(), false);
        }
        ((q1) v0Var.x()).f().setNestedScrollingEnabled((q3Var.f352589b == -1 && z16) ? false : true);
        return oh5.f0.f319900a;
    }
}
