package j45;

import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes12.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASActivity f276841d;

    public o(VASActivity vASActivity) {
        this.f276841d = vASActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f276841d.get_firstRender();
    }
}
