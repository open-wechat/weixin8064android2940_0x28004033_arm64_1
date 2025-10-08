package s3;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes11.dex */
public class d1 implements c0 {

    /* renamed from: a */
    public final Context f351560a;

    /* renamed from: b */
    public final Notification.Builder f351561b;

    /* renamed from: c */
    public final j0 f351562c;

    /* renamed from: d */
    public final Bundle f351563d;

    /* renamed from: e */
    public final int f351564e;

    public d1(j0 j0Var) {
        String str;
        Notification notification;
        ArrayList arrayList;
        int i16;
        ArrayList arrayList2;
        Bundle[] bundleArr;
        Notification notification2;
        String str2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        d1 d1Var = this;
        new ArrayList();
        d1Var.f351563d = new Bundle();
        d1Var.f351562c = j0Var;
        Context context = j0Var.f351591a;
        d1Var.f351560a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            d1Var.f351561b = z0.a(context, j0Var.f351614x);
        } else {
            d1Var.f351561b = new Notification.Builder(j0Var.f351591a);
        }
        Notification notification3 = j0Var.B;
        int i17 = 0;
        d1Var.f351561b.setWhen(notification3.when).setSmallIcon(notification3.icon, notification3.iconLevel).setContent(notification3.contentView).setTicker(notification3.tickerText, null).setVibrate(notification3.vibrate).setLights(notification3.ledARGB, notification3.ledOnMS, notification3.ledOffMS).setOngoing((notification3.flags & 2) != 0).setOnlyAlertOnce((notification3.flags & 8) != 0).setAutoCancel((notification3.flags & 16) != 0).setDefaults(notification3.defaults).setContentTitle(j0Var.f351595e).setContentText(j0Var.f351596f).setContentInfo(null).setContentIntent(j0Var.f351597g).setDeleteIntent(notification3.deleteIntent).setFullScreenIntent(j0Var.f351598h, (notification3.flags & 128) != 0).setNumber(0).setProgress(j0Var.f351604n, j0Var.f351605o, j0Var.f351606p);
        Notification.Builder builder = d1Var.f351561b;
        IconCompat iconCompat = j0Var.f351599i;
        x0.b(builder, iconCompat == null ? null : y3.e.f(iconCompat, context));
        s0.b(s0.d(s0.c(d1Var.f351561b, j0Var.f351603m), false), j0Var.f351600j);
        Iterator it = j0Var.f351592b.iterator();
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (!it.hasNext()) {
                break;
            }
            e0 e0Var = (e0) it.next();
            IconCompat iconCompatA = e0Var.a();
            Notification.Action.Builder builderA = x0.a(iconCompatA != null ? y3.e.f(iconCompatA, null) : null, e0Var.f351573i, e0Var.f351574j);
            t1[] t1VarArr = e0Var.f351567c;
            if (t1VarArr != null) {
                RemoteInput[] remoteInputArr = new RemoteInput[t1VarArr.length];
                for (int i18 = 0; i18 < t1VarArr.length; i18++) {
                    remoteInputArr[i18] = t1.a(t1VarArr[i18]);
                }
                for (RemoteInput remoteInput : remoteInputArr) {
                    v0.c(builderA, remoteInput);
                }
            }
            Bundle bundle = e0Var.f351565a;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            boolean z16 = e0Var.f351568d;
            bundle2.putBoolean("android.support.allowGeneratedReplies", z16);
            int i19 = Build.VERSION.SDK_INT;
            y0.a(builderA, z16);
            int i26 = e0Var.f351570f;
            bundle2.putInt("android.support.action.semanticAction", i26);
            if (i19 >= 28) {
                a1.b(builderA, i26);
            }
            if (i19 >= 29) {
                b1.c(builderA, e0Var.f351571g);
            }
            if (i19 >= 31) {
                c1.a(builderA, e0Var.f351575k);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", e0Var.f351569e);
            v0.b(builderA, bundle2);
            v0.a(d1Var.f351561b, v0.d(builderA));
        }
        Bundle bundle3 = j0Var.f351609s;
        if (bundle3 != null) {
            d1Var.f351563d.putAll(bundle3);
        }
        int i27 = Build.VERSION.SDK_INT;
        t0.a(d1Var.f351561b, j0Var.f351601k);
        v0.i(d1Var.f351561b, j0Var.f351607q);
        v0.g(d1Var.f351561b, null);
        v0.j(d1Var.f351561b, null);
        v0.h(d1Var.f351561b, false);
        d1Var.f351564e = 0;
        w0.b(d1Var.f351561b, j0Var.f351608r);
        w0.c(d1Var.f351561b, j0Var.f351610t);
        w0.f(d1Var.f351561b, 0);
        w0.d(d1Var.f351561b, null);
        w0.e(d1Var.f351561b, notification3.sound, notification3.audioAttributes);
        ArrayList arrayList5 = j0Var.f351593c;
        ArrayList arrayList6 = j0Var.D;
        if (i27 < 28) {
            if (arrayList5 == null) {
                arrayList4 = null;
            } else {
                arrayList4 = new ArrayList(arrayList5.size());
                Iterator it5 = arrayList5.iterator();
                while (it5.hasNext()) {
                    p1 p1Var = (p1) it5.next();
                    String str3 = p1Var.f351644c;
                    if (str3 == null) {
                        CharSequence charSequence = p1Var.f351642a;
                        str3 = charSequence != null ? "name:" + ((Object) charSequence) : "";
                    }
                    arrayList4.add(str3);
                }
            }
            if (arrayList4 != null) {
                if (arrayList6 != null) {
                    t0.d dVar = new t0.d(arrayList4.size() + arrayList6.size());
                    dVar.addAll(arrayList4);
                    dVar.addAll(arrayList6);
                    arrayList4 = new ArrayList(dVar);
                }
                arrayList6 = arrayList4;
            }
        }
        if (arrayList6 != null && !arrayList6.isEmpty()) {
            Iterator it6 = arrayList6.iterator();
            while (it6.hasNext()) {
                w0.a(d1Var.f351561b, (String) it6.next());
            }
        }
        ArrayList arrayList7 = j0Var.f351594d;
        if (arrayList7.size() > 0) {
            if (j0Var.f351609s == null) {
                j0Var.f351609s = new Bundle();
            }
            Bundle bundle4 = j0Var.f351609s.getBundle("android.car.EXTENSIONS");
            bundle4 = bundle4 == null ? new Bundle() : bundle4;
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            int i28 = 0;
            while (i28 < arrayList7.size()) {
                String string = Integer.toString(i28);
                e0 e0Var2 = (e0) arrayList7.get(i28);
                Object obj = e1.f351576a;
                Bundle bundle7 = new Bundle();
                IconCompat iconCompatA2 = e0Var2.a();
                bundle7.putInt("icon", iconCompatA2 != null ? iconCompatA2.f() : i17);
                bundle7.putCharSequence(FFmpegMetadataRetriever.METADATA_KEY_TITLE, e0Var2.f351573i);
                bundle7.putParcelable("actionIntent", e0Var2.f351574j);
                Bundle bundle8 = e0Var2.f351565a;
                Bundle bundle9 = bundle8 != null ? new Bundle(bundle8) : new Bundle();
                bundle9.putBoolean(str, e0Var2.f351568d);
                bundle7.putBundle("extras", bundle9);
                t1[] t1VarArr2 = e0Var2.f351567c;
                if (t1VarArr2 == null) {
                    arrayList2 = arrayList7;
                    notification2 = notification3;
                    arrayList3 = arrayList5;
                    str2 = str;
                    bundleArr = null;
                } else {
                    arrayList2 = arrayList7;
                    bundleArr = new Bundle[t1VarArr2.length];
                    notification2 = notification3;
                    str2 = str;
                    int i29 = 0;
                    while (i29 < t1VarArr2.length) {
                        t1 t1Var = t1VarArr2[i29];
                        t1[] t1VarArr3 = t1VarArr2;
                        Bundle bundle10 = new Bundle();
                        ArrayList arrayList8 = arrayList5;
                        bundle10.putString("resultKey", t1Var.f351654a);
                        bundle10.putCharSequence("label", t1Var.f351655b);
                        bundle10.putCharSequenceArray("choices", null);
                        bundle10.putBoolean("allowFreeFormInput", t1Var.f351656c);
                        bundle10.putBundle("extras", t1Var.f351657d);
                        Set set = t1Var.f351658e;
                        if (set != null && !set.isEmpty()) {
                            ArrayList<String> arrayList9 = new ArrayList<>(set.size());
                            Iterator it7 = set.iterator();
                            while (it7.hasNext()) {
                                arrayList9.add((String) it7.next());
                            }
                            bundle10.putStringArrayList("allowedDataTypes", arrayList9);
                        }
                        bundleArr[i29] = bundle10;
                        i29++;
                        t1VarArr2 = t1VarArr3;
                        arrayList5 = arrayList8;
                    }
                    arrayList3 = arrayList5;
                }
                bundle7.putParcelableArray("remoteInputs", bundleArr);
                bundle7.putBoolean("showsUserInterface", e0Var2.f351569e);
                bundle7.putInt("semanticAction", e0Var2.f351570f);
                bundle6.putBundle(string, bundle7);
                i28++;
                i17 = 0;
                arrayList7 = arrayList2;
                str = str2;
                notification3 = notification2;
                arrayList5 = arrayList3;
            }
            notification = notification3;
            arrayList = arrayList5;
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            if (j0Var.f351609s == null) {
                j0Var.f351609s = new Bundle();
            }
            j0Var.f351609s.putBundle("android.car.EXTENSIONS", bundle4);
            d1Var = this;
            d1Var.f351563d.putBundle("android.car.EXTENSIONS", bundle5);
        } else {
            notification = notification3;
            arrayList = arrayList5;
        }
        int i36 = Build.VERSION.SDK_INT;
        u0.a(d1Var.f351561b, j0Var.f351609s);
        y0.e(d1Var.f351561b, null);
        RemoteViews remoteViews = j0Var.f351611u;
        if (remoteViews != null) {
            y0.c(d1Var.f351561b, remoteViews);
        }
        RemoteViews remoteViews2 = j0Var.f351612v;
        if (remoteViews2 != null) {
            y0.b(d1Var.f351561b, remoteViews2);
        }
        RemoteViews remoteViews3 = j0Var.f351613w;
        if (remoteViews3 != null) {
            y0.d(d1Var.f351561b, remoteViews3);
        }
        if (i36 >= 26) {
            z0.b(d1Var.f351561b, 0);
            z0.e(d1Var.f351561b, null);
            z0.f(d1Var.f351561b, null);
            z0.g(d1Var.f351561b, j0Var.f351615y);
            z0.d(d1Var.f351561b, 0);
            if (!TextUtils.isEmpty(j0Var.f351614x)) {
                d1Var.f351561b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i36 >= 28) {
            Iterator it8 = arrayList.iterator();
            while (it8.hasNext()) {
                p1 p1Var2 = (p1) it8.next();
                Notification.Builder builder2 = d1Var.f351561b;
                p1Var2.getClass();
                a1.a(builder2, n1.b(p1Var2));
            }
        }
        int i37 = Build.VERSION.SDK_INT;
        if (i37 >= 29) {
            b1.a(d1Var.f351561b, j0Var.A);
            b1.b(d1Var.f351561b, null);
        }
        if (i37 >= 31 && (i16 = j0Var.f351616z) != 0) {
            c1.b(d1Var.f351561b, i16);
        }
        if (j0Var.C) {
            d1Var.f351562c.getClass();
            d1Var.f351564e = 1;
            d1Var.f351561b.setVibrate(null);
            d1Var.f351561b.setSound(null);
            Notification notification4 = notification;
            int i38 = notification4.defaults & (-2) & (-3);
            notification4.defaults = i38;
            d1Var.f351561b.setDefaults(i38);
            if (i37 >= 26) {
                d1Var.f351562c.getClass();
                if (TextUtils.isEmpty(null)) {
                    v0.g(d1Var.f351561b, "silent");
                }
                z0.d(d1Var.f351561b, 1);
            }
        }
    }
}
