package b45;

import com.tencent.mm.ui.transmit.ShareImageSelectorUI;

/* loaded from: classes9.dex */
public class g7 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShareImageSelectorUI f12111a;

    public g7(ShareImageSelectorUI shareImageSelectorUI) {
        this.f12111a = shareImageSelectorUI;
    }

    @Override // tw4.c1
    public void l(int i16) throws ClassNotFoundException {
        ShareImageSelectorUI shareImageSelectorUI = this.f12111a;
        if (i16 == 0) {
            int i17 = ShareImageSelectorUI.f197674n;
            shareImageSelectorUI.L6();
        } else if (i16 == 1) {
            int i18 = ShareImageSelectorUI.f197674n;
            shareImageSelectorUI.M6();
        } else {
            if (i16 != 2) {
                return;
            }
            int i19 = ShareImageSelectorUI.f197674n;
            shareImageSelectorUI.K6();
        }
    }
}
