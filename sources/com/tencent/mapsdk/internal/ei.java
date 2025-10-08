package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.map.tools.json.JsonParser;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.mapsdk.internal.el;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class ei implements JsonParser.Deserializer<el.a.C0029a.AbstractC0030a> {
    private static el.a.C0029a.AbstractC0030a a(Object obj) throws JSONException {
        if (obj == null || !(obj instanceof JSONObject)) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        String string = jSONObject.getString("type");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        if ("Point".equalsIgnoreCase(string)) {
            return (el.a.C0029a.AbstractC0030a) JsonUtils.parseToModel(jSONObject, el.a.C0029a.d.class, new Object[0]);
        }
        if ("Points".equalsIgnoreCase(string)) {
            return (el.a.C0029a.AbstractC0030a) JsonUtils.parseToModel(jSONObject, el.a.C0029a.e.class, new Object[0]);
        }
        if ("Line".equalsIgnoreCase(string)) {
            return (el.a.C0029a.AbstractC0030a) JsonUtils.parseToModel(jSONObject, el.a.C0029a.b.class, new Object[0]);
        }
        if (ExifInterface.TAG_MODEL.equalsIgnoreCase(string)) {
            return (el.a.C0029a.AbstractC0030a) JsonUtils.parseToModel(jSONObject, el.a.C0029a.c.class, new Object[0]);
        }
        return null;
    }

    @Override // com.tencent.map.tools.json.JsonParser.Deserializer
    public final /* synthetic */ el.a.C0029a.AbstractC0030a deserialize(Object obj, String str, Object obj2) throws JSONException {
        if (obj2 == null || !(obj2 instanceof JSONObject)) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) obj2;
        String string = jSONObject.getString("type");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        if ("Point".equalsIgnoreCase(string)) {
            return (el.a.C0029a.AbstractC0030a) JsonUtils.parseToModel(jSONObject, el.a.C0029a.d.class, new Object[0]);
        }
        if ("Points".equalsIgnoreCase(string)) {
            return (el.a.C0029a.AbstractC0030a) JsonUtils.parseToModel(jSONObject, el.a.C0029a.e.class, new Object[0]);
        }
        if ("Line".equalsIgnoreCase(string)) {
            return (el.a.C0029a.AbstractC0030a) JsonUtils.parseToModel(jSONObject, el.a.C0029a.b.class, new Object[0]);
        }
        if (ExifInterface.TAG_MODEL.equalsIgnoreCase(string)) {
            return (el.a.C0029a.AbstractC0030a) JsonUtils.parseToModel(jSONObject, el.a.C0029a.c.class, new Object[0]);
        }
        return null;
    }
}
