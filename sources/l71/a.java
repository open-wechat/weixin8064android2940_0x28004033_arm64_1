package l71;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.math.BigDecimal;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class a implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f296328d;

    public a(p pVar) {
        this.f296328d = pVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws JSONException {
        int currPosMs;
        p pVar = this.f296328d;
        try {
            currPosMs = pVar.f296329d.getCurrPosMs();
        } catch (JSONException e16) {
            m2.e("MicroMsg.Video.JsApiVideoCallback", "OnVideoTimeUpdate e=%s", e16);
        }
        if (Math.abs(currPosMs - pVar.f296332g) < 250) {
            return true;
        }
        JSONObject jSONObjectB = pVar.b();
        pVar.f296332g = currPosMs;
        jSONObjectB.put("position", new BigDecimal((currPosMs * 1.0d) / 1000.0d).setScale(3, 4).doubleValue());
        jSONObjectB.put("duration", pVar.f296329d.getDuration());
        pVar.a(new n(null), jSONObjectB);
        return true;
    }
}
