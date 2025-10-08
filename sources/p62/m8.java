package p62;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class m8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o8 f324971d;

    public m8(o8 o8Var) {
        this.f324971d = o8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeWithPreviewUIC$loadPreviewData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o8 o8Var = this.f324971d;
        o8Var.f324944w1 = 1;
        l8.g4(o8Var, false, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeWithPreviewUIC$loadPreviewData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
