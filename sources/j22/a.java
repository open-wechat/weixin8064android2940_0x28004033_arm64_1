package j22;

import ah0.v;
import android.content.Context;
import android.util.Base64;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import by1.g;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import iw1.f0;
import kotlin.jvm.internal.o;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.c;
import wk5.i0;
import wq4.bb2;
import wq4.jb2;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f276204a = new a();

    public static void a(a aVar, Context context, String str, int i16, int i17, jb2 jb2Var, JSONObject jSONObject, int i18, Object obj) throws JSONException {
        long j16;
        String string;
        String string2;
        bb2 bb2Var;
        String str2 = "";
        String eid = (i18 & 2) != 0 ? "" : str;
        if ((i18 & 4) != 0) {
            i16 = 0;
        }
        if ((i18 & 8) != 0) {
            i17 = 138;
        }
        if ((i18 & 16) != 0) {
            jb2Var = null;
        }
        if ((i18 & 32) != 0) {
            jSONObject = null;
        }
        aVar.getClass();
        o.g(context, "context");
        o.g(eid, "eid");
        String strYa = ((g) ((f0) n0.c(f0.class))).ya();
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String str3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126832o;
        String strValueOf = String.valueOf(kc.a());
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jb2Var != null) {
            try {
                j16 = jb2Var.getLong(0);
            } catch (JSONException e16) {
                m2.e("FinderMusicReporter", e16.getMessage(), null);
            }
        } else {
            j16 = 0;
        }
        jSONObject.put("music_profile_id", v.t(j16));
        if (jb2Var == null || (bb2Var = (bb2) jb2Var.getCustom(3)) == null || (string = bb2Var.getString(12)) == null) {
            string = "";
        }
        jSONObject.put("songid", string);
        if (jb2Var != null && (string2 = jb2Var.getString(15)) != null) {
            str2 = string2;
        }
        jSONObject.put("audioId", str2);
        m2.j("FinderMusicReporter", "report21875 sessionId:" + strYa + " contextId:" + str3 + " commentScene:" + i17 + " action:" + i16 + " eid:" + eid + " udf_kv:" + jSONObject, null);
        g0 g0Var = g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(i17);
        Integer numValueOf2 = Integer.valueOf(i16);
        String string3 = jSONObject.toString();
        o.f(string3, "toString(...)");
        g0Var.c(21875, strYa, str3, numValueOf, numValueOf2, strValueOf, eid, i0.r(string3, ",", ";", false));
    }

    public final void b(Context context, int i16, jb2 jb2Var, int i17, String wording) {
        o.g(context, "context");
        o.g(wording, "wording");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("jump_type", i17);
            byte[] bytes = wording.getBytes(c.f393260a);
            o.f(bytes, "getBytes(...)");
            jSONObject.put("wording", Base64.encodeToString(bytes, 2));
        } catch (JSONException e16) {
            m2.e("FinderMusicReporter", e16.getMessage(), null);
        }
        a(this, context, "music_people_cell", i16, 0, jb2Var, jSONObject, 8, null);
    }
}
