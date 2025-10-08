package x82;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.trtc.TRTCCloudDef;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes8.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f421459d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TRTCCloudDef.TRTCAudioFrame f421460e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i16, TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        super(0);
        this.f421459d = i16;
        this.f421460e = tRTCAudioFrame;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ShareConstants.RES_PATH, this.f421459d);
        TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame = this.f421460e;
        jSONObject.put("sampleRate", tRTCAudioFrame != null ? tRTCAudioFrame.sampleRate : 0);
        jSONObject.put("channel", tRTCAudioFrame != null ? tRTCAudioFrame.channel : 0);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }
}
