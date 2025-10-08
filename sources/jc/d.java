package jc;

import com.tencent.kinda.framework.app.KindaHKFingerprintImpl;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class d implements KindaHKFingerprintImpl.BioAuthCallback {

    /* renamed from: a */
    public final /* synthetic */ a f279056a;

    public d(a aVar) {
        this.f279056a = aVar;
    }

    @Override // com.tencent.kinda.framework.app.KindaHKFingerprintImpl.BioAuthCallback
    public void onResult(JSONObject data) {
        o.g(data, "data");
        this.f279056a.onCall(data);
    }
}
