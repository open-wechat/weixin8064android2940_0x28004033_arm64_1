package wc1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390424d;

    public a(WAGameRecordShareUI wAGameRecordShareUI) {
        this.f390424d = wAGameRecordShareUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/record/WAGameRecordShareUI$layoutButton$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WAGameRecordShareUI wAGameRecordShareUI = this.f390424d;
        String str = wAGameRecordShareUI.f84954g.f386084a;
        String str2 = String.format("https://game.weixin.qq.com/cgi-bin/h5/static/gamelife/localvideo.html?wechat_pkgid=gamelife_localvideo&wechat_immersive=1&immersivePageBgIsDark=1&tab_type=1&sub_tab_type=1&ssid=30&s_uia=1004&s_pid=2&s_cid=%s&game_tab_key=%s", Arrays.copyOf(new Object[]{str, str}, 2));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        WAGameRecordShareUI.K6(wAGameRecordShareUI, str2);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/record/WAGameRecordShareUI$layoutButton$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
