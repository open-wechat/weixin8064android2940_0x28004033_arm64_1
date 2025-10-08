package bl4;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xeffect.WeAudioCls;
import org.json.JSONException;
import org.json.JSONObject;
import vj.x7;

@cv4.b
/* loaded from: classes4.dex */
public final class u extends bv4.w implements me0.i, x7 {

    /* renamed from: d, reason: collision with root package name */
    public static al4.f f16963d;

    public float[] aa(float[] data, String path) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(path, "path");
        long jNInit = WeAudioCls.nInit(path, 2);
        m2.j("MicroMsg.FeatureApiImpl", "getMusicRecResult init ret " + jNInit, null);
        if (jNInit != 0) {
            float[] fArrNApply = WeAudioCls.nApply(jNInit, data);
            WeAudioCls.nRelease(jNInit);
            return fArrNApply;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ret", jNInit);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        g0.INSTANCE.c(31890, "MusicRec", 8, string, Long.valueOf(System.currentTimeMillis()));
        return new float[0];
    }
}
