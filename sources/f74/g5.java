package f74;

import android.view.LayoutInflater;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import com.tencent.mm.plugin.ting.TingPlayerHalfProfileDialogFragment;
import com.tencent.mm.ui.vas.VASActivity;
import java.util.Objects;

/* loaded from: classes9.dex */
public final class g5 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ TingPlayerHalfProfileDialogFragment f226698d;

    public g5(TingPlayerHalfProfileDialogFragment tingPlayerHalfProfileDialogFragment) {
        this.f226698d = tingPlayerHalfProfileDialogFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LayoutInflater.Factory factory = (VASActivity) obj;
        boolean z16 = factory instanceof j45.a;
        TingPlayerHalfProfileDialogFragment tingPlayerHalfProfileDialogFragment = this.f226698d;
        if (z16) {
            f5 f5Var = new f5(tingPlayerHalfProfileDialogFragment);
            ContactInfoUI contactInfoUI = (ContactInfoUI) ((j45.a) factory);
            contactInfoUI.getClass();
            Objects.toString(f5Var);
            contactInfoUI.T = f5Var;
        }
        if (factory instanceof m00.p0) {
            tingPlayerHalfProfileDialogFragment.f164640n = (m00.p0) factory;
        }
        return oh5.f0.f319900a;
    }
}
