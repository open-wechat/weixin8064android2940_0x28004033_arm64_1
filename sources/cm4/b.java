package cm4;

import com.tencent.mm.plugin.wepkg.model.WepkgCrossProcessTask;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.plugin.wepkg.model.j0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static com.tencent.mm.plugin.wepkg.model.s f25310a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f25311b;

    public static String a() {
        WepkgVersion wepkgVersion;
        com.tencent.mm.plugin.wepkg.model.s sVar = f25310a;
        return (sVar == null || (wepkgVersion = sVar.f178246d) == null) ? "" : wepkgVersion.f178160f;
    }

    public static void b() {
        m2.j("MicroMsg.CommJsLoader", "load", null);
        String strC = c();
        a aVar = new a();
        m2.o("MicroMsg.Wepkg.WepkgProcessTaskPerformer", "getWepkgVersionRecordWithAbleAsync", new Object[0]);
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 3002;
        wepkgCrossProcessTask.f178128i.f178158d = strC;
        if (a3.q()) {
            wepkgCrossProcessTask.w();
        } else {
            wepkgCrossProcessTask.f178134r = new j0(aVar, wepkgCrossProcessTask);
            wepkgCrossProcessTask.d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String c() {
        /*
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r0 = com.tencent.mm.plugin.game.commlib.i.e()
            if (r0 == 0) goto Lf
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r0 = com.tencent.mm.plugin.game.commlib.i.f130976a
            vv2.v r0 = r0.CommJsLib
            if (r0 == 0) goto L12
            java.lang.String r0 = r0.f386828d
            goto L13
        Lf:
            com.tencent.mm.plugin.game.commlib.i.s()
        L12:
            r0 = 0
        L13:
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 != 0) goto L1a
            return r0
        L1a:
            java.lang.String r0 = "commlib"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cm4.b.c():java.lang.String");
    }
}
