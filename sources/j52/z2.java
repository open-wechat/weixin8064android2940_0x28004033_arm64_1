package j52;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.widget.rt;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class z2 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s3 f277318a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.s f277319b;

    public z2(s3 s3Var, com.tencent.mm.plugin.lite.s sVar) {
        this.f277318a = s3Var;
        this.f277319b = sVar;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public boolean onDispatch(long j16, String str, Object obj, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "[live_record] actionName = " + str, null);
        try {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "[live_record] actionName = " + str + ", data = " + obj, null);
            s3 s3Var = this.f277318a;
            com.tencent.mm.plugin.lite.s sVar = this.f277319b;
            if (str == null || obj == null) {
                return false;
            }
            int iHashCode = str.hashCode();
            if (iHashCode != 127673242) {
                if (iHashCode != 1945792096) {
                    if (iHashCode == 2056802828 && str.equals("openLiveReplayPage")) {
                        if ((obj instanceof JSONObject ? (JSONObject) obj : null) == null) {
                            return false;
                        }
                        String strOptString = ((JSONObject) obj).optString("objectId");
                        long jP0 = x8.p0(strOptString == null ? "0" : strOptString, 0L);
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "[openLiveReplayPage] objectId:" + strOptString, null);
                        lf0.g gVar = new lf0.g();
                        gVar.r("statusChanged", true);
                        gVar.o("errCode", 0);
                        String string = gVar.toString();
                        kotlin.jvm.internal.o.f(string, "toString(...)");
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "[openLiveReplayPage] callback jsonStr:" + string + " callbackId:" + i16 + " instanceId:" + j16, null);
                        sVar.c(j16, i16, string);
                        Context context = (Context) sVar.f135538f.get();
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        s3.B3(s3Var, context, jP0);
                        return false;
                    }
                } else if (str.equals("openReplaySettingSheet")) {
                    if ((obj instanceof JSONObject ? (JSONObject) obj : null) == null) {
                        return false;
                    }
                    String strOptString2 = ((JSONObject) obj).optString("finderUserName");
                    String strOptString3 = ((JSONObject) obj).optString("liveId");
                    String strOptString4 = ((JSONObject) obj).optString("objectId");
                    long jP02 = x8.p0(strOptString3 == null ? "0" : strOptString3, 0L);
                    long jP03 = x8.p0(strOptString4 == null ? "0" : strOptString4, 0L);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "[openReplaySettingSheet] finderUserName:" + strOptString2 + " liveId:" + strOptString3 + " objectId:" + strOptString4, null);
                    Context context2 = (Context) sVar.f135538f.get();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    kotlin.jvm.internal.o.d(strOptString2);
                    kotlinx.coroutines.l.d(us4.m.b(s3Var.getActivity()), null, null, new d3(context2, jP02, s3Var, jP03, new x2(i16, j16, sVar), null), 3, null);
                    return false;
                }
            } else if (str.equals("openCancelReplayPage")) {
                if ((obj instanceof JSONObject ? (JSONObject) obj : null) == null) {
                    return false;
                }
                String strOptString5 = ((JSONObject) obj).optString("liveId");
                String strOptString6 = ((JSONObject) obj).optString("objectId");
                long jP04 = x8.p0(strOptString5 == null ? "0" : strOptString5, 0L);
                long jP05 = x8.p0(strOptString6 == null ? "0" : strOptString6, 0L);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "[openCancelReplayPage] objectId:" + strOptString6 + " liveId:" + strOptString5, null);
                Context context3 = (Context) sVar.f135538f.get();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                y2 y2Var = new y2(i16, j16, sVar);
                s3Var.getClass();
                s3Var.f277224m = new rt(context3, new v2(s3Var, context3, jP04, jP05, y2Var));
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "openCancelReplayPage", null);
                rt rtVar = s3Var.f277224m;
                if (rtVar == null) {
                    return false;
                }
                rtVar.u();
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "[live_record] invalid action", null);
            return false;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "[live_record] e = " + e16.getMessage(), null);
            return false;
        }
    }
}
