package nh;

import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final yg.c1 f311204a;

    /* renamed from: b, reason: collision with root package name */
    public final List f311205b = new a1(this);

    public b1(yg.c1 c1Var) {
        this.f311204a = c1Var;
    }

    public static String c(f4.d dVar, f4.d dVar2, List list) {
        Iterator it = list.iterator();
        String string = "";
        while (it.hasNext()) {
            f4.d dVar3 = (f4.d) it.next();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            sb6.append(TextUtils.isEmpty(string) ? "" : ">>");
            sb6.append((String) dVar3.f225778a);
            string = sb6.toString();
        }
        return "calls: " + string + "\ncurr: " + ((String) dVar.f225778a) + ", from=" + Log.getStackTraceString((Throwable) dVar.f225779b) + "last: " + ((String) dVar2.f225778a) + ", from=" + Log.getStackTraceString((Throwable) dVar2.f225779b);
    }

    public final void a(String str, f4.d dVar, List list) {
        Iterator it = list.iterator();
        String string = "";
        while (it.hasNext()) {
            f4.d dVar2 = (f4.d) it.next();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            sb6.append(TextUtils.isEmpty(string) ? "" : ">>");
            sb6.append((String) dVar2.f225778a);
            string = sb6.toString();
        }
        zn.a.a(1, "errCompositors", (Throwable) dVar.f225779b, null, "inspect", this.f311204a.y(), (String) dVar.f225778a, str, string);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a A[Catch: all -> 0x00be, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x002d, B:9:0x0036, B:10:0x003e, B:27:0x006d, B:30:0x007a, B:12:0x0042, B:15:0x004c, B:18:0x0056, B:21:0x005f, B:6:0x001b), top: B:36:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void b() {
        /*
            r8 = this;
            monitor-enter(r8)
            f4.d r0 = new f4.d     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r1 = "clear"
            java.lang.Throwable r2 = new java.lang.Throwable     // Catch: java.lang.Throwable -> Lbe
            r2.<init>()     // Catch: java.lang.Throwable -> Lbe
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> Lbe
            java.util.List r2 = r8.f311205b     // Catch: java.lang.Throwable -> Lbe
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch: java.lang.Throwable -> Lbe
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> Lbe
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L1b
            r2 = r4
            goto L2d
        L1b:
            java.util.List r2 = r8.f311205b     // Catch: java.lang.Throwable -> Lbe
            r5 = r2
            java.util.ArrayList r5 = (java.util.ArrayList) r5     // Catch: java.lang.Throwable -> Lbe
            int r5 = r5.size()     // Catch: java.lang.Throwable -> Lbe
            int r5 = r5 - r3
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch: java.lang.Throwable -> Lbe
            java.lang.Object r2 = r2.get(r5)     // Catch: java.lang.Throwable -> Lbe
            f4.d r2 = (f4.d) r2     // Catch: java.lang.Throwable -> Lbe
        L2d:
            java.util.List r5 = r8.f311205b     // Catch: java.lang.Throwable -> Lbe
            nh.a1 r5 = (nh.a1) r5     // Catch: java.lang.Throwable -> Lbe
            r5.add(r0)     // Catch: java.lang.Throwable -> Lbe
            if (r2 == 0) goto L76
            java.lang.Object r5 = r2.f225778a     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> Lbe
            int r6 = r5.hashCode()     // Catch: java.lang.Throwable -> Lbe
            switch(r6) {
                case -1367724422: goto L5f;
                case -1274442605: goto L56;
                case 94746189: goto L4c;
                case 109757538: goto L42;
                default: goto L41;
            }     // Catch: java.lang.Throwable -> Lbe
        L41:
            goto L69
        L42:
            java.lang.String r3 = "start"
            boolean r3 = r5.equals(r3)     // Catch: java.lang.Throwable -> Lbe
            if (r3 == 0) goto L69
            r3 = 0
            goto L6a
        L4c:
            java.lang.String r3 = "clear"
            boolean r3 = r5.equals(r3)     // Catch: java.lang.Throwable -> Lbe
            if (r3 == 0) goto L69
            r3 = 3
            goto L6a
        L56:
            java.lang.String r6 = "finish"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> Lbe
            if (r5 == 0) goto L69
            goto L6a
        L5f:
            java.lang.String r3 = "cancel"
            boolean r3 = r5.equals(r3)     // Catch: java.lang.Throwable -> Lbe
            if (r3 == 0) goto L69
            r3 = 2
            goto L6a
        L69:
            r3 = -1
        L6a:
            if (r3 == 0) goto L6d
            goto L76
        L6d:
            java.lang.String r3 = "not yet finished, call #finish/#cancel before cleaning"
            java.util.List r5 = r8.f311205b     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r2 = c(r0, r2, r5)     // Catch: java.lang.Throwable -> Lbe
            goto L78
        L76:
            r2 = r4
            r3 = r2
        L78:
            if (r3 == 0) goto Lbc
            java.lang.String r5 = "MicroMsg.battery.MMCompositeMonitors"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbe
            r6.<init>()     // Catch: java.lang.Throwable -> Lbe
            yg.c1 r7 = r8.f311204a     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r7 = r7.y()     // Catch: java.lang.Throwable -> Lbe
            r6.append(r7)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r7 = "#"
            r6.append(r7)     // Catch: java.lang.Throwable -> Lbe
            r6.append(r1)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r1 = " "
            r6.append(r1)     // Catch: java.lang.Throwable -> Lbe
            yg.c1 r1 = r8.f311204a     // Catch: java.lang.Throwable -> Lbe
            int r1 = r1.hashCode()     // Catch: java.lang.Throwable -> Lbe
            r6.append(r1)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r1 = ": "
            r6.append(r1)     // Catch: java.lang.Throwable -> Lbe
            r6.append(r3)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r1 = ", callStackInfo:\n"
            r6.append(r1)     // Catch: java.lang.Throwable -> Lbe
            r6.append(r2)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> Lbe
            com.tencent.mm.sdk.platformtools.m2.s(r5, r1, r4)     // Catch: java.lang.Throwable -> Lbe
            java.util.List r1 = r8.f311205b     // Catch: java.lang.Throwable -> Lbe
            r8.a(r3, r0, r1)     // Catch: java.lang.Throwable -> Lbe
        Lbc:
            monitor-exit(r8)
            return
        Lbe:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nh.b1.b():void");
    }
}
