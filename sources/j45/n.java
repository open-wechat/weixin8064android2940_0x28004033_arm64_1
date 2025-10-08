package j45;

import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes12.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASActivity f276837d;

    public n(VASActivity vASActivity) {
        this.f276837d = vASActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f276837d.get_firstRender();
    }
}
