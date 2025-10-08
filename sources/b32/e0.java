package b32;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import y42.p2;
import y42.t2;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f11546d = new e0();

    public e0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String necessary_params;
        JSONObject jSONObject;
        boolean z16;
        FinderJumpInfo it = (FinderJumpInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        t2 t2Var = t2.f429717a;
        NativeInfo native_info = it.getNative_info();
        if (native_info == null || (necessary_params = native_info.getNecessary_params()) == null) {
            necessary_params = "";
        }
        try {
            jSONObject = new JSONObject(necessary_params);
        } catch (JSONException e16) {
            m2.e("Finder.JumperUtils", e16.getMessage(), null);
            jSONObject = null;
        }
        if (jSONObject != null) {
            try {
                z16 = true;
                if (!jSONObject.has("topic_id")) {
                    z16 = false;
                }
            } catch (Exception e17) {
                m2.m("safeGetString", "", e17);
            }
            String string = z16 ? jSONObject.getString("topic_id") : null;
            long jY = string != null ? ah0.v.Y(string) : 0L;
            if (jY != 0) {
                kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c), null, null, new p2(jY, null), 3, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
