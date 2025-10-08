package k82;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import qb2.nc;
import wq4.e14;
import zd2.k2;

/* loaded from: classes3.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f287183d;

    public j0(k0 k0Var) {
        this.f287183d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LiveMutableData liveMutableData;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/gift/widget/GiftSamePkgGiftWidget$initClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f287183d;
        m2.j(k0Var.f287187f, "[click] giftId:" + k0Var.f287123e, null);
        e14 e14Var = new e14();
        e14Var.set(1, Boolean.TRUE);
        e14Var.set(2, k0Var.f287119a.getString(R.string.dj5));
        e14Var.set(0, k0Var.f287123e);
        k2 k2Var = (k2) nc.f334681a.i(k2.class);
        if (k2Var != null && (liveMutableData = k2Var.f443873p) != null) {
            liveMutableData.postValue(e14Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/gift/widget/GiftSamePkgGiftWidget$initClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
