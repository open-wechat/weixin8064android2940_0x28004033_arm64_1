package com.tencent.mm.plugin.websearch;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import yb0.g3;

/* loaded from: classes.dex */
public class y implements es2.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f171698d;

    public y(d0 d0Var) {
        this.f171698d = d0Var;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) throws JSONException {
        int i16 = uVar.f233128c;
        d0 d0Var = this.f171698d;
        if (i16 == -3 || i16 == -2 || i16 == -1) {
            ((cj4.e) ((g3) bv4.n0.c(g3.class))).Ca(((Integer) d0Var.f171505s.f233043m).intValue(), "");
            return;
        }
        if (i16 != 0) {
            return;
        }
        List list = uVar.f233130e;
        if (list == null || list.size() == 0) {
            m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "local contact search size 0", null);
            ((cj4.e) ((g3) bv4.n0.c(g3.class))).Ca(((Integer) d0Var.f171505s.f233043m).intValue(), "");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray2 = new JSONArray();
            for (fs2.w wVar : uVar.f233130e) {
                if (wVar.f233142b == 131072) {
                    jSONArray2.put(d0.a(wVar, uVar.f233129d));
                }
            }
            jSONObject2.put("items", jSONArray2);
            jSONObject2.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, a3.f181960a.getString(R.string.f48017fh2));
            jSONObject2.put("count", jSONArray2.length());
            jSONObject2.put("type", 3);
            jSONArray.put(jSONObject2);
            jSONObject.put("data", jSONArray);
            jSONObject.put("ret", 0);
            ((cj4.e) ((g3) bv4.n0.c(g3.class))).Ca(((Integer) d0Var.f171505s.f233043m).intValue(), jSONObject.toString());
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.FTSWebSearchLogic", e16, "onSearchDone", new Object[0]);
        }
    }
}
