package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.view.View;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88772d;

    public l(BizTestUI bizTestUI) {
        this.f88772d = bizTestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/timeline/BizTestUI$onCreate$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BizTestUI bizTestUI = this.f88772d;
        boolean z16 = !bizTestUI.f.i("biz_tl_video_auto_play", false);
        r4 r4Var = bizTestUI.f;
        r4Var.C("biz_tl_video_auto_play", z16);
        r4Var.C("biz_tl_flutter_large_card_auto_play", z16);
        r4Var.C("biz_tl_flutter_scroll_list_card_auto_play", z16);
        r4Var.C("biz_tl_flutter_often_read_video_auto_play", z16);
        r4Var.C("biz_tl_flutter_live_card_auto_play", z16);
        r4Var.C("biz_tl_flutter_rec_flow_live_dual_card_auto_play", z16);
        r4Var.C("biz_tl_flutter_often_read_live_auto_play", z16);
        bizTestUI.f.getClass();
        BizTestUI.K6(bizTestUI);
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/timeline/BizTestUI$onCreate$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
