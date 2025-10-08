package kg5;

import android.os.MessageQueue;

/* loaded from: classes11.dex */
public class a implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f289416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f289417e;

    public a(b bVar, boolean z16) {
        this.f289417e = bVar;
        this.f289416d = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    @Override // android.os.MessageQueue.IdleHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean queueIdle() {
        /*
            r10 = this;
            kg5.b r0 = r10.f289417e
            lg5.a r0 = r0.f289420b
            r0.getClass()
            android.content.Context r1 = rg5.b.a()
            java.lang.String r2 = "patch_server_config"
            r3 = 0
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)
            java.lang.String r2 = "fetch_patch_last_check"
            r4 = 0
            long r4 = r1.getLong(r2, r4)
            r6 = -1
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            java.lang.String r7 = "Tinker.ServerClient"
            if (r6 != 0) goto L2a
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r1 = "tinker sync is disabled, with never check flag!"
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.v(r7, r1, r0)
            goto L79
        L2a:
            long r8 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r4
            boolean r4 = r10.f289416d
            if (r4 != 0) goto L50
            boolean r4 = r0.f298088d
            if (r4 != 0) goto L50
            long r4 = r0.f298086b
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 < 0) goto L3e
            goto L50
        L3e:
            long r4 = r4 - r8
            r0 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 / r0
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "tinker sync should wait interval %ss"
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.v(r7, r1, r0)
            goto L79
        L50:
            android.content.SharedPreferences$Editor r1 = r1.edit()
            long r4 = java.lang.System.currentTimeMillis()
            android.content.SharedPreferences$Editor r1 = r1.putLong(r2, r4)
            r1.commit()
            mg5.b r1 = r0.f298085a
            ng5.a r0 = r0.f298087c
            r0.getClass()
            if (r1 == 0) goto L7a
            boolean r2 = r1.a()
            if (r2 != 0) goto L6f
            goto L79
        L6f:
            r1.c()
            og5.a r0 = r0.f311199a
            java.util.Map r0 = r0.f319485a
            r1.b(r0)
        L79:
            return r3
        L7a:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "callback can't be null"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kg5.a.queueIdle():boolean");
    }
}
