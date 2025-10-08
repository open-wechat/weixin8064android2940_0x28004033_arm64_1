package d33;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import org.json.JSONObject;
import pp2.d6;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n f207795d = new n();

    public n() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject jsonObject = (JSONObject) obj;
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        String strOptString = jsonObject.optString("exportId");
        String strOptString2 = jsonObject.optString("nonceId");
        String strOptString3 = jsonObject.optString("objectId");
        bv4.m mVarC = n0.c(d6.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        kotlin.jvm.internal.o.d(strOptString);
        d6.lf((d6) mVarC, strOptString, strOptString2, 65, 1, 0, 16, null);
        m2.j("MBJsApiPreloadFinderVideo", "tryPreloadFinderVideo exportId=" + strOptString + " nonceId=" + strOptString2 + " objectId=" + strOptString3, null);
        return f0.f319900a;
    }
}
