package j45;

import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import y45.u2;

/* loaded from: classes12.dex */
public final class d0 implements u2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASCommonFragment f276807d;

    public d0(VASCommonFragment vASCommonFragment) {
        this.f276807d = vASCommonFragment;
    }

    @Override // y45.u2
    public void onCancel() {
        this.f276807d.getF197751d();
    }

    @Override // y45.u2
    public void onDrag() {
        this.f276807d.getF197751d();
    }

    @Override // y45.u2
    public void onSwipeBack() {
        VASCommonFragment vASCommonFragment = this.f276807d;
        vASCommonFragment.getF197751d();
        VASActivity vASActivity = vASCommonFragment.f197740p;
        if (vASActivity != null) {
            vASActivity.finishWithNoAnim();
        }
    }
}
