package bm;

import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.repairer.config.cara.RepairerConfigCaraEnable;
import com.tencent.mm.repairer.config.cara.RepairerConfigCaraForceOpen;
import com.tencent.mm.repairer.config.cara.RepairerConfigCaraLiveCellFakePrediction;
import com.tencent.mm.repairer.config.cara.RepairerConfigCaraLiveCellPredict;
import com.tencent.mm.repairer.config.cara.RepairerConfigCaraLiveCellShutdown;
import com.tencent.mm.repairer.config.cara.RepairerConfigCaraLiveReddotFakePrediction;
import com.tencent.mm.repairer.config.cara.RepairerConfigCaraLiveReddotPredict;
import com.tencent.mm.repairer.config.cara.RepairerConfigCaraLiveReddotShutdown;
import com.tencent.mm.repairer.config.cara.RepairerConfigCaraMode;
import com.tencent.mm.repairer.config.cara.RepairerConfigCaraPrintReport;
import com.tencent.mm.repairer.config.cara.RepairerConfigCaraPrintSQL;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.q7;
import com.tencent.wechat.aff.cara.CaraNativeAppBase;
import java.util.Optional;

/* loaded from: classes10.dex */
public class a implements CaraNativeAppBase {
    @Override // com.tencent.wechat.aff.cara.CaraNativeAppBase
    public String documentUser() {
        return q7.b("PublicResource") + "/cara";
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeAppBase
    public String exptValue(String str) {
        return qy1.d.g().j(str, "", false, true);
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeAppBase
    public boolean isDebugging() {
        String str = z.f182616a;
        return false;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeAppBase
    public boolean isForeground() {
        return AppUIForegroundOwner.INSTANCE.isForeground();
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeAppBase
    public Optional kitchenBoolValue(String str) {
        if (str.equals("KIT_CARA_ENABLE")) {
            return Optional.of(Boolean.valueOf(qy1.d.g().c(new RepairerConfigCaraEnable()) == 1));
        }
        if (str.equals("KIT_CARA_MADE_IN_HEAVEN")) {
            return Optional.of(Boolean.valueOf(qy1.d.g().c(new RepairerConfigCaraMode()) == 1));
        }
        if (str.equals("KIT_CARA_HEAVENS_DOOR")) {
            return Optional.of(Boolean.valueOf(qy1.d.g().c(new RepairerConfigCaraForceOpen()) == 1));
        }
        if (str.equals("KIT_CARA_SHOW_ME_THE_SQL")) {
            return Optional.of(Boolean.valueOf(qy1.d.g().c(new RepairerConfigCaraPrintSQL()) == 1));
        }
        if (str.equals("KIT_CARA_SHOW_ME_THE_REPORT")) {
            return Optional.of(Boolean.valueOf(qy1.d.g().c(new RepairerConfigCaraPrintReport()) == 1));
        }
        if (str.equals("KIT_CARA_PROPHET_SHUTDOWN_LIVE_REDDOT")) {
            return Optional.of(Boolean.valueOf(qy1.d.g().c(new RepairerConfigCaraLiveReddotShutdown()) == 1));
        }
        if (str.equals("KIT_CARA_PROPHET_LIVE_REDDOT_REPLACE_KARA")) {
            return Optional.of(Boolean.valueOf(qy1.d.g().c(new RepairerConfigCaraLiveReddotPredict()) == 1));
        }
        if (str.equals("KIT_CARA_PROPHET_SHUTDOWN_LIVE_CELL")) {
            return Optional.of(Boolean.valueOf(qy1.d.g().c(new RepairerConfigCaraLiveCellShutdown()) == 1));
        }
        if (str.equals("KIT_CARA_PROPHET_LIVE_CELL_REPLACE_KARA")) {
            return Optional.of(Boolean.valueOf(qy1.d.g().c(new RepairerConfigCaraLiveCellPredict()) == 1));
        }
        return Optional.of(Boolean.FALSE);
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeAppBase
    public Optional kitchenFloatValue(String str) {
        return Optional.of(Float.valueOf(str));
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeAppBase
    public Optional kitchenIntValue(String str) {
        return str.equals("KIT_CARA_PROPHET_FAKE_PREDICTION_LIVE_REDDOT") ? Optional.of(Integer.valueOf(qy1.d.g().c(new RepairerConfigCaraLiveReddotFakePrediction()))) : str.equals("KIT_CARA_PROPHET_FAKE_PREDICTION_LIVE_CELL") ? Optional.of(Integer.valueOf(qy1.d.g().c(new RepairerConfigCaraLiveCellFakePrediction()))) : Optional.of(0);
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeAppBase
    public Optional kitchenStringValue(String str) {
        return Optional.of(String.valueOf(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    @Override // com.tencent.wechat.aff.cara.CaraNativeAppBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Optional packageServerData(int r15) throws java.lang.Throwable {
        /*
            r14 = this;
            java.lang.Class<rw.r> r0 = rw.r.class
            bv4.m r0 = bv4.n0.c(r0)
            rw.r r0 = (rw.r) r0
            qw.a r0 = (qw.a) r0
            r0.getClass()
            com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p r0 = com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.c()
            r0.getClass()
            com.tencent.mm.pluginsdk.res.downloader.model.l0 r0 = com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a
            r1 = 70
            java.lang.String r2 = com.tencent.mm.pluginsdk.res.downloader.checkresupdate.c0.c(r1, r15)
            com.tencent.mm.pluginsdk.res.downloader.model.n0 r0 = r0.e(r2)
            java.lang.String r2 = "MicroMsg.ResDownloader.CheckResUpdateHelper"
            r3 = 0
            if (r0 != 0) goto L38
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            java.lang.Object[] r15 = new java.lang.Object[]{r0, r15}
            java.lang.String r0 = "getOriginalFilePath, %d.%d, get null info, return"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r15)
            goto Lde
        L38:
            java.lang.String r4 = r0.field_filePath
            com.tencent.mm.vfs.z7 r5 = com.tencent.mm.vfs.z7.a(r4)
            r6 = 0
            java.lang.String r7 = r5.f199965f
            if (r7 == 0) goto L5c
            java.lang.String r11 = com.tencent.mm.vfs.e8.k(r7, r6, r6)
            boolean r7 = r7.equals(r11)
            if (r7 != 0) goto L5c
            com.tencent.mm.vfs.z7 r7 = new com.tencent.mm.vfs.z7
            java.lang.String r9 = r5.f199963d
            java.lang.String r10 = r5.f199964e
            java.lang.String r12 = r5.f199966g
            java.lang.String r13 = r5.f199967h
            r8 = r7
            r8.<init>(r9, r10, r11, r12, r13)
            r5 = r7
        L5c:
            com.tencent.mm.vfs.b3 r7 = com.tencent.mm.vfs.a3.f199467a
            com.tencent.mm.vfs.z2 r5 = r7.o(r5, r3)
            boolean r7 = r5.a()
            if (r7 != 0) goto L69
            goto L71
        L69:
            com.tencent.mm.vfs.q2 r6 = r5.f199952a
            java.lang.String r5 = r5.f199953b
            boolean r6 = r6.B(r5)
        L71:
            if (r6 != 0) goto L7d
            java.lang.String r15 = "file %s not exists"
            java.lang.Object[] r0 = new java.lang.Object[]{r4}
            com.tencent.mm.sdk.platformtools.m2.e(r2, r15, r0)
            goto Lde
        L7d:
            java.lang.String r5 = r0.field_md5
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r5 != 0) goto Lcd
            java.lang.String r5 = com.tencent.mm.vfs.w6.q(r4)
            if (r5 != 0) goto L8d
            java.lang.String r5 = ""
        L8d:
            java.lang.String r6 = r0.field_md5
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto Lcd
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            java.lang.Object[] r15 = new java.lang.Object[]{r1, r15, r4}
            java.lang.String r1 = "getOriginalFilePath, %d.%d, file valid, ret = %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r15)
            byte[] r15 = up4.a.g(r4)
            boolean r1 = r0.field_fileEncrypt
            if (r1 == 0) goto Lde
            boolean r1 = r0.field_fileCompress
            if (r1 == 0) goto Lde
            java.lang.String r0 = r0.field_encryptKey
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto Lc2
            byte[] r0 = r0.getBytes()
            byte[] r15 = com.tencent.mm.protocal.MMProtocalJni.aesDecrypt(r15, r0)
        Lc2:
            byte[] r3 = rj.y.c(r15)     // Catch: java.lang.Exception -> Lc7
            goto Lde
        Lc7:
            java.lang.String r15 = "file decompress error"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r15, r3)
            goto Lde
        Lcd:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            java.lang.Object[] r15 = new java.lang.Object[]{r0, r15}
            java.lang.String r0 = "getOriginalFilePath, %d.%d, file invalid, return null "
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r15)
        Lde:
            if (r3 == 0) goto Le5
            java.util.Optional r15 = java.util.Optional.of(r3)
            return r15
        Le5:
            java.util.Optional r15 = java.util.Optional.empty()
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: bm.a.packageServerData(int):java.util.Optional");
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeAppBase
    public void reportKV(int i16, String str) {
        g0.INSTANCE.kvStat(i16, str);
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeAppBase
    public double serverNow() {
        return System.currentTimeMillis() / 1000.0d;
    }
}
