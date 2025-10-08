package ax2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import ax2.k;
import com.tencent.mm.plugin.generic.report.finderevent.FinderPageEnterMonitor$screenStateReceiver$1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class k {

    /* renamed from: a */
    public static final k f10240a = new k();

    /* renamed from: b */
    public static int f10241b;

    /* renamed from: c */
    public static int f10242c;

    /* renamed from: d */
    public static int f10243d;

    /* renamed from: e */
    public static Boolean f10244e;

    /* renamed from: f */
    public static Boolean f10245f;

    /* renamed from: g */
    public static Boolean f10246g;

    /* renamed from: h */
    public static boolean f10247h;

    /* renamed from: i */
    public static final Map f10248i;

    /* renamed from: j */
    public static String f10249j;

    /* renamed from: k */
    public static final Map f10250k;

    /* renamed from: l */
    public static long f10251l;

    /* renamed from: m */
    public static String f10252m;

    /* renamed from: n */
    public static Boolean f10253n;

    /* renamed from: o */
    public static final oh5.g f10254o;

    /* renamed from: p */
    public static final FinderPageEnterMonitor$screenStateReceiver$1 f10255p;

    static {
        xw2.e[] eVarArr = xw2.e.f427960d;
        f10241b = 0;
        f10242c = 0;
        f10243d = 0;
        f10248i = new LinkedHashMap();
        f10249j = "";
        f10250k = new LinkedHashMap();
        f10254o = oh5.h.a(j.f10239d);
        oh5.h.a(i.f10238d);
        f10255p = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.generic.report.finderevent.FinderPageEnterMonitor$screenStateReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                o.g(context, "context");
                o.g(intent, "intent");
                String action = intent.getAction();
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode == -2128145023) {
                        if (action.equals("android.intent.action.SCREEN_OFF")) {
                            m2.j("MicroMsg.FinderPageEnterMonitor", "ACTION_SCREEN_OFF!", null);
                        }
                    } else {
                        if (iHashCode == -1454123155) {
                            if (action.equals("android.intent.action.SCREEN_ON")) {
                                k kVar = k.f10240a;
                                m2.j("MicroMsg.FinderPageEnterMonitor", "ACTION_SCREEN_ON!", null);
                                return;
                            }
                            return;
                        }
                        if (iHashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                            k kVar2 = k.f10240a;
                            k.f10251l = SystemClock.elapsedRealtime();
                            m2.j("MicroMsg.FinderPageEnterMonitor", "ACTION_USER_PRESENT\uff0clastUserPresentTime = " + k.f10251l, null);
                        }
                    }
                }
            }
        };
    }

    public final boolean a(String str) {
        return kotlin.jvm.internal.o.b("com.tencent.mm.ui.LauncherUI", str) || kotlin.jvm.internal.o.b("LauncherUI", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.lang.String r6, int r7, java.lang.Integer r8) {
        /*
            r5 = this;
            r0 = 1
            java.lang.String r1 = "MicroMsg.FinderPageEnterMonitor"
            r2 = 0
            if (r8 == 0) goto L1e
            int r3 = r8.intValue()
            ax2.k.f10242c = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "floatBallSessionEnterType "
            r3.<init>(r4)
            r3.append(r8)
            java.lang.String r8 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r2)
            goto L6f
        L1e:
            xw2.e[] r8 = xw2.e.f427960d
            r8 = 2
            if (r7 == r8) goto L69
            xw2.e[] r3 = xw2.e.f427960d
            r3 = 8
            if (r7 != r3) goto L2a
            goto L69
        L2a:
            xw2.e[] r3 = xw2.e.f427960d
            r3 = 4
            if (r7 == r3) goto L62
            xw2.e[] r3 = xw2.e.f427960d
            r3 = 5
            if (r7 != r3) goto L35
            goto L62
        L35:
            xw2.e[] r8 = xw2.e.f427960d
            r8 = 6
            if (r7 != r8) goto L6f
            int r8 = ax2.k.f10243d
            int r3 = ax2.k.f10242c
            if (r8 == r3) goto L6f
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r3 = "fix mSessionEnterSource cur: "
            r8.<init>(r3)
            int r3 = ax2.k.f10242c
            r8.append(r3)
            java.lang.String r3 = " -> "
            r8.append(r3)
            int r3 = ax2.k.f10243d
            r8.append(r3)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r2)
            int r8 = ax2.k.f10243d
            ax2.k.f10242c = r8
            goto L6f
        L62:
            int r3 = ax2.k.f10242c
            ax2.k.f10243d = r3
            ax2.k.f10242c = r8
            goto L6f
        L69:
            int r8 = ax2.k.f10242c
            ax2.k.f10243d = r8
            ax2.k.f10242c = r0
        L6f:
            ax2.k.f10241b = r7
            ax2.k.f10247h = r0
            ax2.k.f10252m = r2
            ax2.k.f10253n = r2
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "enter type "
            r8.<init>(r0)
            int r0 = ax2.k.f10241b
            r8.append(r0)
            java.lang.String r0 = ", mSessionEnterSource type "
            r8.append(r0)
            int r0 = ax2.k.f10242c
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r2)
            com.tencent.mm.autogen.events.EnterFinderHomeTaskTypeEvent r8 = new com.tencent.mm.autogen.events.EnterFinderHomeTaskTypeEvent
            r8.<init>()
            if (r6 != 0) goto L9d
            java.lang.String r6 = ""
        L9d:
            dl.x4 r0 = r8.f51457g
            r0.f214550a = r6
            r0.f214551b = r7
            int r6 = ax2.k.f10242c
            r0.f214552c = r6
            r8.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ax2.k.b(java.lang.String, int, java.lang.Integer):void");
    }
}
