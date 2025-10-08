package e91;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.g0;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.v;
import com.tencent.mm.plugin.appbrand.widget.recent.p1;
import com.tencent.mm.plugin.appbrand.widget.recent.q0;
import com.tencent.mm.sdk.platformtools.m2;
import h21.q3;
import java.util.List;
import kotlin.jvm.internal.m0;
import ph5.c0;
import wq4.kv3;

/* loaded from: classes8.dex */
public class h implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f219853a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f219854b;

    public h(d dVar, boolean z16) {
        this.f219854b = dVar;
        this.f219853a = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        boolean z16;
        d dVar = this.f219854b;
        if (1248 == ((kv3) dVar.f219835o.f66620a.f66594a).f403482e.f413872f) {
            String sourceAppId = (String) d.f219834z.remove(dVar.D());
            if (!TextUtils.isEmpty(sourceAppId)) {
                String strE = q3.e(sourceAppId);
                m2.j("MicroMsg.AppBrand.CgiLaunchWxaApp|func:1122", "onCgiBack cgiHash[%d] sessionId[%s], remove usage (%s, %s) for migrate", Integer.valueOf(dVar.hashCode()), dVar.f219836p, sourceAppId, strE);
                h9.Na().e1(strE, 0, 4);
                bv4.m mVarC = n0.c(v.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((v) mVarC).requireAccountInitialized();
                v vVar = v.f72176e;
                if (vVar != null) {
                    String targetAppId = dVar.D();
                    kotlin.jvm.internal.o.g(sourceAppId, "sourceAppId");
                    kotlin.jvm.internal.o.g(targetAppId, "targetAppId");
                    String strE2 = q3.e(sourceAppId);
                    String strE3 = q3.e(targetAppId);
                    m2.j("MicroMsg.AppBrandCollectionStorageExport[collection]", "replaceForMigrate, source(" + strE2 + ' ' + sourceAppId + ") -> target(" + strE3 + ' ' + targetAppId + ')', null);
                    if (!(strE2 == null || strE2.length() == 0)) {
                        if (!(strE3 == null || strE3.length() == 0)) {
                            p1 p1Var = q0.f86761a;
                            List listNg = vVar.Ng(p1Var.f86758b, p1Var.f86759c);
                            if (listNg != null) {
                                int i16 = -1;
                                int i17 = 0;
                                int i18 = -1;
                                for (Object obj2 : listNg) {
                                    int i19 = i17 + 1;
                                    if (i17 < 0) {
                                        c0.p();
                                        throw null;
                                    }
                                    LocalUsageInfo localUsageInfo = (LocalUsageInfo) obj2;
                                    boolean zB = kotlin.jvm.internal.o.b(strE2, localUsageInfo.f71954d);
                                    int i26 = localUsageInfo.f71956f;
                                    if (zB && g0.b(i26)) {
                                        i16 = i17;
                                    } else if (kotlin.jvm.internal.o.b(strE3, localUsageInfo.f71954d) && g0.b(i26)) {
                                        i18 = i17;
                                    }
                                    if (i16 >= 0 && i18 >= 0) {
                                        break;
                                    }
                                    i17 = i19;
                                }
                                int i27 = i16;
                                if (i27 >= 0) {
                                    if (i18 >= 0) {
                                        listNg.remove(i27);
                                        z16 = false;
                                    } else {
                                        m0.b(listNg).set(i27, new LocalUsageInfo(strE3, targetAppId, 0, 0, "", "", "", true, 0L, 0L));
                                        z16 = true;
                                    }
                                    vVar.da(listNg, null, z16);
                                }
                            }
                        }
                    }
                }
            }
        }
        h9.Na().e0(q3.e(dVar.D()), dVar.G(), dVar.H(), ((kv3) dVar.f219835o.f66620a.f66594a).f403482e.f413872f, 1, dVar.f219836p, this.f219853a);
        return null;
    }
}
