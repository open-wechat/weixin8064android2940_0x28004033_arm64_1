package q22;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.repairer.config.location.RepairerConfigPOIEnablePrefetchList;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import fk2.f3;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.o;
import nt0.w1;
import oh5.l;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;
import pp2.k9;
import pp2.l8;
import wq4.al2;
import wq4.kw5;
import wq4.yw4;

/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a */
    public static final e f332550a = new e();

    public final Map a(Context context, Intent intent) {
        String stringExtra;
        String strT;
        String string;
        o.g(context, "context");
        kw5 kw5Var = new kw5();
        byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("key_location") : null;
        String str = "";
        if (byteArrayExtra == null) {
            kw5Var = null;
        } else {
            try {
                kw5Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (intent == null || (stringExtra = intent.getStringExtra("key_extra_info")) == null) {
            stringExtra = "";
        }
        long longExtra = intent != null ? intent.getLongExtra("key_from_object_id", 0L) : 0L;
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("key_from_type") : null;
        l8 l8Var = serializableExtra instanceof l8 ? (l8) serializableExtra : null;
        if (l8Var == null) {
            l8Var = l8.f329500d;
        }
        int i16 = (l8Var == l8.f329501e || !new RepairerConfigPOIEnablePrefetchList().o()) ? 0 : 1;
        l[] lVarArr = new l[4];
        if (longExtra == 0) {
            strT = intent != null ? intent.getStringExtra("key_sns_feed_id") : null;
            if (strT == null) {
                strT = w1.s();
            }
        } else {
            strT = v.t(longExtra);
        }
        lVarArr[0] = new l("source_feedid", strT);
        lVarArr[1] = new l("ref_commentscene", stringExtra);
        if (kw5Var != null && (string = kw5Var.getString(5)) != null) {
            str = string;
        }
        lVarArr[2] = new l("poiid", str);
        lVarArr[3] = new l("is_pre_load", Integer.valueOf(i16));
        Map mapJ = c1.j(lVarArr);
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3();
        Map mapK = c1.k(new l("finder_context_id", al2VarJ3.getString(1)), new l("finder_tab_context_id", al2VarJ3.getString(2)), new l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))), new l("source_session_buffer", ((f3) n0.c(f3.class)).Md(longExtra, al2VarJ3.getInteger(5))));
        mapK.putAll(mapJ);
        return mapK;
    }

    public final JSONObject b(yw4 yw4Var, int i16, String tabKey) throws JSONException {
        o.g(tabKey, "tabKey");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(tabKey, i16);
            StringBuilder sb6 = new StringBuilder();
            String str = yw4Var != null ? yw4Var.f415583o : null;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            sb6.append(str);
            sb6.append('-');
            String str3 = yw4Var != null ? yw4Var.f415584p : null;
            if (str3 == null) {
                str3 = "";
            }
            sb6.append(str3);
            sb6.append('-');
            String str4 = yw4Var != null ? yw4Var.f415585q : null;
            if (str4 == null) {
                str4 = "";
            }
            sb6.append(str4);
            sb6.append('-');
            String str5 = yw4Var != null ? yw4Var.f415579h : null;
            if (str5 != null) {
                str2 = str5;
            }
            sb6.append(str2);
            jSONObject.put("poi_info", sb6.toString());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
