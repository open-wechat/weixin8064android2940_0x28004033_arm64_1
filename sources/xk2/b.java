package xk2;

import ah0.v;
import android.app.Activity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.u7;
import wk5.i0;
import yc2.h0;

/* loaded from: classes3.dex */
public final class b extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f424407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f424408e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f424409f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f424410g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(r3 r3Var, e eVar, long j16, String str) {
        super(1);
        this.f424407d = r3Var;
        this.f424408e = eVar;
        this.f424409f = j16;
        this.f424410g = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String string;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f424407d.dismiss();
        boolean z16 = fVar != null && fVar.f66520a == 0;
        f0 f0Var = f0.f319900a;
        String wording = this.f424410g;
        long j16 = this.f424409f;
        e eVar = this.f424408e;
        if (z16) {
            if (fVar != null && fVar.f66521b == 0) {
                j jVar = eVar.f424424e;
                if (jVar == null) {
                    return null;
                }
                o.g(wording, "wording");
                v.V(new i(jVar, j16, wording));
                return f0Var;
            }
        }
        Activity activity = eVar.f424420a;
        String str = fVar != null ? fVar.f66522c : null;
        if (str == null || str.length() == 0) {
            boolean z17 = fVar != null && fVar.f66521b == -200167;
            Activity activity2 = eVar.f424420a;
            if (z17) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "8");
                jSONObject.put("product", v.t(j16));
                jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_COMMENT, wording);
                h0 h0Var = (h0) n0.c(h0.class);
                String string2 = jSONObject.toString();
                o.f(string2, "toString(...)");
                h0Var.xd(i0.r(string2, ",", ";", false));
                string = activity2.getString(R.string.ee9);
                o.d(string);
            } else {
                string = activity2.getString(R.string.ee_);
                o.d(string);
            }
        } else {
            string = fVar != null ? fVar.f66522c : null;
            o.d(string);
        }
        u7.g(activity, string);
        return f0Var;
    }
}
