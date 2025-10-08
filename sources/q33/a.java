package q33;

import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import di5.q;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import l23.a0;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class a implements q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f332877d;

    public a(b bVar) {
        this.f332877d = bVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        pk0.a errCode = (pk0.a) obj;
        String errMsg = (String) obj2;
        HashMap map = (HashMap) obj3;
        o.g(errCode, "errCode");
        o.g(errMsg, "errMsg");
        pk0.a aVar = pk0.a.f327853d;
        b bVar = this.f332877d;
        if (errCode != aVar) {
            bVar.r().invoke(bVar.h(2, "offsetInfo is null"));
        } else if (map != null) {
            Object obj4 = map.get("offsetheight");
            Double d16 = obj4 instanceof Double ? (Double) obj4 : null;
            double dDoubleValue = d16 != null ? d16.doubleValue() : 0.0d;
            Object obj5 = map.get("offsettop");
            Double d17 = obj5 instanceof Double ? (Double) obj5 : null;
            double dDoubleValue2 = d17 != null ? d17.doubleValue() : 0.0d;
            m2.j("MBJsApiGetFrameSetOffsetInfo", "getFrameSetOffsetTop listViewHeight:" + dDoubleValue + ", offsetTop:" + dDoubleValue2, null);
            l lVarR = bVar.r();
            a0 a0VarK = bVar.k();
            a0VarK.put("offsetHeight", dDoubleValue);
            a0VarK.put("offsetTop", dDoubleValue2);
            lVarR.invoke(a0VarK);
        }
        return f0.f319900a;
    }
}
