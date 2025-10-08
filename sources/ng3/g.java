package ng3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileFollowMoreView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileFollowMoreView f311159d;

    public g(BizProfileFollowMoreView bizProfileFollowMoreView) {
        this.f311159d = bizProfileFollowMoreView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/view/BizProfileFollowMoreView$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        BizProfileFollowMoreView bizProfileFollowMoreView = this.f311159d;
        intent.putExtra("rawUrl", bizProfileFollowMoreView.getMoreUrl());
        intent.putExtra("hide_option_menu", true);
        intent.putExtra("useJs", true);
        intent.putExtra("geta8key_scene", 3);
        oq4.l.j(bizProfileFollowMoreView.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        bizProfileFollowMoreView.getClickReporter().invoke(2302);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileFollowMoreView$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
