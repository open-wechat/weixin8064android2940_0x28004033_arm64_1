package cm4;

import bv4.n0;
import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.wepkg.event.ForceUpdateNotify;
import com.tencent.mm.plugin.wepkg.model.WepkgCrossProcessTask;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.plugin.wepkg.model.o0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import i40.g0;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedList;
import kotlin.jvm.internal.h0;
import rd5.t0;
import wq4.g00;
import wq4.hw4;
import wq4.my6;
import wq4.ny6;
import wq4.qy6;

/* loaded from: classes6.dex */
public final class c0 implements com.tencent.mm.plugin.wepkg.utils.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f25313a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f25314b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f25315c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f25316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f25317e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WepkgVersion f25318f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f25319g;

    public c0(String str, String str2, kotlin.jvm.internal.c0 c0Var, j jVar, boolean z16, WepkgVersion wepkgVersion, long j16) {
        this.f25313a = str;
        this.f25314b = str2;
        this.f25315c = c0Var;
        this.f25316d = jVar;
        this.f25317e = z16;
        this.f25318f = wepkgVersion;
        this.f25319g = j16;
    }

    @Override // com.tencent.mm.plugin.wepkg.utils.i
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        ny6 ny6Var;
        ny6 ny6Var2;
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.WePkgUpdateManager", "gamelog.webpkg, fetchLastLitePkg ,checkwepkgversion cgi error errType = " + i16 + " errCode = " + i17 + " pkgId = " + this.f25313a + " appId = " + this.f25314b, null);
            Object obj = d0.f25322b;
            kotlin.jvm.internal.c0 c0Var = this.f25315c;
            j jVar = this.f25316d;
            synchronized (obj) {
                if (!c0Var.f292771d) {
                    c0Var.f292771d = true;
                    jVar.a("checkwepkgversion cgi error errType = " + i16 + " errCode = " + i17);
                }
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.CheckWepkgVersionResponse");
        g00 g00Var = (g00) fVar;
        LinkedList linkedList = g00Var.f399544d;
        if (linkedList == null || linkedList.isEmpty()) {
            m2.e("MicroMsg.WePkgUpdateManager", "gamelog.webpkg, fetchLastLitePkg ,checkwepkgversion cgi response.PkgList isNullOrEmpty() pkgId = " + this.f25313a + " appId = " + this.f25314b, null);
            Object obj2 = d0.f25322b;
            kotlin.jvm.internal.c0 c0Var2 = this.f25315c;
            j jVar2 = this.f25316d;
            synchronized (obj2) {
                if (!c0Var2.f292771d) {
                    c0Var2.f292771d = true;
                    jVar2.a("checkwepkgversion cgi response.PkgList isNullOrEmpty()");
                }
            }
            return;
        }
        LinkedList<hw4> PkgList = g00Var.f399544d;
        kotlin.jvm.internal.o.f(PkgList, "PkgList");
        String str2 = this.f25313a;
        boolean z16 = this.f25317e;
        WepkgVersion wepkgVersion = this.f25318f;
        String str3 = this.f25314b;
        long j16 = this.f25319g;
        kotlin.jvm.internal.c0 c0Var3 = this.f25315c;
        j jVar3 = this.f25316d;
        for (hw4 hw4Var : PkgList) {
            if (kotlin.jvm.internal.o.b(str2, hw4Var.f401108d)) {
                if (!z16 && wepkgVersion != null) {
                    qy6 qy6Var = hw4Var.f401109e;
                    if (kotlin.jvm.internal.o.b((qy6Var == null || (ny6Var2 = qy6Var.f408589e) == null) ? null : ny6Var2.f406134d, wepkgVersion.f178160f)) {
                        WxaLiteAppInfo wxaLiteAppInfoZb = ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Zb(str3);
                        if (wxaLiteAppInfoZb != null) {
                            d0.a(d0.f25321a, wepkgVersion, str3, wxaLiteAppInfoZb.patchId);
                            m2.j("MicroMsg.WePkgUpdateManager", "gamelog.webpkg, fetchLastLitePkg ,callBack.onSuccess()", null);
                            synchronized (d0.f25322b) {
                                if (!c0Var3.f292771d) {
                                    c0Var3.f292771d = true;
                                    jVar3.onSuccess(str3);
                                }
                            }
                            return;
                        }
                        d0.a(d0.f25321a, wepkgVersion, str3, null);
                        m2.e("MicroMsg.WePkgUpdateManager", "gamelog.webpkg, fetchLastLitePkg ,checkwepkgversion cgi response.PkgList isNullOrEmpty() pkgId = " + str2 + " appId = " + str3, null);
                        synchronized (d0.f25322b) {
                            if (!c0Var3.f292771d) {
                                c0Var3.f292771d = true;
                                jVar3.a("version is same dont have liteAppInfo appid =" + str3);
                            }
                        }
                        return;
                    }
                }
                my6 my6Var = hw4Var.f401111g;
                if (my6Var != null && my6Var.f405261d) {
                    com.tencent.mm.plugin.wepkg.model.i.c().e(hw4Var.f401108d, 2, 3);
                }
                qy6 qy6Var2 = hw4Var.f401109e;
                if ((qy6Var2 != null ? qy6Var2.f408589e : null) == null) {
                    m2.e("MicroMsg.WePkgUpdateManager", "gamelog.webpkg, fetchLastLitePkg ,checkwepkgversion cgi call back PkgConfig is null pkgId = " + str2 + " appId = " + str3, null);
                    synchronized (d0.f25322b) {
                        if (!c0Var3.f292771d) {
                            c0Var3.f292771d = true;
                            jVar3.a("checkwepkgversion cgi call back PkgConfig is null");
                        }
                    }
                    return;
                }
                String str4 = (qy6Var2 == null || (ny6Var = qy6Var2.f408589e) == null) ? null : ny6Var.f406134d;
                if (str4 == null || str4.length() == 0) {
                    o0.f(hw4Var.f401108d, null);
                    m2.e("MicroMsg.WePkgUpdateManager", "gamelog.webpkg, fetchLastLitePkg ,CurrentEnabledVersion is null ,disable Wepkg pkgId = " + str2 + " appId = " + str3, null);
                    synchronized (d0.f25322b) {
                        if (!c0Var3.f292771d) {
                            c0Var3.f292771d = true;
                            jVar3.a("checkwepkgversion CurrentEnabledVersion is null ,disable Wepkg");
                        }
                    }
                    return;
                }
                o0.i(str2, hw4Var.f401109e.f408589e.f406135e, r0.f406136f, r0.f406137g);
                WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
                wepkgCrossProcessTask.f178127h = 3009;
                wepkgCrossProcessTask.f178128i.f178158d = str2;
                if (a3.q()) {
                    wepkgCrossProcessTask.w();
                } else {
                    wepkgCrossProcessTask.e();
                }
                WepkgCrossProcessTask wepkgCrossProcessTask2 = new WepkgCrossProcessTask();
                wepkgCrossProcessTask2.f178127h = WearableStatusCodes.DUPLICATE_CAPABILITY;
                wepkgCrossProcessTask2.f178131o.f178147e = str2;
                if (a3.q()) {
                    wepkgCrossProcessTask2.w();
                } else {
                    wepkgCrossProcessTask2.e();
                }
                my6 my6Var2 = hw4Var.f401111g;
                if (my6Var2 != null && my6Var2.f405262e) {
                    ((HashSet) ForceUpdateNotify.f178112e).add(hw4Var.f401108d);
                    ForceUpdateNotify.a();
                }
                h0 h0Var = new h0();
                z zVar = new z(str2, h0Var, c0Var3, jVar3, str3);
                h0Var.f292782d = zVar;
                com.tencent.mm.plugin.wepkg.event.h.f178116a.add(new WeakReference(zVar));
                ((t0) t0.f344539d).k(new a0(h0Var, c0Var3, str2, str3, jVar3), j16 * 1000, "MicroMsg.WePkgUpdateManager");
                ((t0) t0.f344539d).g(new b0(hw4Var));
                return;
            }
        }
    }
}
