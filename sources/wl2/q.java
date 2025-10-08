package wl2;

import android.app.Activity;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;
import g32.z5;
import java.util.HashMap;
import java.util.List;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.c0;
import rg0.j1;
import wq4.ku2;

/* loaded from: classes2.dex */
public final class q {

    /* renamed from: a */
    public final Activity f393433a;

    /* renamed from: b */
    public final ku2 f393434b;

    /* renamed from: c */
    public final String f393435c;

    /* renamed from: d */
    public boolean f393436d;

    /* renamed from: e */
    public long f393437e;

    /* renamed from: f */
    public long f393438f;

    /* renamed from: g */
    public final List f393439g;

    /* renamed from: h */
    public final String f393440h;

    /* renamed from: i */
    public final JSONArray f393441i;

    /* renamed from: j */
    public final HashMap f393442j;

    public q(Activity context, ku2 wxaAdInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(wxaAdInfo, "wxaAdInfo");
        this.f393433a = context;
        this.f393434b = wxaAdInfo;
        this.f393435c = "Finder.WxaAdUIC";
        this.f393439g = c0.i("dismatch", "duplicate", "quality");
        this.f393440h = "good";
        this.f393441i = new JSONArray();
        HashMap map = new HashMap();
        map.put("follow", 2008);
        map.put("like", Integer.valueOf(TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION));
        map.put("double_like", Integer.valueOf(TXLiveConstants.PLAY_EVT_RCV_FIRST_AUDIO_FRAME));
        map.put("big_btn_click", 2025);
        map.put(FFmpegMetadataRetriever.METADATA_KEY_COMMENT, Integer.valueOf(TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC));
        map.put("headimage", Integer.valueOf(TXLiveConstants.PLAY_EVT_CHANGE_ROTATION));
        map.put("nickname", Integer.valueOf(TXLiveConstants.PLAY_EVT_GET_MESSAGE));
        map.put("forward", Integer.valueOf(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED));
        this.f393442j = map;
    }

    public final void a() {
        this.f393436d = true;
        this.f393437e = kc.c();
    }

    public final void b(String str) {
        ku2 ku2Var = this.f393434b;
        String str2 = this.f393435c;
        try {
            Object obj = this.f393442j.get(str);
            if (obj == null) {
                obj = -1;
            }
            int iIntValue = ((Number) obj).intValue();
            String string = ku2Var.getString(5);
            if (string == null) {
                string = "";
            }
            JSONObject jSONObject = new JSONObject(string);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("weapp_extra_data");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObject.put("report_type", 2);
            jSONObject.put("report_link", ku2Var.getString(4));
            jSONObject.put("press_interval", 0);
            jSONObject.put("click_pos", iIntValue);
            jSONObject.put("pos_x", 0);
            jSONObject.put("pos_y", 0);
            jSONObjectOptJSONObject.put("exp_time", this.f393438f);
            jSONObjectOptJSONObject.put("clk_time", kc.c());
            jSONObject.put("weapp_extra_data", jSONObjectOptJSONObject.toString());
            m2.j(str2, "reportNormalAction source=" + str + " clickPos=" + iIntValue, null);
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            j1.d().g(new z5(1, string2));
        } catch (Throwable th6) {
            m2.n(str2, th6, "reportNormalAction " + str, new Object[0]);
        }
    }
}
