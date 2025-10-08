package p003if;

import af.c;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.appbrand.jsapi.w0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tav.core.AssetExtension;
import lf.a;
import org.json.JSONObject;
import ze.f;

/* loaded from: classes8.dex */
public class g0 extends c {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f269685i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(f fVar, a aVar, w0 w0Var) {
        super(aVar, w0Var);
        this.f269685i = fVar;
    }

    @Override // af.c
    public void a(String str, f fVar) {
        c(fVar);
        JSONObject jSONObjectA = fVar.a();
        if (str.contains("insert") || str.contains("update")) {
            if (jSONObjectA.has(V2TXJSAdapterConstants.PLAYER_KEY_AUTO_PLAY)) {
                this.f2778d = jSONObjectA.optBoolean(V2TXJSAdapterConstants.PLAYER_KEY_AUTO_PLAY);
            }
            Boolean boolValueOf = jSONObjectA.has("autoRotation") ? Boolean.valueOf(jSONObjectA.optBoolean("autoRotation", false)) : null;
            if (boolValueOf != null) {
                this.f2779e = boolValueOf.booleanValue();
            }
        } else if (str.contains("operate")) {
            String strOptString = jSONObjectA.optString("type");
            if (!x8.K0(strOptString) && strOptString.equalsIgnoreCase(AssetExtension.SCENE_PLAY)) {
                this.f2778d = true;
            }
        } else if (str.contains("remove")) {
            this.f2778d = false;
        }
        this.f269685i.B();
    }

    @Override // af.c
    public boolean b() {
        return !this.f269685i.S;
    }
}
