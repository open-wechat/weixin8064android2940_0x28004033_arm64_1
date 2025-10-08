package ho0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.nio.ByteBuffer;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class i implements com.tencent.maas.speech.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f263536a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f263537b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f263538c;

    public i(k kVar, String str, String str2) {
        this.f263536a = kVar;
        this.f263537b = str;
        this.f263538c = str2;
    }

    @Override // com.tencent.maas.speech.d
    public final void a(ByteBuffer byteBuffer, MJError mJError, int i16, int i17) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectA = k.a(this.f263536a, this.f263537b, byteBuffer, mJError, i16, i17);
        if (jSONObjectA != null) {
            String str = this.f263538c;
            kotlin.jvm.internal.o.d(str);
            k kVar = this.f263536a;
            kVar.getClass();
            boolean zB = kotlin.jvm.internal.o.b(jSONObjectA.optString("voice_id"), str);
            String str2 = this.f263537b;
            h hVar = kVar.f263551e;
            if (zB) {
                hVar.b(str2, u.f263604h);
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject(ShareConstants.RES_PATH);
            JSONObject jSONObjectOptJSONObject2 = (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("sentences")) == null) ? null : jSONArrayOptJSONArray.optJSONObject(0);
            List listA = jSONObjectOptJSONObject2 != null ? do0.a.a(jSONObjectOptJSONObject2, false) : ph5.p0.f327427d;
            listA.toString();
            hVar.a(str2, listA, true);
        }
    }
}
