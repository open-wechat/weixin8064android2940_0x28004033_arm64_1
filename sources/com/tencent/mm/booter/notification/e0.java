package com.tencent.mm.booter.notification;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AutoNewMessageEvent;
import com.tencent.mm.network.u2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q1;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.s1;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s3.q0;
import s3.t1;

/* loaded from: classes9.dex */
public class e0 extends a {

    /* renamed from: a */
    public ql.z f60571a;

    /* renamed from: b */
    public Context f60572b;

    public e0() {
        Context context = a3.f181960a;
        this.f60572b = context;
        this.f60571a = new ql.z(context);
    }

    public static ArrayList d() {
        try {
            ArrayList arrayList = (ArrayList) pl.h.a(((r4) u2.j()).getString("com.tencent.preference.notification.key.unread.talker", ""));
            return arrayList == null ? new ArrayList() : arrayList;
        } catch (IOException e16) {
            m2.n("MicroMsg.Notification.AppMsg.Handle", e16, "", new Object[0]);
            return new ArrayList();
        } catch (ClassNotFoundException e17) {
            m2.n("MicroMsg.Notification.AppMsg.Handle", e17, "", new Object[0]);
            return new ArrayList();
        } catch (Exception e18) {
            m2.n("MicroMsg.Notification.AppMsg.Handle", e18, "Justin_Exception:%s", e18.getMessage());
            return new ArrayList();
        }
    }

    public static d0 e(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d0 d0Var = (d0) it.next();
                if (d0Var.f60569d.equals(str)) {
                    return d0Var;
                }
            }
        }
        return null;
    }

    public static boolean f(long j16) {
        if (j16 == 0) {
            return false;
        }
        String string = ((r4) u2.j()).getString("com.tencent.preference.notification.key.all.notified.msgid", "");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append("%");
        return string.contains(sb6.toString());
    }

    public static void h(int i16) {
        int iMax = Math.max(0, i16);
        r4 r4Var = (r4) u2.j();
        r4Var.getClass();
        r4Var.putInt("com.tencent.preference.notification.key.unread.msg", iMax).apply();
        m2.j("MicroMsg.Notification.AppMsg.Handle", "saveTotalUnreadMsg %d", Integer.valueOf(iMax));
    }

    public static void i(ArrayList arrayList) {
        int i16 = 0;
        if (arrayList == null) {
            r4 r4Var = (r4) u2.j();
            r4Var.getClass();
            r4Var.putString("com.tencent.preference.notification.key.unread.talker", "").apply();
        } else {
            try {
                ArrayList arrayList2 = new ArrayList(arrayList);
                r4 r4Var2 = (r4) u2.j();
                r4Var2.getClass();
                r4Var2.putString("com.tencent.preference.notification.key.unread.talker", pl.h.b(arrayList2)).apply();
            } catch (IOException e16) {
                m2.n("MicroMsg.Notification.AppMsg.Handle", e16, "", new Object[0]);
                r4 r4Var3 = (r4) u2.j();
                r4Var3.getClass();
                r4Var3.putString("com.tencent.preference.notification.key.unread.talker", "").apply();
            }
        }
        if (arrayList == null) {
            m2.j("MicroMsg.Notification.AppMsg.Handle", "print2log talkerList=null", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder(240);
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0 || i16 >= 10) {
                break;
            }
            d0 d0Var = (d0) arrayList.get(size);
            if (d0Var.f60570e > 0) {
                sb6.append(d0Var.f60569d);
                sb6.append('(');
                sb6.append(d0Var.f60570e);
                sb6.append("), ");
                i16++;
            }
        }
        m2.j("MicroMsg.Notification.AppMsg.Handle", "print2log, totalSize = %d, talkerList = %s", Integer.valueOf(arrayList.size()), sb6.toString());
    }

    @Override // com.tencent.mm.booter.notification.a
    public int a(NotificationItem notificationItem, ql.z zVar) {
        boolean z16;
        Notification notification;
        int i16;
        boolean z17;
        Context context = this.f60572b;
        q1 q1Var = (q1) s1.f182480a;
        q1Var.getClass();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            z16 = false;
        } else {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.processName.startsWith(context.getPackageName())) {
                    Field field = q1Var.f182439a;
                    if (field != null) {
                        try {
                            i16 = field.getInt(runningAppProcessInfo);
                            m2.j("MicroMsg.GreenManUtil", "isAppForeground processState %s", Integer.valueOf(i16));
                        } catch (Throwable th6) {
                            m2.n("MicroMsg.GreenManUtil", th6, "", new Object[0]);
                        }
                        if (i16 <= 2) {
                            z16 = true;
                            break;
                        }
                        z17 = false;
                        if (z17 && runningAppProcessInfo.importance == 100) {
                            z16 = true;
                            break;
                        }
                    } else {
                        z17 = true;
                        if (z17) {
                            continue;
                        }
                    }
                }
            }
            z16 = false;
        }
        if (z16) {
            m2.j("MicroMsg.Notification.AppMsg.Handle", "GreenManUtil.isAppVisibleForeground", null);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        } else if (notificationItem != null && (notification = notificationItem.f60553f) != null) {
            notification.priority = 1;
            if (!eo.h.c(26)) {
                Notification notification2 = notificationItem.f60553f;
                notification2.vibrate = new long[0];
                if (!zVar.f337914m && !zVar.f337913l) {
                    notification2.priority = 0;
                }
            }
        }
        return super.a(notificationItem, zVar);
    }

    public Notification b(Notification notification, int i16, int i17, PendingIntent pendingIntent, String str, String str2, String str3, Bitmap bitmap, int i18, String str4, PendingIntent pendingIntent2, int i19, String str5, PendingIntent pendingIntent3, String str6) throws Resources.NotFoundException {
        s3.j0 j0Var = new s3.j0(this.f60572b, po4.a.b());
        int i26 = i16 == -1 ? R.drawable.c7v : i16;
        Notification notification2 = j0Var.B;
        notification2.ledARGB = -16711936;
        notification2.ledOnMS = 300;
        notification2.ledOffMS = 1000;
        notification2.flags = (notification2.flags & (-2)) | 1;
        notification2.icon = i26;
        j0Var.m(str3);
        j0Var.f351597g = pendingIntent;
        if (str != null) {
            j0Var.g(str);
        }
        if (str2 != null) {
            j0Var.f(str2);
        }
        notification2.defaults = i17;
        if ((i17 & 4) != 0) {
            notification2.flags |= 1;
        }
        if (bitmap != null) {
            j0Var.j(bitmap);
        }
        if (notification != null) {
            Uri uri = notification.sound;
            if (uri != null) {
                j0Var.k(uri);
            }
            long[] jArr = notification.vibrate;
            if (jArr != null) {
                notification2.vibrate = jArr;
            }
        }
        int i27 = Build.VERSION.SDK_INT;
        if (str4 != null) {
            s3.d0 d0Var = new s3.d0(i18, str4, pendingIntent2);
            if (i27 >= 29) {
                d0Var.f351553d = false;
            }
            j0Var.b(d0Var.a());
        }
        if (str5 != null) {
            s3.d0 d0Var2 = new s3.d0(i19, str5, pendingIntent3);
            if (i27 >= 29) {
                d0Var2.f351553d = false;
            }
            j0Var.b(d0Var2.a());
        }
        j0Var.f351608r = "msg";
        AutoNewMessageEvent autoNewMessageEvent = new AutoNewMessageEvent();
        dl.i0 i0Var = autoNewMessageEvent.f51338g;
        i0Var.f213110a = str6;
        i0Var.f213111b = str;
        autoNewMessageEvent.e();
        q0 q0Var = i0Var.f213112c;
        if (q0Var != null) {
            Bundle bundle = new Bundle();
            s3.l0 l0Var = ((s3.m0) q0Var).f351634a;
            if (l0Var != null) {
                Bundle bundle2 = new Bundle();
                String[] strArr = l0Var.f351621a;
                int length = strArr.length;
                Parcelable[] parcelableArr = new Parcelable[length];
                for (int i28 = 0; i28 < length; i28++) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString(MimeTypes.BASE_TYPE_TEXT, strArr[i28]);
                    bundle3.putString("author", null);
                    parcelableArr[i28] = bundle3;
                }
                bundle2.putParcelableArray("messages", parcelableArr);
                t1 t1Var = l0Var.f351622b;
                if (t1Var != null) {
                    RemoteInput.Builder builderD = s3.k0.d(t1Var.f351654a);
                    s3.k0.l(builderD, t1Var.f351655b);
                    s3.k0.k(builderD, null);
                    s3.k0.j(builderD, t1Var.f351656c);
                    s3.k0.a(builderD, t1Var.f351657d);
                    bundle2.putParcelable("remote_input", s3.k0.c(s3.k0.b(builderD)));
                }
                bundle2.putParcelable("on_reply", l0Var.f351623c);
                bundle2.putParcelable("on_read", l0Var.f351624d);
                bundle2.putStringArray("participants", l0Var.f351625e);
                bundle2.putLong(AppMeasurement.Param.TIMESTAMP, l0Var.f351626f);
                bundle.putBundle("car_conversation", bundle2);
            }
            if (j0Var.f351609s == null) {
                j0Var.f351609s = new Bundle();
            }
            j0Var.f351609s.putBundle("android.car.EXTENSIONS", bundle);
        }
        j0Var.e(true);
        Notification notificationC = j0Var.c();
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                Field fieldB = e.b(Notification.class, "mAllowSystemGeneratedContextualActions");
                fieldB.setAccessible(true);
                fieldB.set(notificationC, Boolean.FALSE);
            } catch (Throwable th6) {
                m2.n("MicroMsg.Notification.AppMsg.Handle", th6, "[-] Failure.", new Object[0]);
            }
        }
        return notificationC;
    }

    public Notification c(Notification notification, int i16, int i17, PendingIntent pendingIntent, String str, String str2, String str3, Bitmap bitmap, String str4) {
        return b(notification, i16, i17, pendingIntent, str, str2, str3, bitmap, 0, null, null, 0, null, null, str4);
    }

    /* JADX WARN: Removed duplicated region for block: B:378:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0257 A[PHI: r8
  0x0257: PHI (r8v12 android.content.Context) = 
  (r8v0 android.content.Context)
  (r8v0 android.content.Context)
  (r8v0 android.content.Context)
  (r8v0 android.content.Context)
  (r8v0 android.content.Context)
  (r8v13 android.content.Context)
 binds: [B:442:0x017f, B:444:0x0185, B:446:0x018b, B:448:0x0195, B:451:0x01a5, B:705:0x0257] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:491:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0442 A[PHI: r3
  0x0442: PHI (r3v39 int) = (r3v13 int), (r3v14 int), (r3v13 int) binds: [B:554:0x03f2, B:558:0x0427, B:552:0x03ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:582:0x04d6 A[PHI: r22
  0x04d6: PHI (r22v3 java.lang.String) = (r22v2 java.lang.String), (r22v5 java.lang.String), (r22v5 java.lang.String) binds: [B:577:0x04ba, B:572:0x04a2, B:574:0x04a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:604:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(long r35, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.util.Map r41, wq4.b4 r42) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2024
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.booter.notification.e0.g(long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map, wq4.b4):void");
    }
}
