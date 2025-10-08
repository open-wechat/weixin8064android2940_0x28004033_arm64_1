package b32;

import android.content.ContentValues;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentValues f11606d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(ContentValues contentValues) {
        super(0);
        this.f11606d = contentValues;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, JSONException, InstantiationException {
        String str = "";
        int i16 = 0;
        int i17 = 0;
        for (Map.Entry entry : s1.B3.entrySet()) {
            byte[] asByteArray = this.f11606d.getAsByteArray((String) entry.getKey());
            if (asByteArray != null) {
                if (!(asByteArray.length == 0)) {
                    Object objNewInstance = ((Class) entry.getValue()).newInstance();
                    i16++;
                    try {
                        kotlin.jvm.internal.o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.protobuf.BaseProtoBuf");
                        ((com.tencent.mm.protobuf.f) objNewInstance).parseFrom(asByteArray);
                    } catch (Exception unused) {
                        i17++;
                        str = str + objNewInstance.getClass().getSimpleName() + '#';
                    }
                }
            }
        }
        if (i16 > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("parse_count", i16);
                jSONObject.put("error_count", i17);
                jSONObject.put("error", str);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                String strR = wk5.i0.r(string, ",", ";", false);
                m2.j("LocalFinderContact", strR, null);
                wp2.e.a(wp2.e.f394228a, 0, "KeyContactParseError", strR, 1, null);
            } catch (JSONException unused2) {
            }
        }
        return oh5.f0.f319900a;
    }
}
