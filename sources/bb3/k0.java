package bb3;

import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;

/* loaded from: classes6.dex */
public final class k0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMakerUI f14035d;

    public k0(MusicMvMakerUI musicMvMakerUI) {
        this.f14035d = musicMvMakerUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 1) {
            MusicMvMakerUI.L6(this.f14035d);
        }
    }
}
