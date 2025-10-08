package com.tencent.mm.ui;

import android.app.Activity;
import android.os.Environment;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class o8 {

    /* renamed from: a */
    public boolean f196273a;

    public o8() {
        this.f196273a = com.tencent.mm.sdk.platformtools.a0.c() || Environment.getExternalStorageDirectory().getAbsolutePath().toLowerCase().contains("appclone");
    }

    public boolean a(Activity activity, int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.valueOf(iArr == null ? -1 : iArr.length);
            objArr[1] = Integer.valueOf(i16);
            objArr[2] = strArr;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            objArr[3] = new com.tencent.mm.sdk.platformtools.c4();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.LauncherUICheckPermissionHelper", "onRequestPermissionsResult, grantResults length is:%d requestCode:%d, permissions:%s, stack:%s", objArr);
            com.tencent.mm.sdk.platformtools.x3.i(new j8(this), 500L);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.LauncherUICheckPermissionHelper", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        int i17 = R.string.hhr;
        if (i16 != 32) {
            if (i16 != 33) {
                if (i16 != 64) {
                    if (i16 != 70) {
                        if (i16 != 96) {
                            if (i16 != 97) {
                                return false;
                            }
                        }
                    }
                }
            }
            if (i16 == 97) {
                i17 = R.string.hho;
            } else if (i16 == 70) {
                i17 = R.string.hhm;
            }
            if (iArr[0] != 0) {
                this.f196273a = false;
                tw4.e1.B(activity, activity.getString(i17), activity.getString(R.string.hht), activity.getString(R.string.g6z), activity.getString(R.string.aq7), false, new m8(this, i16, activity), new n8(this, i16));
            } else if (i16 == 33) {
                ql3.f.INSTANCE.idkeyStat(462L, 9L, 1L, true);
            } else if (i16 == 97) {
                ql3.f.INSTANCE.idkeyStat(462L, 10L, 1L, true);
            } else {
                ql3.f.INSTANCE.idkeyStat(462L, 11L, 1L, true);
            }
            return true;
        }
        int i18 = i16 == 96 ? R.string.hho : i16 == 64 ? R.string.hhm : R.string.hhr;
        if (iArr[0] != 0) {
            tw4.e1.B(activity, activity.getString(i18), activity.getString(R.string.hht), activity.getString(R.string.g6z), activity.getString(R.string.aq7), false, new k8(this, i16, activity), new l8(this, i16, activity));
        } else if (i16 == 32) {
            ql3.f.INSTANCE.idkeyStat(462L, 0L, 1L, true);
        } else if (i16 == 96) {
            ql3.f.INSTANCE.idkeyStat(462L, 1L, 1L, true);
            vn.w0.f384952b.a();
            vn.w0.f384953c.a();
            vn.w0.f384960j.a();
        } else {
            ql3.f.INSTANCE.idkeyStat(462L, 2L, 1L, true);
        }
        return true;
    }
}
