package cv1;

import com.tencent.mm.plugin.emojicapture.ui.StickerPreviewUI;
import com.tencent.mm.sdk.platformtools.m2;
import pp4.b0;

/* loaded from: classes10.dex */
public final class w implements b0 {

    /* renamed from: a */
    public final /* synthetic */ StickerPreviewUI f206428a;

    public w(StickerPreviewUI stickerPreviewUI) {
        this.f206428a = stickerPreviewUI;
    }

    @Override // pp4.b0
    public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        kotlin.jvm.internal.o.d(iArr);
        int length = iArr.length;
        boolean z16 = false;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                break;
            }
            if (iArr[i17] != 0) {
                z16 = true;
                break;
            }
            i17++;
        }
        if (z16) {
            StickerPreviewUI stickerPreviewUI = this.f206428a;
            m2.s(stickerPreviewUI.f93096e, "request permission: not granted", null);
            stickerPreviewUI.finish();
        }
    }
}
