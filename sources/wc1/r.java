package wc1;

import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class r implements com.tencent.mm.pluginsdk.ui.span.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390448a;

    public r(WAGameRecordShareUI wAGameRecordShareUI) {
        this.f390448a = wAGameRecordShareUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.u
    public final void a(String str) {
        WAGameRecordShareUI wAGameRecordShareUI = this.f390448a;
        String str2 = wAGameRecordShareUI.f84954g.f386084a;
        String str3 = String.format("https://game.weixin.qq.com/cgi-bin/h5/static/gamelife/localvideo.html?wechat_pkgid=gamelife_localvideo&wechat_immersive=1&immersivePageBgIsDark=1&tab_type=1&sub_tab_type=1&ssid=30&s_uia=1004&s_pid=2&s_cid=%s&game_tab_key=%s", Arrays.copyOf(new Object[]{str2, str2}, 2));
        kotlin.jvm.internal.o.f(str3, "format(...)");
        WAGameRecordShareUI.K6(wAGameRecordShareUI, str3);
    }
}
