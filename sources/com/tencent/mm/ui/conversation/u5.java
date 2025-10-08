package com.tencent.mm.ui.conversation;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class u5 implements pp4.b0 {

    /* renamed from: a */
    public final /* synthetic */ Activity f195235a;

    public u5(q5 q5Var, Activity activity) {
        this.f195235a = activity;
    }

    @Override // pp4.b0
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        HashMap map = pp4.u.f329728a;
        Activity activity = this.f195235a;
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MPermissionUtil", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MPermissionUtil", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
            if (i16 == 67 || i16 == 68) {
                if (iArr[0] != 0) {
                    tw4.e1.B(activity, activity.getString(R.string.hhm), activity.getString(R.string.hht), activity.getString(R.string.g6z), activity.getString(R.string.hh9), false, new pp4.h(activity), null);
                }
            } else if (i16 != 144) {
                if (i16 != 160) {
                    int i17 = R.string.hh8;
                    switch (i16) {
                        case 18:
                            if (iArr[0] != 0) {
                                if (!"android.permission.CAMERA".equals(strArr[0])) {
                                    i17 = R.string.hhn;
                                }
                                if (iArr[0] != 0) {
                                    tw4.e1.B(activity, activity.getString(i17), activity.getString(R.string.hht), activity.getString(R.string.g6z), activity.getString(R.string.hh9), false, new pp4.r(activity), new pp4.s());
                                    break;
                                }
                            }
                            break;
                        case 19:
                        case 21:
                        case 22:
                            if (iArr[0] != 0) {
                                if (!"android.permission.CAMERA".equals(strArr[0])) {
                                    i17 = R.string.hhn;
                                }
                                if (iArr[0] != 0) {
                                    tw4.e1.B(activity, activity.getString(i17), activity.getString(R.string.hht), activity.getString(R.string.g6z), activity.getString(R.string.hh9), false, new pp4.t(activity), new pp4.e());
                                    break;
                                }
                            }
                            break;
                        case 20:
                            if (iArr[0] != 0) {
                                tw4.e1.B(activity, activity.getString(R.string.hh8), activity.getString(R.string.hht), activity.getString(R.string.g6z), activity.getString(R.string.hh9), false, new pp4.f(activity), null);
                                break;
                            }
                            break;
                        default:
                            switch (i16) {
                                case 80:
                                    if (iArr[0] != 0) {
                                        tw4.e1.B(activity, activity.getString(R.string.hhn), "", activity.getString(R.string.g6z), activity.getString(R.string.hh9), false, new pp4.p(activity), new pp4.q());
                                        break;
                                    }
                                    break;
                                case 81:
                                    if (iArr[0] != 0) {
                                        tw4.e1.B(activity, activity.getString(R.string.hhn), activity.getString(R.string.hht), activity.getString(R.string.g6z), activity.getString(R.string.hh9), false, new pp4.i(activity), null);
                                        break;
                                    }
                                    break;
                                case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                                case 83:
                                    if (iArr[0] != 0) {
                                        tw4.e1.B(activity, activity.getString(R.string.hhn), activity.getString(R.string.hht), activity.getString(R.string.g6z), activity.getString(R.string.hh9), false, new pp4.j(activity), null);
                                        break;
                                    }
                                    break;
                            }
                    }
                } else if (iArr[0] != 0) {
                    tw4.e1.B(activity, activity.getString(R.string.mv1), activity.getString(R.string.hht), activity.getString(R.string.g6z), activity.getString(R.string.hh9), false, new pp4.k(activity), null);
                }
            } else if (iArr[0] != 0) {
                tw4.e1.B(activity, activity.getString(R.string.mv0), activity.getString(R.string.hht), activity.getString(R.string.g6z), activity.getString(R.string.hh9), false, new pp4.g(activity), null);
            }
        }
        pp4.b.a(activity);
    }
}
