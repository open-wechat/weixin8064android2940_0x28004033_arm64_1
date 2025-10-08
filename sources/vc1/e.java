package vc1;

import com.tencent.mm.sdk.platformtools.m2;
import j11.p0;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e implements p0 {
    public e(int i16, int[] iArr) {
    }

    @Override // j11.p0
    public String a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("showOrderEntrance", 1);
            String string = jSONObject.toString();
            o.d(string);
            return string;
        } catch (Throwable th6) {
            m2.n("MicroMsg.AppBrand.WeAppNativeExtraDataWeUse", th6, "toJsonString", new Object[0]);
            return "{}";
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        ((e) obj).getClass();
        return o.b(null, null);
    }

    public int hashCode() {
        return (Integer.hashCode(1) * 31) + 0;
    }

    public String toString() {
        return a();
    }
}
