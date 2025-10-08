package fp2;

import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import java.util.LinkedList;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vl2;

/* loaded from: classes.dex */
public final class e extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f232589d;

    /* renamed from: e */
    public final /* synthetic */ f0 f232590e;

    /* renamed from: f */
    public final /* synthetic */ int f232591f;

    /* renamed from: g */
    public final /* synthetic */ h0 f232592g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(LinkedList linkedList, f0 f0Var, int i16, h0 h0Var) {
        super(1);
        this.f232589d = linkedList;
        this.f232590e = f0Var;
        this.f232591f = i16;
        this.f232592g = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject searchObj = (JSONObject) obj;
        o.g(searchObj, "searchObj");
        String string = null;
        try {
        } catch (Exception e16) {
            m2.m("safeGetString", "", e16);
        }
        String string2 = searchObj.has("hotword_text") ? searchObj.getString("hotword_text") : null;
        try {
        } catch (Exception e17) {
            m2.m("safeGetString", "", e17);
        }
        String string3 = searchObj.has("link") ? searchObj.getString("link") : null;
        try {
        } catch (Exception e18) {
            m2.m("safeGetString", "", e18);
        }
        String string4 = searchObj.has("appid") ? searchObj.getString("appid") : null;
        try {
        } catch (Exception e19) {
            m2.m("safeGetString", "", e19);
        }
        String string5 = searchObj.has("sessionBuffer") ? searchObj.getString("sessionBuffer") : null;
        try {
            if (searchObj.has("reasonWording")) {
                string = searchObj.getString("reasonWording");
            }
        } catch (Exception e26) {
            m2.m("safeGetString", "", e26);
        }
        try {
        } catch (Exception e27) {
            m2.m("safeGetInt", "", e27);
        }
        int i16 = searchObj.has("action_type") ? searchObj.getInt("action_type") : 0;
        vl2 vl2Var = new vl2();
        vl2Var.set(0, string2);
        vl2Var.set(1, Integer.valueOf(i16));
        vl2Var.set(2, string3);
        vl2Var.set(3, string4);
        if (string5 != null) {
            byte[] bytes = string5.getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
            vl2Var.set(4, new com.tencent.mm.protobuf.g(bytes, 0, bytes.length));
        }
        vl2Var.set(5, string);
        this.f232589d.add(vl2Var);
        f0 f0Var = this.f232590e;
        int i17 = f0Var.f292775d;
        if (i17 == this.f232591f) {
            this.f232592g.f292782d = vl2Var;
        }
        f0Var.f292775d = i17 + 1;
        return oh5.f0.f319900a;
    }
}
