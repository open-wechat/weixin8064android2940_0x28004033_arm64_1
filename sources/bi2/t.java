package bi2;

import android.content.res.Configuration;
import com.tencent.mm.plugin.finder.nearby.ui.special.factory.ThemeLivingItemConvertFactory;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f16346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Configuration f16347e;

    public t(x xVar, Configuration configuration) {
        this.f16346d = xVar;
        this.f16347e = configuration;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.f16346d;
        String str = xVar.f16357g;
        StringBuilder sb6 = new StringBuilder("onConfigurationChanged post orientation: ");
        sb6.append(this.f16347e.orientation);
        sb6.append(" width: ");
        WxRecyclerView wxRecyclerView = xVar.f16363m;
        if (wxRecyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        sb6.append(wxRecyclerView.getWidth());
        m2.j(str, sb6.toString(), null);
        ThemeLivingItemConvertFactory themeLivingItemConvertFactory = xVar.f16369s;
        if (themeLivingItemConvertFactory != null) {
            WxRecyclerView wxRecyclerView2 = xVar.f16363m;
            if (wxRecyclerView2 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            Integer numValueOf = Integer.valueOf(wxRecyclerView2.getWidth());
            Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
            themeLivingItemConvertFactory.updateLivingWidth(num != null ? num.intValue() : nk.b(a3.f181960a).x);
        }
        a aVar = xVar.f16368r;
        if (aVar != null) {
            aVar.f200364u.clear();
        }
        a aVar2 = xVar.f16368r;
        if (aVar2 != null) {
            aVar2.notifyDataSetChanged();
        }
    }
}
