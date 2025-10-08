package com.google.firebase.messaging;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.iid.zzb;
import java.util.ArrayDeque;
import java.util.Queue;
import na.b;
import pa.a;
import sa.o;
import ua.d;

/* loaded from: classes11.dex */
public class FirebaseMessagingService extends zzb {

    /* renamed from: i, reason: collision with root package name */
    public static final Queue f26298i = new ArrayDeque(10);

    public static boolean h(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return "1".equals(bundle.getString("google.c.a.e"));
    }

    @Override // com.google.firebase.iid.zzb
    public final Intent b(Intent intent) {
        return (Intent) ((ArrayDeque) o.a().f354176d).poll();
    }

    @Override // com.google.firebase.iid.zzb
    public final boolean c(Intent intent) throws PendingIntent.CanceledException {
        if (!"com.google.firebase.messaging.NOTIFICATION_OPEN".equals(intent.getAction())) {
            return false;
        }
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("pending_intent");
        if (pendingIntent != null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException unused) {
            }
        }
        if (!h(intent.getExtras())) {
            return true;
        }
        if ("1".equals(intent.getStringExtra("google.c.a.tc"))) {
            a aVar = (a) b.a().get(a.class);
            Log.isLoggable("FirebaseMessaging", 3);
            if (aVar != null) {
                String stringExtra = intent.getStringExtra("google.c.a.c_id");
                pa.b bVar = (pa.b) aVar;
                bVar.setUserProperty(AppMeasurement.FCM_ORIGIN, AppMeasurement.UserProperty.FIREBASE_LAST_NOTIFICATION, stringExtra);
                Bundle bundle = new Bundle();
                bundle.putString(oa.b.SOURCE, "Firebase");
                bundle.putString(oa.b.MEDIUM, "notification");
                bundle.putString(oa.b.CAMPAIGN, stringExtra);
                bVar.logEvent(AppMeasurement.FCM_ORIGIN, "_cmp", bundle);
            }
        } else {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        d.a(this, "_no", intent);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04ab A[Catch: ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | LinkageError | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x050e, TryCatch #8 {ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | LinkageError | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x050e, blocks: (B:214:0x045d, B:216:0x046b, B:218:0x0471, B:221:0x047f, B:222:0x048e, B:224:0x049e, B:227:0x04ab, B:229:0x04b7), top: B:335:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04b7 A[Catch: ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | LinkageError | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x050e, TRY_LEAVE, TryCatch #8 {ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | LinkageError | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x050e, blocks: (B:214:0x045d, B:216:0x046b, B:218:0x0471, B:221:0x047f, B:222:0x048e, B:224:0x049e, B:227:0x04ab, B:229:0x04b7), top: B:335:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0267 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.firebase.iid.zzb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.content.Intent r22) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1698
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.FirebaseMessagingService.d(android.content.Intent):void");
    }

    public void e() {
    }

    public void f(RemoteMessage remoteMessage) {
    }

    public void g(String str, Exception exc) {
    }
}
