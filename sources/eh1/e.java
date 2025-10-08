package eh1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import t51.s;
import yr.b4;

/* loaded from: classes7.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f221321d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str) {
        super(0);
        this.f221321d = str;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("deviceId", this.f221321d).put("totalSize", 0).put("usedSize", 0).put("backupUsedSize", 0).put("lastBackupTime", 0).put("cached", false);
        o.d(jSONObjectPut);
        m2.j("MicroMsg.RoamBackup.RoamJsApiEvent", "post event:deviceInfo, data:" + jSONObjectPut, null);
        jSONObjectPut.put("notify_type", "deviceInfo");
        ((s) ((b4) n0.c(b4.class))).da("wxd930c3b7cf7c92e6", jSONObjectPut.toString());
        return f0.f319900a;
    }
}
