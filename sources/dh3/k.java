package dh3;

import android.content.Intent;
import com.tencent.mm.plugin.radar.ui.RadarMemberView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.p2;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class k implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RadarMemberView f211539a;

    public k(RadarMemberView radarMemberView) {
        this.f211539a = radarMemberView;
    }

    @Override // i40.f0
    public void fail() {
        int i16 = RadarMemberView.B;
        m2.j("MicroMsg.RadarMemberView", "OpenLiteApp fail", null);
        Intent intent = new Intent();
        RadarMemberView radarMemberView = this.f211539a;
        d3 d3Var = radarMemberView.f145770u;
        intent.putExtra("k_username", d3Var != null ? d3Var.h1() : null);
        intent.putExtra("showShare", false);
        String KExposeH5Url = p2.f196340a;
        kotlin.jvm.internal.o.f(KExposeH5Url, "KExposeH5Url");
        String str = String.format(KExposeH5Url, Arrays.copyOf(new Object[]{38}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        intent.putExtra("rawUrl", str);
        oq4.l.j(radarMemberView.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // i40.f0
    public void success() {
        int i16 = RadarMemberView.B;
        m2.j("MicroMsg.RadarMemberView", "OpenLiteApp success", null);
    }
}
