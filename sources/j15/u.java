package j15;

import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;
import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes9.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASActivity f276099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMHalfScreenDialogFragment f276100e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(VASActivity vASActivity, MMHalfScreenDialogFragment mMHalfScreenDialogFragment) {
        super(0);
        this.f276099d = vASActivity;
        this.f276100e = mMHalfScreenDialogFragment;
    }

    @Override // di5.a
    public Object invoke() {
        this.f276099d.applyActivityResult();
        this.f276100e.dismiss();
        return Boolean.TRUE;
    }
}
