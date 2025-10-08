package vf2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.l1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.nearby.NearbyHomeUIC;
import com.tencent.mm.plugin.finder.nearby.live.square.find.FinderLiveFindPageUI;
import com.tencent.mm.plugin.finder.nearby.live.square.more.NearbyLiveMoreUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

@cv4.b
/* loaded from: classes9.dex */
public final class k extends gu4.k0 implements dc5.g {

    /* renamed from: g */
    public final l1 f381338g;

    /* renamed from: h */
    public final Set f381339h;

    /* renamed from: i */
    public final Set f381340i;

    public k() {
        super("PluginFinderNearby");
        this.f381338g = new l1();
        this.f381339h = Collections.synchronizedSet(new HashSet());
        this.f381340i = Collections.synchronizedSet(new HashSet());
    }

    public y00.i0 da(Context context, RecyclerView recyclerView, List feedList, WxRecyclerAdapter adapter) {
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(feedList, "feedList");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? (StaggeredGridLayoutManager) layoutManager : null;
        if (staggeredGridLayoutManager == null || staggeredGridLayoutManager.f7602d != 2) {
            StringBuilder sb6 = new StringBuilder("createLiveCardAutoPlayMgr: wrong layout manager, ");
            sb6.append(staggeredGridLayoutManager);
            sb6.append(", spanCount=");
            sb6.append(staggeredGridLayoutManager != null ? staggeredGridLayoutManager.f7602d : -1);
            m2.s("FinderNearbyFeatureService", sb6.toString(), null);
            return null;
        }
        xh0.y yVar = xh0.y.f423699i;
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        jz jzVar = (jz) zVar.a((AppCompatActivity) context).a(jz.class);
        if (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) {
            string = "";
        }
        return new fg2.i0(context, recyclerView, feedList, false, 0, false, false, false, adapter, yVar, 5, string, 0, false, null, 28912, null);
    }

    public void fa(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, NearbyLiveMoreUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter", "enterNearbyLiveMoreUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter", "enterNearbyLiveMoreUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public boolean ga(MMActivity finder) {
        kotlin.jvm.internal.o.g(finder, "finder");
        int i16 = ((jz) d05.z.f207384a.a(finder).a(jz.class)).f126830m;
        Pattern pattern = pp2.r.f329563a;
        if (!(i16 == 76 || i16 == 77 || i16 == 80) && !finder.containUIC(NearbyHomeUIC.class)) {
            ((v00.s) ((bc.n) bv4.n0.c(bc.n.class))).getClass();
            if (!(i16 / 100000 == 94) && !(finder instanceof FinderLiveFindPageUI)) {
                return false;
            }
        }
        return true;
    }

    @Override // gu4.k0, androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public l1 getViewModel() {
        return this.f381338g;
    }

    public void ma(long j16) {
        qh2.u.f337101a.b(j16);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }
}
