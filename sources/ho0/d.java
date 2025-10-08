package ho0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class d implements com.tencent.maas.speech.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f263504a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f263505b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ do0.g f263506c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f263507d;

    public d(k kVar, String str, do0.g gVar, boolean z16) {
        this.f263504a = kVar;
        this.f263505b = str;
        this.f263506c = gVar;
        this.f263507d = z16;
    }

    @Override // com.tencent.maas.speech.d
    public final void a(ByteBuffer byteBuffer, MJError mJError, int i16, int i17) {
        JSONObject jSONObjectA = k.a(this.f263504a, this.f263505b, byteBuffer, mJError, i16, i17);
        if (jSONObjectA != null) {
            String str = this.f263506c.f215130a;
            k kVar = this.f263504a;
            kVar.getClass();
            int iOptInt = jSONObjectA.optInt("ack_seq");
            Integer num = (Integer) ((LinkedHashMap) kVar.f263553g).get(str);
            h hVar = kVar.f263551e;
            if (num != null && iOptInt == num.intValue()) {
                hVar.b(str, u.f263604h);
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray("results");
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(0) : null;
            JSONArray jSONArrayOptJSONArray2 = jSONObjectA.optJSONArray("vad_speak_ts");
            boolean zOptBoolean = jSONObjectA.optBoolean("is_final");
            if (!zOptBoolean && (jSONObjectOptJSONObject == null || jSONArrayOptJSONArray2 == null)) {
                m2.e("AudioRecognitionService", "parseStreamResponseData: results == null isFinal false", null);
                return;
            }
            List listA = jSONObjectOptJSONObject != null ? do0.a.a(jSONObjectOptJSONObject, true) : ph5.p0.f327427d;
            listA.toString();
            hVar.c(str, listA, zOptBoolean, this.f263507d);
        }
    }
}
