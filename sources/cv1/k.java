package cv1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.ui.EmojiCaptureUI;
import ph5.z;
import pp4.b0;
import tw4.e1;

/* loaded from: classes3.dex */
public final class k implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiCaptureUI f206407a;

    public k(EmojiCaptureUI emojiCaptureUI) {
        this.f206407a = emojiCaptureUI;
    }

    @Override // pp4.b0
    public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        boolean z16;
        kotlin.jvm.internal.o.d(iArr);
        int length = iArr.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                z16 = false;
                break;
            }
            z16 = true;
            if (iArr[i17] != 0) {
                break;
            } else {
                i17++;
            }
        }
        if (z16) {
            Integer numP = z.P(iArr, 0);
            int i18 = (numP != null && numP.intValue() == 0) ? R.string.hhn : R.string.hh8;
            EmojiCaptureUI emojiCaptureUI = this.f206407a;
            e1.k(emojiCaptureUI.getContext(), i18, R.string.hht, R.string.g6z, R.string.f46319sg, false, new i(emojiCaptureUI), new j(emojiCaptureUI));
        }
    }
}
