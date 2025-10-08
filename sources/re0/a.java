package re0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.basic_function.InputBarApi;
import eo4.e;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.p0;
import rg0.j1;

/* loaded from: classes8.dex */
public final class a implements FlutterPlugin, InputBarApi {
    @Override // com.tencent.pigeon.basic_function.InputBarApi
    public List loadShortbarEmojis(String configName) throws JSONException {
        o.g(configName, "configName");
        String strD = ((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().d("IMEmoji");
        if (strD == null) {
            strD = "";
        }
        if (strD.length() == 0) {
            return p0.f327427d;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(strD).getJSONArray(configName);
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                arrayList.add(jSONArray.get(i16).toString());
            }
        } catch (Exception unused) {
            m2.e("MicroMsg.InputBarPlugin", "loadShortbarEmojis failed to parse json from string: ".concat(strD), null);
            arrayList.clear();
        }
        return arrayList;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        m2.j("MicroMsg.InputBarPlugin", "on attached to engine", null);
        InputBarApi.Companion companion = InputBarApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        InputBarApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        m2.j("MicroMsg.InputBarPlugin", "on detached from engine", null);
    }
}
