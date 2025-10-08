package ic;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d {

    /* renamed from: a */
    public final long f269224a;

    /* renamed from: b */
    public final String f269225b;

    /* renamed from: c */
    public final long f269226c;

    /* renamed from: d */
    public final long f269227d;

    /* renamed from: e */
    public final int f269228e;

    /* renamed from: f */
    public final boolean f269229f;

    public d(long j16, String str, long j17, long j18, int i16, boolean z16) {
        this.f269224a = j16;
        this.f269225b = str;
        this.f269226c = j17;
        this.f269227d = j18;
        this.f269228e = i16;
        this.f269229f = z16;
    }

    public final void a(Object obj, boolean z16, boolean z17) {
        if (this.f269227d <= 0) {
            return;
        }
        Object jSONObject = obj == null ? new JSONObject() : obj;
        boolean z18 = jSONObject instanceof ByteBuffer;
        boolean z19 = this.f269229f;
        long j16 = this.f269224a;
        String str = this.f269225b;
        if (z18) {
            LiteAppCenter.DynamicModuleCallback(this.f269225b, this.f269224a, this.f269226c, this.f269227d, "{\"__id\":" + LiteAppCenter.setBuffer(str, j16, ((ByteBuffer) jSONObject).array(), z19) + "}", z17, z16, this.f269229f);
        } else if (jSONObject instanceof String) {
            String str2 = (String) jSONObject;
            if (!LiteAppCenter.isJson(str2)) {
                str2 = "\"" + LiteAppCenter.escapeString(str2) + "\"";
            }
            LiteAppCenter.DynamicModuleCallback(this.f269225b, this.f269224a, this.f269226c, this.f269227d, str2, z17, z16, this.f269229f);
        } else if (jSONObject instanceof a) {
            LiteAppCenter.DynamicModuleCallback(this.f269225b, this.f269224a, this.f269226c, this.f269227d, g.a((a) jSONObject, str, j16, z19), z17, z16, this.f269229f);
        } else {
            LiteAppCenter.DynamicModuleCallback(this.f269225b, this.f269224a, this.f269226c, this.f269227d, jSONObject.toString(), z17, z16, this.f269229f);
        }
        if (z16) {
            return;
        }
        LiteAppCenter.executingDynamicModuleMap.remove(Integer.valueOf(this.f269228e));
    }
}
