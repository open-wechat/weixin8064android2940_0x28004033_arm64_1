package com.tencent.mm.plugin.appbrand.screenshot;

import com.tencent.mm.plugin.appbrand.utils.j4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/screenshot/RecordScreenshotTakeReactor$ScreenshotMoveInfo;", "kotlin.jvm.PlatformType", "passedInfo", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<anonymous parameter 1>", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/appbrand/screenshot/RecordScreenshotTakeReactor$ScreenshotMoveInfo;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes7.dex */
final class m0<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f83393d = new m0();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws Exception {
        boolean z16;
        x1 x1VarM;
        RecordScreenshotTakeReactor$ScreenshotMoveInfo recordScreenshotTakeReactor$ScreenshotMoveInfo = (RecordScreenshotTakeReactor$ScreenshotMoveInfo) obj;
        if (recordScreenshotTakeReactor$ScreenshotMoveInfo == null) {
            m2.e("MicroMsg.AppBrand.RecordScreenshotTakeReactor#Main", "onScreenshotMove, passedInfo is null", null);
            return;
        }
        m2.j("MicroMsg.AppBrand.RecordScreenshotTakeReactor#Main", "onScreenshotMove, passedInfo: " + recordScreenshotTakeReactor$ScreenshotMoveInfo, null);
        String str = recordScreenshotTakeReactor$ScreenshotMoveInfo.f83370e;
        z7 z7VarA = z7.a(str);
        boolean z17 = false;
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        long j16 = (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199921e : 0L;
        String strQ = w6.q(str);
        if (strQ == null) {
            m2.e("MicroMsg.AppBrand.RecordScreenshotTakeReactor#Main", "onScreenshotMove, screenshotMd5 is null", null);
            return;
        }
        p pVar = q.f83405e;
        String oldScreenshotPath = recordScreenshotTakeReactor$ScreenshotMoveInfo.f83369d;
        kotlin.jvm.internal.o.g(oldScreenshotPath, "oldScreenshotPath");
        q qVarA = pVar.a();
        if (qVarA == null) {
            m2.e("MicroMsg.AppBrandScreenshotInfoStorage", "updateOnScreenshotMove, storage is null", null);
        } else {
            ht4.i0 db6 = qVarA.f83407d;
            kotlin.jvm.internal.o.g(db6, "db");
            long j17 = j16;
            j4 j4Var = new j4(db6, db6.b(Thread.currentThread().getId()), null);
            try {
                AppBrandScreenshotInfo appBrandScreenshotInfoX0 = qVarA.x0(oldScreenshotPath);
                if (appBrandScreenshotInfoX0 == null) {
                    m2.j("MicroMsg.AppBrandScreenshotInfoStorage", "updateOnScreenshotMove, query for " + oldScreenshotPath + " fail", null);
                    z16 = false;
                } else {
                    z16 = false;
                    if (qVarA.delete(appBrandScreenshotInfoX0, new String[0])) {
                        appBrandScreenshotInfoX0.field_screenshotPath = str;
                        appBrandScreenshotInfoX0.field_screenshotLastModified = j17;
                        appBrandScreenshotInfoX0.field_screenshotMd5 = strQ;
                        boolean zInsert = qVarA.insert(appBrandScreenshotInfoX0);
                        StringBuilder sb6 = new StringBuilder("updateOnScreenshotMove, insert for ");
                        sb6.append(str);
                        sb6.append(' ');
                        sb6.append(zInsert ? oa.b.SUCCESS : "fail");
                        m2.j("MicroMsg.AppBrandScreenshotInfoStorage", sb6.toString(), null);
                        z17 = zInsert;
                        bi5.a.a(j4Var, null);
                    } else {
                        m2.j("MicroMsg.AppBrandScreenshotInfoStorage", "updateOnScreenshotMove, delete for " + oldScreenshotPath + " fail", null);
                    }
                }
                z17 = z16;
                bi5.a.a(j4Var, null);
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    bi5.a.a(j4Var, th6);
                    throw th7;
                }
            }
        }
        if (z17) {
            return;
        }
        m2.e("MicroMsg.AppBrand.RecordScreenshotTakeReactor#Main", "onScreenshotMove, update passedInfo fail", null);
    }
}
