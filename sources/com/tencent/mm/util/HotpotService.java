package com.tencent.mm.util;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Parcel;
import v55.c0;
import v55.e0;

/* loaded from: classes11.dex */
public abstract class HotpotService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public static final HandlerThread[] f199320d = {null};

    /* renamed from: e, reason: collision with root package name */
    public static e0 f199321e;

    public HotpotService() {
        HandlerThread[] handlerThreadArr = f199320d;
        synchronized (handlerThreadArr) {
            if (handlerThreadArr[0] == null) {
                HandlerThread handlerThread = new HandlerThread("HPS_CheckExec");
                handlerThreadArr[0] = handlerThread;
                handlerThread.start();
                f199321e = new e0(handlerThreadArr[0].getLooper());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        r9.writeInt(r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0071, code lost:
    
        r9.writeParcelable(r20, 0);
        r13 = r3[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        r13.transact(1, r9, r10, 0);
        r0 = r10.readInt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        if (r0 != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0080, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HotpotService", "Request with op %s in %s execute successfully.", java.lang.Integer.valueOf(r19), r18.getName());
        r0 = (android.os.Bundle) r10.readParcelable(r17.getClassLoader());
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009f, code lost:
    
        r10.recycle();
        r9.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        r17.unbindService(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a9, code lost:
    
        if (r0 == 1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ab, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HotpotService", "Remote side of %s return unknown ret type.", r18.getName());
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ba, code lost:
    
        r10.recycle();
        r9.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c0, code lost:
    
        r17.unbindService(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c4, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.HotpotService", "Request with op %s in %s trigger exception on remote side.", java.lang.Integer.valueOf(r19), r18.getName());
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00df, code lost:
    
        throw ((v55.g0) r10.readSerializable());
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00eb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f4, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0111, code lost:
    
        monitor-enter(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0112, code lost:
    
        r3[0] = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x011f, code lost:
    
        throw new v55.f0(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x011a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0111 A[Catch: all -> 0x0120, TRY_LEAVE, TryCatch #0 {all -> 0x0120, blocks: (B:64:0x010b, B:66:0x0111, B:72:0x0119, B:73:0x011a, B:74:0x011f, B:67:0x0112, B:68:0x0114), top: B:89:0x010b, inners: #15 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.os.Bundle a(android.content.Context r17, java.lang.Class r18, int r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.util.HotpotService.a(android.content.Context, java.lang.Class, int, android.os.Bundle):android.os.Bundle");
    }

    public abstract void b(int i16, Bundle bundle, Bundle bundle2);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Parcel parcelObtain;
        f199321e.f378909a.removeMessages(1);
        intent.setExtrasClassLoader(getClassLoader());
        IBinder binder = intent.getExtras().getBinder("h0tpotSrv_bind_notifier");
        if (binder == null) {
            return null;
        }
        try {
            parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeStrongBinder(new c0(this));
                binder.transact(1, parcelObtain, null, 0);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            parcelObtain = null;
        }
        parcelObtain.recycle();
        f199321e.a();
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i16, int i17) {
        return super.onStartCommand(intent, i16, i17);
    }
}
