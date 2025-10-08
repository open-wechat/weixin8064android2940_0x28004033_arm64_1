package j52;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f277083d;

    public l2(s3 s3Var) {
        this.f277083d = s3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC$fakeInsertCreateLiveEntranceToList$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f277083d.I3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC$fakeInsertCreateLiveEntranceToList$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
