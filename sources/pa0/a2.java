package pa0;

import com.tencent.mm.vfs.w6;
import gf5.vz;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import vj.j8;
import vj.x7;

/* loaded from: classes9.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vz f325908d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(vz vzVar, Continuation continuation) {
        super(2, continuation);
        this.f325908d = vzVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f325908d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        int i16;
        boolean z16;
        int iO;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ta0.a0 a0Var = ta0.a0.f362758a;
        String filePath = this.f325908d.getFilePath();
        kotlin.jvm.internal.o.f(filePath, "getFilePath(...)");
        boolean zBooleanValue = false;
        String strI = w6.i(filePath, false);
        if (strI == null || wk5.n0.K(strI)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingLocalFileUtil", "checkIsMusic inputPath is null", null);
        } else {
            int iE = a0Var.e();
            if (iE == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingLocalFileUtil", "checkIsMusic close rec", null);
            } else {
                ((bl4.u) ((x7) bv4.n0.c(x7.class))).getClass();
                ((kc0.k) ((lc0.a0) bv4.n0.c(lc0.a0.class))).getClass();
                String strF = wm4.a3.f393682a.f("MODEL_TING_AUDIO_CLS");
                if (strF == null || !w6.k(strF)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingLocalFileUtil", "checkIsMusic modelPath " + strF + " not exist", null);
                    a0Var.b(0, null);
                    zBooleanValue = false;
                } else if (iE == 2 || (iO = ta0.a0.f362760c.o(a0Var.f(strI, strF), 0)) < 1) {
                    ta0.y yVar = new ta0.y(strI, strF);
                    int iN = a0Var.d().n("REC_LOCAL_FILE_CRASH_TIMES", 0);
                    if (iN > 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingLocalFileUtil", "canCallNow hasCrashFlag last time crashTimes=" + iN, null);
                        j16 = iN != 1 ? iN != 2 ? 604800000L : 86400000L : 10800000L;
                        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    } else {
                        j16 = 0;
                    }
                    long j17 = a0Var.d().getLong("KEY_REC_LOCAL_FILE_LAST_TIME", 0L);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jAbs = Math.abs(jCurrentTimeMillis - j17);
                    if (jAbs < j16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingLocalFileUtil", "canCallNow delta(" + jAbs + ") < interval(" + j16 + ')', null);
                        if (ta0.a0.f362762e) {
                            i16 = 1;
                        } else {
                            ((f2) ((j8) bv4.n0.c(j8.class))).fa("MusicRec", 7, null);
                            i16 = 1;
                            ta0.a0.f362762e = true;
                        }
                        z16 = false;
                    } else {
                        i16 = 1;
                        a0Var.d().y("KEY_REC_LOCAL_FILE_LAST_TIME", jCurrentTimeMillis);
                        z16 = true;
                    }
                    if (z16) {
                        a0Var.d().x("REC_LOCAL_FILE_CRASH_TIMES", iN + i16);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingLocalFileUtil", "safeCall set crash flag", null);
                        Boolean bool = (Boolean) yVar.invoke();
                        bool.booleanValue();
                        a0Var.d().x("REC_LOCAL_FILE_CRASH_TIMES", 0);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingLocalFileUtil", "safeCall reset crash flag", null);
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingLocalFileUtil", "checkIsMusic cache result " + iO, null);
                    a0Var.b(6, null);
                    if (iO == 1) {
                        zBooleanValue = true;
                    }
                }
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
