package uh3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import rd5.t0;

/* loaded from: classes3.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373018d;

    public l(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI) {
        this.f373018d = finderRedPacketCoverEditUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/activity/FinderRedPacketCoverEditUI$initViews$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderRedPacketCoverEditUI finderRedPacketCoverEditUI = this.f373018d;
        int i16 = FinderRedPacketCoverEditUI.f146399u;
        m2.j("FinderRedPacketCoverEditUI", "[onSave] range:[" + finderRedPacketCoverEditUI.f146409q + ", " + finderRedPacketCoverEditUI.f146410r + ']', null);
        ((t0) t0.f344539d).p(new s(finderRedPacketCoverEditUI));
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/activity/FinderRedPacketCoverEditUI$initViews$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
