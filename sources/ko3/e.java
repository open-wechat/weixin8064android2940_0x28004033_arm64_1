package ko3;

import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class e {
    public e(kotlin.jvm.internal.i iVar) {
    }

    public final f a(JSONObject json, lo3.f fVar) throws JSONException, IllegalAccessException, InstantiationException {
        o.g(json, "json");
        String string = json.getString(d4.COL_ID);
        int i16 = json.getInt("i");
        String string2 = json.getString("cb");
        long j16 = json.getLong("t");
        boolean z16 = json.getBoolean("o");
        try {
        } catch (Exception e16) {
            m2.n("MicroMsg.MTimer", e16, "getKV error", new Object[0]);
        }
        if (fVar != null) {
            o.d(string);
            return new f(string, i16, fVar, j16, z16);
        }
        if (!z16) {
            m2.j("MicroMsg.MTimer", "%s, newTask not offline type", json.toString());
            return null;
        }
        Object objNewInstance = Class.forName(string2).newInstance();
        if (objNewInstance != null && (objNewInstance instanceof lo3.f)) {
            o.d(string);
            return new f(string, i16, (lo3.f) objNewInstance, j16, z16);
        }
        return null;
    }
}
