package b03;

import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import oh5.f0;
import org.json.JSONException;
import s00.x0;
import wq4.jp1;
import wq4.m11;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ z f10576d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar) {
        super(4);
        this.f10576d = zVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) throws JSONException {
        jp1 liveInfo;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String str = (String) obj3;
        m11 resp = (m11) obj4;
        kotlin.jvm.internal.o.g(resp, "resp");
        HashMap map = new HashMap();
        z zVar = this.f10576d;
        if (iIntValue == 0 && iIntValue2 == 0) {
            FinderObject finderObject = (FinderObject) resp.getCustom(1);
            map.put("isLiving", Boolean.valueOf((finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null || liveInfo.getInteger(2) != 1) ? false : true));
            x0 x0Var = (x0) n0.c(x0.class);
            FinderObject finderObject2 = (FinderObject) resp.getCustom(1);
            map.put("isCharge", Boolean.valueOf(((v4) x0Var).ae(finderObject2 != null ? finderObject2.getLiveInfo() : null)));
            m2.j("LiteAppJsapiGetLiveInfo", "LiteAppJsapiGetLiveInfo return is living = " + map.get("isLiving") + ", isCharge = " + map.get("isCharge"), null);
            zVar.f134947f.c(map);
        } else {
            m2.e("LiteAppJsapiGetLiveInfo", "get last object failed, errType = " + iIntValue + ", errCode = " + iIntValue2 + ", errMsg = " + str, null);
            zVar.f134947f.a("request failed");
        }
        return f0.f319900a;
    }
}
