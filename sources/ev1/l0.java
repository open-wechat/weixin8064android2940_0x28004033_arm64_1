package ev1;

import com.tencent.mm.plugin.emojicapture.ui.capture.MoreStickerView;

/* loaded from: classes10.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MoreStickerView f224181d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(MoreStickerView moreStickerView) {
        super(2);
        this.f224181d = moreStickerView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ou4.d info = (ou4.d) obj2;
        kotlin.jvm.internal.o.g(info, "info");
        MoreStickerView moreStickerView = this.f224181d;
        dv1.f fVar = moreStickerView.f93143y;
        int i16 = fVar.f216476e;
        if (i16 != iIntValue) {
            fVar.notifyItemChanged(i16);
            fVar.f216476e = iIntValue;
            fVar.notifyItemChanged(iIntValue);
        }
        di5.l selectionCallback = moreStickerView.getSelectionCallback();
        if (selectionCallback != null) {
            selectionCallback.invoke(info);
        }
        moreStickerView.B = info.f322550a.f397704d;
        return oh5.f0.f319900a;
    }
}
