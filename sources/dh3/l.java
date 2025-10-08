package dh3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.radar.ui.RadarMemberView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.p2;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RadarMemberView f211541d;

    public l(RadarMemberView radarMemberView) {
        this.f211541d = radarMemberView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/radar/ui/RadarMemberView$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zL = qy1.d.g().l("clicfg_lbs_expose_config_switch_android", false, false, true);
        RadarMemberView radarMemberView = this.f211541d;
        if (zL) {
            Bundle bundle = new Bundle();
            bundle.putString("appId", "wxalited4df4810a40b1d9ddc0cbea44d263fd9");
            bundle.putString("query", "{\"scene\":38}");
            Bundle bundle2 = new Bundle();
            d3 d3Var = radarMemberView.f145770u;
            bundle2.putString("k_username", d3Var != null ? d3Var.h1() : null);
            bundle.putBundle(WxaLiteAppInfo.KEY_EXTRA_DATA, bundle2);
            int i16 = RadarMemberView.B;
            m2.j("MicroMsg.RadarMemberView", "open liteapp:wxalited4df4810a40b1d9ddc0cbea44d263fd9,page:", null);
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(radarMemberView.getContext(), bundle, true, false, new k(radarMemberView));
        } else {
            Intent intent = new Intent();
            d3 d3Var2 = radarMemberView.f145770u;
            intent.putExtra("k_username", d3Var2 != null ? d3Var2.h1() : null);
            intent.putExtra("showShare", false);
            String KExposeH5Url = p2.f196340a;
            kotlin.jvm.internal.o.f(KExposeH5Url, "KExposeH5Url");
            String str = String.format(KExposeH5Url, Arrays.copyOf(new Object[]{38}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            intent.putExtra("rawUrl", str);
            oq4.l.j(radarMemberView.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/radar/ui/RadarMemberView$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
