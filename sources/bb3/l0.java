package bb3;

import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.view.MusicMVCardChooseView;

/* loaded from: classes10.dex */
public final class l0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMakerUI f14037d;

    public l0(MusicMvMakerUI musicMvMakerUI) {
        this.f14037d = musicMvMakerUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 1) {
            int i16 = MusicMvMakerUI.f142053v;
            MusicMVCardChooseView musicMVCardChooseViewQ6 = this.f14037d.Q6();
            if (musicMVCardChooseViewQ6 != null) {
                musicMVCardChooseViewQ6.k();
            }
        }
    }
}
