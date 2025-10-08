package i33;

import android.graphics.Color;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import l23.a0;
import org.json.JSONArray;
import org.json.JSONObject;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class a implements o4 {

    /* renamed from: d */
    public final /* synthetic */ a0 f266600d;

    /* renamed from: e */
    public final /* synthetic */ e f266601e;

    public a(a0 a0Var, e eVar) {
        this.f266600d = a0Var;
        this.f266601e = eVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        JSONArray jSONArrayOptJSONArray = this.f266600d.optJSONArray("itemList");
        if (jSONArrayOptJSONArray != null) {
            if (!(jSONArrayOptJSONArray.length() > 0)) {
                jSONArrayOptJSONArray = null;
            }
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                    if (jSONObjectOptJSONObject != null) {
                        int iOptInt = jSONObjectOptJSONObject.optInt("idx", 0);
                        String str = "";
                        String strOptString = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
                        String strOptString2 = jSONObjectOptJSONObject.optString("lightColor", "");
                        String strOptString3 = jSONObjectOptJSONObject.optString("darkColor", "");
                        this.f266601e.getClass();
                        if (oj.C()) {
                            if (strOptString3 != null) {
                                str = strOptString3;
                            }
                        } else if (strOptString2 != null) {
                            str = strOptString2;
                        }
                        int color = Color.parseColor(str);
                        int iArgb = Color.argb(Color.alpha(color), Color.red(color), Color.green(color), Color.blue(color));
                        g4Var.d(iOptInt, iArgb, strOptString);
                        m2.j("MBJsApiShowActionSheet", "itemIdx: " + iOptInt + ", itemTitle: " + strOptString + ", itemlightColor: " + strOptString2 + ", itemdarkColor: " + strOptString3 + ", itemColor: " + iArgb + ", isDarkMode: " + oj.C(), null);
                    }
                }
            }
        }
    }
}
