package com.tencent.mm.plugin.game.model.silent_download;

import bv4.n0;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import vt2.s1;

/* loaded from: classes9.dex */
public abstract class u {
    public static void a(String str, int i16, int i17) throws UnsupportedEncodingException {
        if (x8.K0(str)) {
            return;
        }
        FileDownloadTaskInfo fileDownloadTaskInfoA = k.a(str);
        if (fileDownloadTaskInfoA != null) {
            long j16 = fileDownloadTaskInfoA.f91600d;
            if (j16 > 0) {
                String str2 = fileDownloadTaskInfoA.f91601e;
                long j17 = fileDownloadTaskInfoA.f91607n;
                b(str, j16, str2, j17 == 0 ? 0 : (int) ((fileDownloadTaskInfoA.f91606m * 100) / j17), i16, i17, false, false, false, false, false, null);
                return;
            }
        }
        b(str, 0L, "", 0, i16, i17, false, false, false, false, false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8 A[LOOP:0: B:50:0x00d6->B:51:0x00d8, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(java.lang.String r15, long r16, java.lang.String r18, int r19, int r20, int r21, boolean r22, boolean r23, boolean r24, boolean r25, boolean r26, java.util.Map r27) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.model.silent_download.u.b(java.lang.String, long, java.lang.String, int, int, int, boolean, boolean, boolean, boolean, boolean, java.util.Map):void");
    }

    public static void c(String str, int i16, int i17) {
        if (x8.K0(str) || ((p1) ((s1) n0.c(s1.class))).Ca().x0(str) == null) {
            return;
        }
        a(str, i16, i17);
    }

    public static void d(String str) throws UnsupportedEncodingException {
        if (x8.K0(str)) {
            return;
        }
        FileDownloadTaskInfo fileDownloadTaskInfoA = k.a(str);
        n nVarX0 = ((p1) ((s1) n0.c(s1.class))).Ca().x0(str);
        if (fileDownloadTaskInfoA != null) {
            long j16 = fileDownloadTaskInfoA.f91600d;
            if (j16 > 0) {
                if (nVarX0 != null) {
                    String str2 = fileDownloadTaskInfoA.f91601e;
                    long j17 = fileDownloadTaskInfoA.f91607n;
                    b(str, j16, str2, j17 == 0 ? 0 : (int) ((fileDownloadTaskInfoA.f91606m * 100) / j17), 3, 0, nVarX0.field_noWifi, nVarX0.field_noSdcard, nVarX0.field_noEnoughSpace, nVarX0.field_lowBattery, nVarX0.field_continueDelay, null);
                    return;
                } else {
                    String str3 = fileDownloadTaskInfoA.f91601e;
                    long j18 = fileDownloadTaskInfoA.f91607n;
                    b(str, j16, str3, j18 == 0 ? 0 : (int) ((fileDownloadTaskInfoA.f91606m * 100) / j18), 3, 0, false, false, false, false, false, null);
                    return;
                }
            }
        }
        if (nVarX0 != null) {
            b(str, 0L, "", 0, 3, 0, nVarX0.field_noWifi, nVarX0.field_noSdcard, nVarX0.field_noEnoughSpace, nVarX0.field_lowBattery, nVarX0.field_continueDelay, null);
        } else {
            b(str, 0L, "", 0, 3, 0, false, false, false, false, false, null);
        }
    }
}
