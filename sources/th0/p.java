package th0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xeffect.IWeJsonMessageCallback;
import com.tencent.trtc.TRTCCloud;
import di5.s;
import gl.d4;
import java.util.Iterator;
import wm4.j0;
import wm4.l0;
import wm4.p0;

/* loaded from: classes3.dex */
public final class p implements IWeJsonMessageCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f364400a;

    public p(q qVar) {
        this.f364400a = qVar;
    }

    @Override // com.tencent.mm.xeffect.IWeJsonMessageCallback
    public int a(int i16, String message, qa5.g type) {
        Object next;
        boolean zBooleanValue;
        Object next2;
        float fDoubleValue;
        float fDoubleValue2;
        float fDoubleValue3;
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(type, "type");
        m2.j("MicroMsg.LiveCoreAnchor", "weVisionJsonCallback-cb type=" + type + " sourceId=" + i16 + " message=" + message, null);
        if (type != qa5.g.JSON_LUA_GENERIC) {
            return 0;
        }
        q qVar = this.f364400a;
        Iterator it = ((j0) qVar.K1).f393798e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Number) ((oh5.o) next).f319915d).longValue() == ((long) i16)) {
                break;
            }
        }
        if (!(next != null)) {
            if (!((l0) qVar.L1).d(i16)) {
                return 0;
            }
            try {
                long jOptLong = new lf0.g(message).optLong(d4.COL_ID);
                if (jOptLong <= 0) {
                    return 0;
                }
                qVar.f221499r.t(new o(qVar, i16, jOptLong));
                return 0;
            } catch (Exception e16) {
                m2.e("MicroMsg.LiveCoreAnchor", e16.toString(), null);
                return 0;
            }
        }
        try {
            lf0.g gVar = new lf0.g(message);
            lf0.e jSONArray = gVar.getJSONArray("actived");
            if (jSONArray.length() > 0) {
                Object obj = jSONArray.get(0);
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
                zBooleanValue = ((Boolean) obj).booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (!zBooleanValue) {
                return 0;
            }
            p0 p0Var = qVar.K1;
            int iOptInt = gVar.optInt(d4.COL_ID);
            Iterator it5 = ((j0) p0Var).f393798e.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it5.next();
                if (((Number) ((oh5.o) next2).f319915d).longValue() == ((long) iOptInt)) {
                    break;
                }
            }
            oh5.o oVar = (oh5.o) next2;
            String strValueOf = String.valueOf(oVar != null ? ((Number) oVar.f319916e).intValue() : 0);
            lf0.e jSONArray2 = gVar.getJSONArray("transX");
            float fDoubleValue4 = 0.0f;
            if (jSONArray2.length() > 0) {
                Object obj2 = jSONArray2.get(0);
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Double");
                fDoubleValue = (float) ((Double) obj2).doubleValue();
            } else {
                fDoubleValue = 0.0f;
            }
            lf0.e jSONArray3 = gVar.getJSONArray("transY");
            if (jSONArray3.length() > 0) {
                Object obj3 = jSONArray3.get(0);
                kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.Double");
                fDoubleValue2 = (float) ((Double) obj3).doubleValue();
            } else {
                fDoubleValue2 = 0.0f;
            }
            lf0.e jSONArray4 = gVar.getJSONArray("rotation");
            if (jSONArray4.length() > 0) {
                Object obj4 = jSONArray4.get(0);
                kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.Double");
                fDoubleValue3 = (float) ((Double) obj4).doubleValue();
            } else {
                fDoubleValue3 = 0.0f;
            }
            lf0.e jSONArray5 = gVar.getJSONArray("scale");
            if (jSONArray5.length() > 0) {
                Object obj5 = jSONArray5.get(0);
                kotlin.jvm.internal.o.e(obj5, "null cannot be cast to non-null type kotlin.Double");
                fDoubleValue4 = (float) ((Double) obj5).doubleValue();
            }
            s sVar = qVar.N1;
            if (sVar == null) {
                return 0;
            }
            Object objV = sVar.v(strValueOf, Float.valueOf(fDoubleValue), Float.valueOf(fDoubleValue2), Float.valueOf(fDoubleValue3), Float.valueOf(fDoubleValue4));
            if (!((a) objV).f364363a) {
                objV = null;
            }
            a aVar = (a) objV;
            if (aVar == null) {
                return 0;
            }
            TRTCCloud tRTCCloudR = qVar.R();
            byte[] bytes = q.N0(qVar, aVar.f364364b, aVar.f364365c, aVar.f364366d, aVar.f364367e, aVar.f364368f, aVar.f364369g, aVar.f364370h, aVar.f364371i, aVar.f364372j, aVar.f364373k).getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            tRTCCloudR.sendSEIMsg(bytes, 1);
            return 0;
        } catch (Exception e17) {
            m2.e("MicroMsg.LiveCoreAnchor", e17.toString(), null);
            return 0;
        }
    }
}
