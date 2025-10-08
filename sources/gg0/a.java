package gg0;

import android.database.Cursor;
import gl.o3;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a extends ig0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Cursor f246806a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f246807b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f246808c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f246809d;

    public a(b bVar, Cursor cursor, List list, Map map) {
        this.f246809d = bVar;
        this.f246806a = cursor;
        this.f246807b = list;
        this.f246808c = map;
    }

    @Override // ig0.b
    public ig0.a a(Map map) throws JSONException {
        Cursor cursor = this.f246806a;
        if (!cursor.moveToNext()) {
            return null;
        }
        o3 o3Var = new o3();
        o3Var.convertFrom(cursor);
        b bVar = this.f246809d;
        bVar.getClass();
        StringBuilder sb6 = new StringBuilder();
        try {
            JSONObject jSONObject = new JSONObject(new String(qg0.b.a(o3Var.field_feature_str.getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.ISO_8859_1));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objValueOf = jSONObject.get(next);
                if (objValueOf instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objValueOf;
                    int length = jSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        sb6.append(map.get(next + ":arr:" + i16));
                        sb6.append(":");
                        sb6.append(jSONArray.get(i16));
                        sb6.append(" ");
                    }
                } else {
                    if (objValueOf instanceof String) {
                        objValueOf = Float.valueOf(qg0.a.a((String) objValueOf));
                    }
                    sb6.append(map.get(next));
                    sb6.append(":");
                    sb6.append(objValueOf);
                    sb6.append(" ");
                }
            }
            sb6.append("\n");
        } catch (JSONException unused) {
        }
        String string = sb6.toString();
        ig0.a aVar = new ig0.a();
        aVar.f269871a = string;
        aVar.f269873c = o3Var.field_label;
        bVar.getClass();
        boolean z16 = Math.random() >= 0.2d;
        aVar.f269872b = z16;
        if (z16) {
            this.f246807b.add(o3Var.field_sample_uid);
        }
        return aVar;
    }
}
