package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320037d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320037d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        MMFTSImageRecognitionUI mMFTSImageRecognitionUI = this.f320037d;
        String str = (String) ((oh5.n) mMFTSImageRecognitionUI.f171634s).getValue();
        if (str != null) {
            jSONObject.put("sourceUrl", str);
        }
        String str2 = (String) ((oh5.n) mMFTSImageRecognitionUI.f171635t).getValue();
        if (str2 != null) {
            jSONObject.put("imageUrl", str2);
        }
        String str3 = (String) ((oh5.n) mMFTSImageRecognitionUI.f171636u).getValue();
        if (str3 != null) {
            jSONObject.put("snsMediaTid", str3);
        }
        String str4 = (String) ((oh5.n) mMFTSImageRecognitionUI.f171637v).getValue();
        if (str4 != null) {
            jSONObject.put("snsMediaMid", str4);
        }
        String str5 = (String) ((oh5.n) mMFTSImageRecognitionUI.f171638w).getValue();
        if (str5 != null) {
            jSONObject.put("thirdExtInfo", str5);
        }
        return jSONObject;
    }
}
