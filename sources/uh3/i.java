package uh3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373015d;

    public i(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI) {
        this.f373015d = finderRedPacketCoverEditUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/activity/FinderRedPacketCoverEditUI$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderRedPacketCoverEditUI.f146399u;
        this.f373015d.onBackPressed();
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/activity/FinderRedPacketCoverEditUI$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
