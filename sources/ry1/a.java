package ry1;

import android.content.Intent;
import android.util.Base64;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ShellExecEvent;
import com.tencent.mm.plugin.expt.shell.ExptServiceShell$listener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import dl.lu;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONObject;
import oy1.e;
import ry1.a;
import vs4.c;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f350660a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final ExptServiceShell$listener$1 f350661b;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.expt.shell.ExptServiceShell$listener$1] */
    static {
        final b0 b0Var = b0.f50648d;
        f350661b = new IListener<ShellExecEvent>(b0Var) { // from class: com.tencent.mm.plugin.expt.shell.ExptServiceShell$listener$1
            {
                this.__eventId = -2024436119;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Throwable {
                ShellExecEvent event = (ShellExecEvent) iEvent;
                o.g(event, "event");
                if (c.a()) {
                    lu luVar = event.f52119g;
                    if (o.b(luVar.f213543b, "wechat.shell.EXPT_TEST")) {
                        HashMap map = a.f350660a;
                        Intent intent = luVar.f213542a;
                        o.f(intent, "intent");
                        int intExtra = intent.getIntExtra("action", 0);
                        m2.j("MicroMsg.ExptServiceShell", "receive intent action:" + intExtra, null);
                        HashMap map2 = a.f350660a;
                        if (intExtra == 1) {
                            map2.clear();
                            String stringExtra = intent.getStringExtra("config_path");
                            m2.j("MicroMsg.ExptServiceShell", "configPath:" + stringExtra, null);
                            if (w6.k(stringExtra)) {
                                String strN = w6.N(stringExtra);
                                m2.j("MicroMsg.ExptServiceShell", "receive config:" + strN, null);
                                try {
                                    JSONArray jSONArray = new JSONArray(strN);
                                    int length = jSONArray.length();
                                    for (int i16 = 0; i16 < length; i16++) {
                                        JSONObject jSONObject = jSONArray.getJSONObject(i16);
                                        String strOptString = jSONObject.optString("ExptKey");
                                        String strOptString2 = jSONObject.optString("ExptVal");
                                        if (strOptString2 == null) {
                                            strOptString2 = "";
                                        }
                                        if (!(strOptString == null || strOptString.length() == 0)) {
                                            o.d(strOptString);
                                            map2.put(strOptString, strOptString2);
                                            m2.j("MicroMsg.ExptServiceShell", "dispatch key:" + strOptString + " value:" + strOptString2, null);
                                        }
                                    }
                                } catch (Exception e16) {
                                    m2.n("MicroMsg.ExptServiceShell", e16, "parse config json error", new Object[0]);
                                }
                            }
                            if (map2.size() > 0) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("ExptId", 207);
                                jSONObject2.put("GroupId", 1883);
                                jSONObject2.put("ExptSequence", 1);
                                jSONObject2.put("Priority", 1);
                                jSONObject2.put("NeedReport", 0);
                                jSONObject2.put("StartTime", 0);
                                jSONObject2.put("EndTime", 0);
                                JSONArray jSONArray2 = new JSONArray();
                                for (Map.Entry entry : map2.entrySet()) {
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("Key", entry.getKey());
                                    byte[] bytes = ((String) entry.getValue()).getBytes(wk5.c.f393260a);
                                    o.f(bytes, "getBytes(...)");
                                    jSONObject3.put("Val", Base64.encodeToString(bytes, 0));
                                    jSONArray2.put(jSONObject3);
                                }
                                jSONObject2.put("Args", jSONArray2);
                                e.Hb().Rb(jSONObject2.toString());
                            }
                        } else if (intExtra != 2) {
                            m2.e("MicroMsg.ExptServiceShell", "unknown action", null);
                        } else {
                            map2.clear();
                            e.Hb().Jc(1);
                        }
                    }
                }
                return true;
            }
        };
    }
}
