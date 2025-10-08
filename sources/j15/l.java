package j15;

import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMHalfScreenDialogFragment f276090d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(MMHalfScreenDialogFragment mMHalfScreenDialogFragment) {
        super(0);
        this.f276090d = mMHalfScreenDialogFragment;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        VASCommonFragment vASCommonFragmentB = this.f276090d.X().b();
        VASActivity vASActivity = vASCommonFragmentB != null ? vASCommonFragmentB.f197740p : null;
        if (vASActivity != null) {
            vASActivity.onBackPressed();
            z16 = true;
        } else {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
