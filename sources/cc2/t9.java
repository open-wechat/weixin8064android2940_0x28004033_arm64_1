package cc2;

import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.zz1;
import y62.ta;

/* loaded from: classes.dex */
public final class t9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22664d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(p8 p8Var) {
        super(1);
        this.f22664d = p8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        List list = (List) obj;
        p8 p8Var = this.f22664d;
        p8Var.d(list);
        ta taVar = (ta) p8Var.e(ta.class);
        if (taVar != null) {
            taVar.T3(zz1.kActionType_ShareLive);
        }
        if (list != null) {
            JSONObject jSONObject = new JSONObject();
            Iterator it = list.iterator();
            String strSubstring = "";
            while (it.hasNext()) {
                strSubstring = strSubstring + ((String) it.next()) + ';';
            }
            if (wk5.i0.m(strSubstring, ";", false, 2, null)) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            }
            jSONObject.put("type", "1");
            jSONObject.put(gl.d4.COL_USERNAME, strSubstring);
            jSONObject.put("share_scene", String.valueOf(md2.k4.f304092a.d1()));
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.f434008m, jSONObject.toString(), null, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
