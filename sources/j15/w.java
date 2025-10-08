package j15;

import com.tencent.mm.ui.halfscreen.HalfScreenPullDownCloseLayout;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;
import com.tencent.mm.ui.vas.VASActivity;
import oh5.f0;

/* loaded from: classes9.dex */
public final class w implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMHalfScreenDialogFragment f276102d;

    public w(MMHalfScreenDialogFragment mMHalfScreenDialogFragment) {
        this.f276102d = mMHalfScreenDialogFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMHalfScreenDialogFragment mMHalfScreenDialogFragment = this.f276102d;
        mMHalfScreenDialogFragment.b0((VASActivity) obj);
        HalfScreenPullDownCloseLayout halfScreenPullDownCloseLayout = mMHalfScreenDialogFragment.f195656p;
        if (halfScreenPullDownCloseLayout != null) {
            halfScreenPullDownCloseLayout.setDragFinishInterceptor(new v(mMHalfScreenDialogFragment));
        }
        return f0.f319900a;
    }
}
