package qi4;

import ah0.v;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.websearch.d1;
import com.tencent.mm.plugin.webview.ui.tools.floatball.k;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import mh4.d2;
import mh4.l2;
import mh4.w0;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.mk5;
import wq4.r30;
import wq4.yf4;
import xb0.d4;
import yb0.k3;

/* loaded from: classes6.dex */
public final class g extends h93.h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // h93.h
    public void C3(View view, MultiTaskInfo info, yf4 animateData, Object obj) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObjectF;
        o.g(info, "info");
        o.g(animateData, "animateData");
        mk5 mk5Var = new mk5();
        try {
            mk5Var.parseFrom(info.field_data);
            d2 d2Var = new d2();
            d2Var.f305080f = mk5Var.getBoolean(2);
            d2Var.f305076b = mk5Var.getInteger(0);
            d2Var.f305077c = mk5Var.getInteger(1);
            d2Var.f305079e = l2.f(mk5Var.getInteger(0));
            d2Var.f305075a = a3.f181960a;
            d2Var.f305082h = true;
            d2Var.F = info;
            r30 r30Var = new r30();
            r30Var.set(0, animateData);
            d2Var.G = v.C(r30Var);
            String string = mk5Var.getString(4);
            if (string == null || (jSONObject = ii4.a.f(string)) == null) {
                jSONObject = new JSONObject();
            }
            String string2 = mk5Var.getString(5);
            if (string2 != null && (jSONObjectF = ii4.a.f(string2)) != null) {
                d2Var.f305091q = jSONObjectF.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                d2Var.f305084j = jSONObjectF.optBoolean("hideNavBar");
                boolean zOptBoolean = jSONObjectF.optBoolean("hideSearchBar");
                d2Var.f305083i = zOptBoolean;
                if (zOptBoolean) {
                    d2Var.f305087m = R.color.c;
                }
                jSONObject.put("hideNavBar", d2Var.f305084j);
                jSONObject.put("hideSearchInput", d2Var.f305083i);
            }
            d2Var.f305081g = zs4.b.e(jSONObject, f.f337473d);
            ((d1) ((w0) n0.c(w0.class))).Ba(d2Var);
            getActivity().overridePendingTransition(0, 0);
        } catch (Throwable unused) {
            m2.e("SearchMultiTaskRegisterUIC", "taskData parse failed", null);
        }
    }

    @Override // h93.h
    public void D3(MultiTaskInfo obj, int i16) {
        o.g(obj, "obj");
        k3 k3Var = (k3) n0.c(k3.class);
        String id6 = obj.field_id;
        ((d4) k3Var).getClass();
        k kVar = k.f174155a;
        o.g(id6, "id");
        kVar.c(id6);
    }

    @Override // h93.b
    public boolean F4(int i16) {
        return i16 == 30;
    }

    @Override // h93.b
    public h93.a K() {
        return h93.a.f260155e;
    }

    @Override // h93.b
    public boolean e6(MultiTaskInfo info, MultiTaskInfo multiTaskInfo) {
        o.g(info, "info");
        return true;
    }
}
