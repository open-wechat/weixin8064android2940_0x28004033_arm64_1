package nh4;

import com.tencent.mm.plugin.websearch.api.circlesearch.CircleSearchInfo;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a {
    public a(i iVar) {
    }

    public final CircleSearchInfo a(JSONObject json) {
        o.g(json, "json");
        return new CircleSearchInfo(Integer.valueOf(json.optInt("searchScene")), json.optString("parentSearchId"), json.optString("extInfo"), Boolean.valueOf(json.optBoolean("skipImageUploading")), json.optString("recommendQuery"), json.optString("imageUrl"), json.optString("imageData"), Integer.valueOf(json.optInt("recommendQueryPullType")), json.optString("reportInfoFor33399"), json.optString("reportSearchStatusInfoFor34875"), json.optString("reportExtInfoFor34875"), Integer.valueOf(json.optInt("webview_scene")));
    }
}
