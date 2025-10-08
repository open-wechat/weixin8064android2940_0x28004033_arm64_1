package com.tencent.mm.autogen.events;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.ba;
import dl.ca;
import org.json.JSONException;
import org.json.JSONObject;
import oy0.f;

/* loaded from: classes13.dex */
public final class FavoriteOperationEvent extends IEvent {

    /* renamed from: g */
    public final ba f51591g = new ba();

    /* renamed from: h */
    public final ca f51592h = new ca();

    public FavoriteOperationEvent() {
        this.f181875e = false;
        this.f181874d = null;
    }

    public JSONObject f() throws JSONException {
        ca caVar = this.f51592h;
        ba baVar = this.f51591g;
        JSONObject jSONObject = new JSONObject();
        try {
            f.b(jSONObject, "type", Integer.valueOf(baVar.f212390a));
            f.b(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_TITLE, baVar.f212391b);
            f.b(jSONObject, "desc", baVar.f212392c);
            f.b(jSONObject, "favProtoItem", baVar.f212393d);
            f.b(jSONObject, "favLocalId", Long.valueOf(baVar.f212394e));
            baVar.getClass();
            f.b(jSONObject, "tags", null);
            f.b(jSONObject, "favDataItem", baVar.f212395f);
            f.b(jSONObject, "dataIntent", baVar.f212396g);
            baVar.getClass();
            f.b(jSONObject, "favInfoListener", null);
            f.b(jSONObject, "context", baVar.f212397h);
            f.b(jSONObject, "handler", baVar.f212398i);
            f.b(jSONObject, "uiCallback", baVar.f212399j);
            f.b(jSONObject, "toUser", baVar.f212400k);
            f.b(jSONObject, "editText", baVar.f212401l);
            f.b(jSONObject, "voiceType", Integer.valueOf(baVar.f212402m));
            f.b(jSONObject, "voiceDuration", Integer.valueOf(baVar.f212403n));
            f.b(jSONObject, ConstantsKinda.INTENT_LITEAPP_PATH, baVar.f212404o);
            f.b(jSONObject, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, baVar.f212405p);
            f.b(jSONObject, "favIdList", baVar.f212406q);
            f.b(jSONObject, "dataIdList", baVar.f212407r);
            f.b(jSONObject, "favReportInfo", baVar.f212408s);
            f.b(jSONObject, "delType", Integer.valueOf(baVar.f212409t));
            f.b(jSONObject, "favScene", Integer.valueOf(baVar.f212410u));
        } catch (Exception unused) {
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            f.b(jSONObject2, "ret", Integer.valueOf(caVar.f212472a));
            caVar.getClass();
            f.b(jSONObject2, "record", null);
            f.b(jSONObject2, "tags", caVar.f212473b);
            f.b(jSONObject2, ConstantsKinda.INTENT_LITEAPP_PATH, caVar.f212474c);
            f.b(jSONObject2, "thumbPath", caVar.f212475d);
            f.b(jSONObject2, "thumbUrl", caVar.f212476e);
            f.b(jSONObject2, "exportInfo", caVar.f212477f);
            f.b(jSONObject2, "favDB", caVar.f212478g);
            f.b(jSONObject2, "wrapperList", caVar.f212479h);
            caVar.getClass();
            Boolean bool = Boolean.FALSE;
            f.b(jSONObject2, "isPlay", bool);
            caVar.getClass();
            f.b(jSONObject2, "resumePlay", bool);
            f.b(jSONObject2, "isPause", Boolean.valueOf(caVar.f212480i));
            caVar.getClass();
            f.b(jSONObject2, "getProgress", Double.valueOf(0.0d));
            f.b(jSONObject2, "dataList", caVar.f212481j);
        } catch (Exception unused2) {
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("data", jSONObject);
            jSONObject3.put("result", jSONObject2);
        } catch (Exception unused3) {
        }
        return jSONObject3;
    }
}
