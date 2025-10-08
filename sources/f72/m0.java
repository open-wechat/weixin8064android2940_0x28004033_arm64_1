package f72;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import zd2.v0;

/* loaded from: classes.dex */
public final class m0 extends x {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(y62.k controller, com.tencent.mm.plugin.lite.s liteAppStore) {
        super(controller, liteAppStore);
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(liteAppStore, "liteAppStore");
    }

    @Override // f72.x
    public boolean d(long j16, String str, Object obj, int i16) {
        Boolean boolValueOf = null;
        try {
            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject == null) {
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
                jSONObject = new JSONObject((String) obj);
            }
            boolValueOf = Boolean.valueOf(jSONObject.getBoolean("mute"));
        } catch (Throwable th6) {
            m2.n("GamePendantLiteAppApi", th6, "", new Object[0]);
        }
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            y62.k kVar = this.f226338a;
            ((v0) kVar.business(v0.class)).p6(zBooleanValue);
            if (zBooleanValue) {
                ei0.v0 v0VarD3 = kVar.D3();
                if (v0VarD3 != null) {
                    v0VarD3.b0(true);
                }
            } else {
                ei0.v0 v0VarD32 = kVar.D3();
                if (v0VarD32 != null) {
                    v0VarD32.b0(false);
                }
            }
        }
        return false;
    }

    @Override // f72.x
    public String e() {
        return "setMicMute";
    }
}
