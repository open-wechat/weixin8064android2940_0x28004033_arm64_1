package ev1;

import androidx.recyclerview.widget.t0;
import com.tencent.mm.plugin.emojicapture.ui.capture.MoreStickerView;

/* loaded from: classes10.dex */
public final class k0 extends t0 {

    /* renamed from: b */
    public final /* synthetic */ MoreStickerView f224178b;

    public k0(MoreStickerView moreStickerView) {
        this.f224178b = moreStickerView;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        MoreStickerView moreStickerView = this.f224178b;
        if (moreStickerView.f93143y.getItemViewType(i16) == 0) {
            return 1;
        }
        return moreStickerView.A;
    }
}
