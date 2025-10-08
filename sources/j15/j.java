package j15;

import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMHalfScreenDialogFragment f276088d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(MMHalfScreenDialogFragment mMHalfScreenDialogFragment) {
        super(0);
        this.f276088d = mMHalfScreenDialogFragment;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(((int) (r0.Y() * 0.75d)) - nk.c(this.f276088d.getContext()));
    }
}
