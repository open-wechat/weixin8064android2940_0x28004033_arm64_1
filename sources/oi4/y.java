package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes9.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320084d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320084d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() {
        MMFTSImageRecognitionUI mMFTSImageRecognitionUI = this.f320084d;
        Object obj = MMFTSImageRecognitionUI.M6(mMFTSImageRecognitionUI).get("parentSearchId");
        String str = obj instanceof String ? (String) obj : null;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (str.length() > 0) {
            return str;
        }
        int iP6 = mMFTSImageRecognitionUI.P6();
        if (iP6 == 1) {
            str2 = "106:::";
        } else if (iP6 == 2) {
            str2 = "107:::";
        } else if (iP6 == 5) {
            str2 = "114:::";
        } else if (iP6 == 6) {
            str2 = "115:::";
        } else if (iP6 == 7) {
            str2 = "116:::";
        } else if (iP6 == 8) {
            str2 = "117:::";
        }
        return str2;
    }
}
