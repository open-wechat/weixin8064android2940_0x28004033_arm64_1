package ty0;

import com.tencent.mm.picker.base.view.WheelView;

/* loaded from: classes14.dex */
public final /* synthetic */ class a$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WheelView f368045d;

    @Override // java.lang.Runnable
    public final void run() {
        WheelView wheelView = this.f368045d;
        ry0.b bVar = wheelView.f68204i;
        if (bVar != null) {
            bVar.onItemSelected(wheelView.getCurrentItem());
        }
    }
}
