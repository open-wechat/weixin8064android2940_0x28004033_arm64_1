package nq3;

import android.content.Context;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class i implements b {

    /* renamed from: b, reason: collision with root package name */
    public static final i f313342b = new i();

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f313343a;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public i() {
        /*
            r9 = this;
            r9.<init>()
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            vn.u r1 = vn.v1.f384933a
            java.lang.String r1 = "lm: getManufacturer is %s"
            java.lang.String r2 = "MicroMsg.SrvDeviceInfo"
            java.lang.String r3 = ".manufacturerName."
            java.lang.String r4 = "lm: getManufacturer CurrentLanguage is %s"
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L7c
            java.lang.String r7 = com.tencent.mm.sdk.platformtools.k2.f(r0)     // Catch: java.lang.Exception -> L7c
            r8 = 0
            r6[r8] = r7     // Catch: java.lang.Exception -> L7c
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r6)     // Catch: java.lang.Exception -> L7c
            vn.h1 r4 = vn.v1.f384939g     // Catch: java.lang.Exception -> L7c
            if (r4 == 0) goto L6e
            java.util.Map r6 = r4.f384829a     // Catch: java.lang.Exception -> L7c
            if (r6 == 0) goto L6e
            int r6 = r6.size()     // Catch: java.lang.Exception -> L7c
            if (r6 != 0) goto L2d
            goto L6e
        L2d:
            java.util.Map r5 = r4.f384829a     // Catch: java.lang.Exception -> L7c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7c
            r6.<init>(r3)     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.k2.f(r0)     // Catch: java.lang.Exception -> L7c
            r6.append(r0)     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> L7c
            java.lang.Object r0 = r5.get(r0)     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L7c
            java.lang.Object[] r3 = new java.lang.Object[]{r0}     // Catch: java.lang.Exception -> L7c
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)     // Catch: java.lang.Exception -> L7c
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r0)     // Catch: java.lang.Exception -> L7c
            if (r3 != 0) goto L53
            goto L7e
        L53:
            java.util.Map r0 = r4.f384829a     // Catch: java.lang.Exception -> L7c
            java.lang.String r3 = ".manufacturerName.en"
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L7c
            java.lang.Object[] r3 = new java.lang.Object[]{r0}     // Catch: java.lang.Exception -> L7c
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)     // Catch: java.lang.Exception -> L7c
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)     // Catch: java.lang.Exception -> L7c
            if (r1 != 0) goto L6b
            goto L7e
        L6b:
            java.lang.String r0 = android.os.Build.MANUFACTURER     // Catch: java.lang.Exception -> L7c
            goto L7e
        L6e:
            java.lang.String r0 = "lm: getManufacturer return is %s"
            java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L7c
            java.lang.String r3 = android.os.Build.MANUFACTURER     // Catch: java.lang.Exception -> L7c
            r1[r8] = r3     // Catch: java.lang.Exception -> L7c
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)     // Catch: java.lang.Exception -> L7c
            r0 = r3
            goto L7e
        L7c:
            java.lang.String r0 = android.os.Build.MANUFACTURER
        L7e:
            java.lang.String r1 = "getManufacturer(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r2 = "getDefault(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            java.lang.String r1 = "resolveManufacturer, manufacturer: "
            java.lang.String r1 = r1.concat(r0)
            r2 = 0
            java.lang.String r3 = "MicroMsg.ShortcutInstallAdapterV2"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            int r1 = r0.hashCode()
            switch(r1) {
                case -1206476313: goto Ld2;
                case -759499589: goto Lc5;
                case 3418016: goto Lb8;
                case 3620012: goto Lab;
                default: goto Laa;
            }
        Laa:
            goto Lde
        Lab:
            java.lang.String r1 = "vivo"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lb5
            goto Lde
        Lb5:
            nq3.k r0 = nq3.k.f313345a
            goto Le0
        Lb8:
            java.lang.String r1 = "oppo"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lc2
            goto Lde
        Lc2:
            nq3.h r0 = nq3.h.f313341a
            goto Le0
        Lc5:
            java.lang.String r1 = "xiaomi"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lcf
            goto Lde
        Lcf:
            nq3.m r0 = nq3.m.f313347a
            goto Le0
        Ld2:
            java.lang.String r1 = "huawei"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Ldb
            goto Lde
        Ldb:
            nq3.f r0 = nq3.f.f313338a
            goto Le0
        Lde:
            nq3.b r0 = nq3.d.f313336a
        Le0:
            r9.f313343a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nq3.i.<init>():void");
    }

    @Override // nq3.b
    public int a() {
        return this.f313343a.a();
    }

    @Override // nq3.b
    public boolean b() {
        return this.f313343a.b();
    }

    @Override // nq3.b
    public void c(Context context) {
        o.g(context, "context");
        this.f313343a.c(context);
    }
}
