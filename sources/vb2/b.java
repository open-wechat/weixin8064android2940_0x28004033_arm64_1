package vb2;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import gl.d4;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import md2.j4;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: b */
    public static long f380800b;

    /* renamed from: f */
    public static boolean f380804f;

    /* renamed from: a */
    public static final b f380799a = new b();

    /* renamed from: c */
    public static final ArrayList f380801c = new ArrayList();

    /* renamed from: d */
    public static final g f380802d = h.a(a.f380798d);

    /* renamed from: e */
    public static final String f380803e = "FinderMagicLiveCardTestConfigKey";

    public final String a() throws JSONException {
        String str;
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_finder_live_game_dynamic_frame_set_data, "", true);
        m2.j("Finder.FinderLiveFrameSetDataLoader", "exptGameFrameSetData:%s", strFa);
        if (TextUtils.isEmpty(strFa)) {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt(d4.COL_ID, "portrait_game_ai_interpreter");
            jSONObject.putOpt("parentId", "game_player_frame_set_container");
            jSONObject.putOpt("portrait", 1);
            jSONObject.putOpt("bit", 0);
            jSONObject.putOpt("marginRight", 12);
            jSONObject.putOpt("marginBottom", 4);
            jSONObject.putOpt("width", 84);
            jSONObject.putOpt("height", 20);
            jSONObject.putOpt("alignParentRight", 1);
            jSONObject.putOpt("alignParentBottom", 1);
            JSONObject jSONObject2 = new JSONObject();
            str = "";
            jSONObject2.putOpt(d4.COL_ID, "landscape_game_bottom_right");
            jSONObject2.putOpt("parentId", "game_player_frame_set_container");
            jSONObject2.putOpt("landscape", 1);
            jSONObject2.putOpt("clearScreen", 1);
            jSONObject2.putOpt("bit", 3);
            jSONObject2.putOpt("marginRight", 24);
            jSONObject2.putOpt("marginBottom", 90);
            jSONObject2.putOpt("width", 136);
            jSONObject2.putOpt("height", 115);
            jSONObject2.putOpt("alignParentRight", 1);
            jSONObject2.putOpt("alignParentBottom", 1);
            jSONArray.put(jSONObject);
            jSONArray.put(jSONObject2);
            m2.j("Finder.FinderLiveFrameSetDataLoader", "loadDefaultConfig:%s", jSONArray.toString());
            strFa = jSONArray.toString();
            o.f(strFa, "toString(...)");
        } else {
            str = "";
        }
        if (j4.f304079a.E()) {
            String strT = ((r4) ((n) f380802d).getValue()).t(f380803e, str);
            o.d(strT);
            if (strT.length() == 0) {
                m2.j("Finder.FinderLiveFrameSetDataLoader", "debugMode exptGameFrameSetData null", null);
            } else {
                f380804f = true;
                m2.j("Finder.FinderLiveFrameSetDataLoader", "debugMode exptGameFrameSetData not null:".concat(strT), null);
                strFa = strT;
            }
        }
        o.d(strFa);
        return strFa;
    }
}
