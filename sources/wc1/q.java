package wc1;

import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class q implements com.tencent.mm.pluginsdk.ui.span.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390447a;

    public q(WAGameRecordShareUI wAGameRecordShareUI) {
        this.f390447a = wAGameRecordShareUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.u
    public final void a(String str) {
        WAGameRecordShareUI wAGameRecordShareUI = this.f390447a;
        String str2 = String.format("https://game.weixin.qq.com/cgi-bin/h5/static/gamelife/homepage.html?wechat_pkgid=gamelife_homepage&wechat_immersive=1&immersivePageBgIsDark=1&immersiveUIStyle=1&ssid=30&&s_uia=1004&s_pid=3&s_cid=%s", Arrays.copyOf(new Object[]{wAGameRecordShareUI.f84954g.f386084a}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        WAGameRecordShareUI.K6(wAGameRecordShareUI, str2);
    }
}
