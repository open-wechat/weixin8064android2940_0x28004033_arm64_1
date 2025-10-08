package j15;

import androidx.fragment.app.FragmentManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;

/* loaded from: classes9.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMHalfScreenDialogFragment f276103d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(MMHalfScreenDialogFragment mMHalfScreenDialogFragment) {
        super(0);
        this.f276103d = mMHalfScreenDialogFragment;
    }

    @Override // di5.a
    public Object invoke() {
        FragmentManager childFragmentManager = this.f276103d.getChildFragmentManager();
        kotlin.jvm.internal.o.f(childFragmentManager, "getChildFragmentManager(...)");
        return new r45.a(childFragmentManager, R.id.gwe);
    }
}
