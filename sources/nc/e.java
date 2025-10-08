package nc;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.framework.dynamic_module.realname.WXPLiteAppRealnameService$resultEvent$1;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.RealnameVerifyGuardianResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import dl.rp;
import kotlin.jvm.internal.o;
import nc.b;
import nc.e;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public b f309771a;

    /* renamed from: b, reason: collision with root package name */
    public final WXPLiteAppRealnameService$resultEvent$1 f309772b;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.liteapp.framework.dynamic_module.realname.WXPLiteAppRealnameService$resultEvent$1] */
    public e() {
        final b0 b0Var = b0.f50648d;
        this.f309772b = new IListener<RealnameVerifyGuardianResultEvent>(b0Var) { // from class: com.tencent.liteapp.framework.dynamic_module.realname.WXPLiteAppRealnameService$resultEvent$1
            {
                this.__eventId = 1142547354;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                RealnameVerifyGuardianResultEvent event = (RealnameVerifyGuardianResultEvent) iEvent;
                o.g(event, "event");
                rp rpVar = event.f51996g;
                int i16 = rpVar.f214007a;
                e eVar = this.f27517d;
                if (i16 == 1) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("UnderAgeResult", "1");
                    if (!x8.K0(rpVar.f214008b)) {
                        jSONObject.putOpt("appid", rpVar.f214008b);
                    }
                    if (!x8.K0(rpVar.f214009c)) {
                        jSONObject.putOpt(ConstantsKinda.INTENT_LITEAPP_PATH, rpVar.f214009c);
                    }
                    if (!x8.K0(rpVar.f214010d)) {
                        jSONObject.putOpt("query", rpVar.f214010d);
                    }
                    b bVar = eVar.f309771a;
                    if (bVar == null) {
                        o.o("verifyParentCallback");
                        throw null;
                    }
                    bVar.onCall(jSONObject);
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("UnderAgeResult", "0");
                    b bVar2 = eVar.f309771a;
                    if (bVar2 == null) {
                        o.o("verifyParentCallback");
                        throw null;
                    }
                    bVar2.onCall(jSONObject2);
                }
                dead();
                return false;
            }
        };
    }
}
