package c03;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vt2.o1;

/* loaded from: classes12.dex */
public class m implements o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f18966a;

    public m(n nVar) {
        this.f18966a = nVar;
    }

    public void a(boolean z16, int i16, LinkedList linkedList, LinkedList linkedList2, LinkedList linkedList3, String str) throws JSONException {
        n nVar = this.f18966a;
        if (!z16) {
            nVar.f134947f.a("fail: upload fail: " + i16);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mediaUrl", new JSONArray((Collection) linkedList3));
            if (nVar.f18968h != 1) {
                jSONObject.put("thumbUrl", str);
            } else {
                jSONObject.put("thumbUrl", "");
            }
        } catch (JSONException e16) {
            m2.n("LiteAppJsApiUploadGameMediaFile", e16, "", new Object[0]);
        }
        nVar.f134947f.d(jSONObject, false);
    }
}
