package ev1;

import com.tencent.mm.plugin.emojicapture.ui.capture.MoreStickerView;

/* loaded from: classes10.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ MoreStickerView f224183d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(MoreStickerView moreStickerView) {
        super(1);
        this.f224183d = moreStickerView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.a loadMoreCallback;
        int iIntValue = ((Number) obj).intValue();
        MoreStickerView moreStickerView = this.f224183d;
        if (iIntValue >= moreStickerView.f93143y.getItemCount() - moreStickerView.A && (loadMoreCallback = moreStickerView.getLoadMoreCallback()) != null) {
            loadMoreCallback.invoke();
        }
        return oh5.f0.f319900a;
    }
}
