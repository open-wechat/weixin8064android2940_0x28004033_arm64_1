package vt0;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f385978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(List list) {
        super(1);
        this.f385978d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject jsonObject = (JSONObject) obj;
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        String string = jsonObject.getString("mimeType");
        String string2 = jsonObject.getString("imagePath");
        int iOptInt = jsonObject.optInt("imageWidth", 0);
        int iOptInt2 = jsonObject.optInt("imageHeight", 0);
        boolean zOptBoolean = jsonObject.optBoolean("isLivePhoto", false);
        String strOptString = jsonObject.optString("livePhotoVideoPath", "");
        String strOptString2 = jsonObject.optString("imageName", "");
        int iOptInt3 = jsonObject.optInt("imageSize", 0);
        String strOptString3 = jsonObject.optString("livePhotoFileName", "");
        int iOptInt4 = jsonObject.optInt("livePhotoFileSize", 0);
        double dOptDouble = jsonObject.optDouble("longitude", 0.0d);
        double dOptDouble2 = jsonObject.optDouble("latitude", 0.0d);
        kotlin.jvm.internal.o.d(string);
        kotlin.jvm.internal.o.d(string2);
        kotlin.jvm.internal.o.d(strOptString);
        kotlin.jvm.internal.o.d(strOptString2);
        kotlin.jvm.internal.o.d(strOptString3);
        this.f385978d.add(new v0(string, string2, iOptInt, iOptInt2, zOptBoolean, strOptString, strOptString2, iOptInt3, strOptString3, iOptInt4, dOptDouble2, dOptDouble));
        return oh5.f0.f319900a;
    }
}
