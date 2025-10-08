package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320026d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320026d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() {
        JSONObject jSONObject;
        String stringExtra = this.f320026d.getIntent().getStringExtra("extras");
        if (stringExtra == null) {
            stringExtra = "";
        }
        try {
            jSONObject = new JSONObject(stringExtra);
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        return zs4.b.e(jSONObject, g.f320023d);
    }
}
