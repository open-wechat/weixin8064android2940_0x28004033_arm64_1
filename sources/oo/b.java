package oo;

import com.motion.core.LivePhotoCore;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.repairer.config.chatting.RepairerConfigLiveDurationConfig;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import fs4.m;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import qy1.d;
import rd5.t0;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a */
    public static final b f321161a = new b();

    /* renamed from: b */
    public static final LivePhotoCore f321162b;

    /* renamed from: c */
    public static int f321163c;

    /* renamed from: d */
    public static String f321164d;

    /* renamed from: e */
    public static boolean f321165e;

    static {
        LivePhotoCore livePhotoCore = new LivePhotoCore();
        f321162b = livePhotoCore;
        f321164d = "";
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iInitCore = livePhotoCore.initCore(a3.f181960a);
        m2.j("MicroMsg.MMLivePhotoCore", "initCore >> init result: " + iInitCore, null);
        m mVar = m.f233264a;
        mVar.a(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, iInitCore, System.currentTimeMillis() - jCurrentTimeMillis, "");
        boolean z16 = true;
        boolean z17 = iInitCore == 0;
        f321165e = z17;
        if (!z17) {
            m2.e("MicroMsg.MMLivePhotoCore", "initCore init error", null);
            m.b(mVar, "can_use_livePhoto", -1, 0L, null, 12, null);
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        boolean zIsSupport = livePhotoCore.isSupport();
        m2.j("MicroMsg.MMLivePhotoCore", "initCore >> isSupport: " + zIsSupport, null);
        mVar.a("is_support", zIsSupport ? 0 : -1, System.currentTimeMillis() - jCurrentTimeMillis2, "");
        if (!zIsSupport) {
            m.b(mVar, "can_use_livePhoto", -1, 0L, null, 12, null);
            f321165e = false;
            return;
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        String coreMetaData = livePhotoCore.getCoreMetaData();
        m2.j("MicroMsg.MMLivePhotoCore", "initCore >> getCoreData: " + coreMetaData + " costTime: " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        try {
            JSONObject jSONObject = new JSONObject(coreMetaData);
            f321163c = jSONObject.optInt("coreVersion", 0);
            try {
                if (!jSONObject.has("sysVersion")) {
                    z16 = false;
                }
            } catch (Exception e16) {
                m2.m("safeGetString", "", e16);
            }
            String string = z16 ? jSONObject.getString("sysVersion") : null;
            if (string == null) {
                string = "";
            }
            f321164d = string;
            m2.j("MicroMsg.MMLivePhotoCore", "coreVersion: " + f321163c + " sysVersion: " + f321164d, null);
            String strOptString = jSONObject.optString("wechatKey", "");
            if (f321163c != 0 && strOptString.equals("303e1e50a7e5a84dc261223a0dd6a083")) {
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                o.d(coreMetaData);
                mVar.a("get_coreData", 0, jCurrentTimeMillis4, coreMetaData);
                ((t0) t0.f344539d).h(c.f321166d, "MMLivePhotoFileManager_clear");
                m.b(mVar, "can_use_livePhoto", 0, 0L, null, 12, null);
                return;
            }
            m2.e("MicroMsg.MMLivePhotoCore", "initCore >> core data is invalid", null);
            f321165e = false;
            long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis3;
            o.d(coreMetaData);
            mVar.a("get_coreData", -1, jCurrentTimeMillis5, coreMetaData);
            m.b(mVar, "can_use_livePhoto", -1, 0L, null, 12, null);
        } catch (JSONException unused) {
            f321165e = false;
            long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis3;
            o.d(coreMetaData);
            mVar.a("get_coreData", -2, jCurrentTimeMillis6, coreMetaData);
            m.b(mVar, "can_use_livePhoto", -1, 0L, null, 12, null);
            m2.e("MicroMsg.MMLivePhotoCore", "initCore >> parse core json error", null);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(8:(1:(1:76)(2:77|78))(22:79|(2:81|(1:83))|88|124|89|122|90|126|91|92|128|93|(1:95)(1:96)|97|98|120|99|(1:101)|102|(1:104)(1:105)|106|107)|120|99|(0)|102|(0)(0)|106|107)|122|90|126|91|92|128|93|(0)(0)|97|98) */
    /* JADX WARN: Can't wrap try/catch for region: R(11:65|67|(2:69|(1:71)(1:72))(0)|73|(11:(8:(1:(1:76)(2:77|78))(22:79|(2:81|(1:83))|88|124|89|122|90|126|91|92|128|93|(1:95)(1:96)|97|98|120|99|(1:101)|102|(1:104)(1:105)|106|107)|120|99|(0)|102|(0)(0)|106|107)|122|90|126|91|92|128|93|(0)(0)|97|98)|84|(2:86|87)|88|124|89|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0161, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0162, code lost:
    
        r15 = "MicroMsg.MMLivePhotoCore";
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0164, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0165, code lost:
    
        r15 = "MicroMsg.MMLivePhotoCore";
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0198, code lost:
    
        r15 = "MicroMsg.MMLivePhotoCore";
        r3 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x014f A[Catch: Exception -> 0x015f, TryCatch #0 {Exception -> 0x015f, blocks: (B:99:0x014a, B:101:0x014f, B:102:0x0154, B:106:0x015b), top: B:120:0x014a }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(vq.b r18, yo.t0 r19, kotlin.coroutines.Continuation r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oo.b.a(vq.b, yo.t0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:252:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x019a A[PHI: r22
  0x019a: PHI (r22v8 int) = (r22v2 int), (r22v9 int) binds: [B:261:0x0193, B:254:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0189 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final yo.u0 b(long r40, java.lang.String r42, java.lang.String r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oo.b.b(long, java.lang.String, java.lang.String):yo.u0");
    }

    public final long c() throws NumberFormatException {
        long j16;
        try {
            String strF = d.g().f(new RepairerConfigLiveDurationConfig());
            o.f(strF, "getExptString(...)");
            j16 = Long.parseLong(strF);
        } catch (NumberFormatException unused) {
        }
        if (j16 > 0) {
            return j16;
        }
        return 4000L;
    }
}
