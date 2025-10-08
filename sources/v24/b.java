package v24;

import android.text.Layout;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f377923d;

    public b(n nVar, m mVar) {
        this.f377923d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f377923d;
        Layout layout = mVar.f377953i.getLayout();
        if (layout != null) {
            if (layout.getEllipsisCount(0) > 0) {
                mVar.f377954j.setVisibility(0);
            } else {
                mVar.f377954j.setVisibility(8);
            }
        }
    }
}
