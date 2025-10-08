package com.tencent.mm.permission;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MicrophoneMuteDlgEvent;
import com.tencent.mm.autogen.events.PermissionOpMarkEvent;
import com.tencent.mm.autogen.events.PermissionShowDlgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ko;
import eo.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import nt0.n8;
import rg0.j1;
import tw4.u7;

/* loaded from: classes4.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f68192a;

    static {
        HashMap map = new HashMap();
        f68192a = map;
        map.put(1, new a(38, 40, 41, R.string.f46487xb, R.string.f46484x8));
        map.put(2, new a(43, 44, 45, R.string.f46486xa, R.string.f46485x9));
    }

    public b() {
        final b0 b0Var = b0.f50648d;
        IListener<PermissionOpMarkEvent> iListener = new IListener<PermissionOpMarkEvent>(this, b0Var) { // from class: com.tencent.mm.permission.PermissionMgr$1
            {
                this.__eventId = 1740184941;
            }

            /* JADX WARN: Removed duplicated region for block: B:57:0x0230  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x0272  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x027f  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x028f  */
            /* JADX WARN: Type inference failed for: r7v0 */
            /* JADX WARN: Type inference failed for: r7v22 */
            /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object[], java.lang.String, yn.a] */
            /* JADX WARN: Type inference failed for: r7v5 */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r17) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 683
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.permission.PermissionMgr$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        IListener<PermissionShowDlgEvent> iListener2 = new IListener<PermissionShowDlgEvent>(this, b0Var) { // from class: com.tencent.mm.permission.PermissionMgr$2
            {
                this.__eventId = -126342985;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                PermissionShowDlgEvent permissionShowDlgEvent = (PermissionShowDlgEvent) iEvent;
                ko koVar = permissionShowDlgEvent.f51963h;
                b.a(permissionShowDlgEvent.f51962g.f213302a, false);
                koVar.getClass();
                return false;
            }
        };
        IListener<MicrophoneMuteDlgEvent> iListener3 = new IListener<MicrophoneMuteDlgEvent>(this, b0Var) { // from class: com.tencent.mm.permission.PermissionMgr$3
            {
                this.__eventId = -1844812114;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.j("MicroMsg.PermissionMgr", "show mute dlg", null);
                Context context = a3.f181960a;
                int i16 = PermissionWarningDialog.f68187h;
                Intent intent = new Intent(context, (Class<?>) PermissionWarningDialog.class);
                intent.putExtra("warning_type", 3);
                intent.addFlags(805306368);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/permission/PermissionWarningDialog", "showMicroPhoneMuteAlert", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/permission/PermissionWarningDialog", "showMicroPhoneMuteAlert", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return false;
            }
        };
        iListener.alive();
        iListener2.alive();
        iListener3.alive();
    }

    public static boolean a(int i16, boolean z16) {
        int iB;
        int iB2;
        int iB3;
        j jVar = new j();
        if (j1.a()) {
            iB2 = b("ShowPermissionDialog", 0);
            iB3 = b("OnlyScanRunningService", 0);
            iB = b("Interval4ShowPmsDialog", 0);
        } else {
            iB = 3600000;
            iB2 = 1;
            iB3 = 1;
        }
        m2.j("MicroMsg.PermissionMgr", "showDlg: %d, filter: %d, interval: %d", Integer.valueOf(iB2), Integer.valueOf(iB3), Integer.valueOf(iB));
        HashMap map = (HashMap) f68192a;
        Iterator it = map.values().iterator();
        long j16 = 0;
        while (it.hasNext()) {
            long jD = n8.g().d(((a) it.next()).f68191b, 0L);
            if (j16 < jD) {
                j16 = jD;
            }
        }
        boolean z17 = 1 == iB2 && System.currentTimeMillis() - j16 >= ((long) iB);
        if (1 == i16) {
            n8.g().h(((a) map.get(Integer.valueOf(i16))).f68191b, System.currentTimeMillis());
            Context context = a3.f181960a;
            u7.m(context, context.getString(R.string.f46488mj5));
        } else if (z17) {
            n8.g().h(((a) map.get(Integer.valueOf(i16))).f68191b, System.currentTimeMillis());
            m2.j("MicroMsg.PermissionMgr", "tryDirectlyShowDefaultPermissionDialog, chkType: %s, filter: %s, dueToException: %s", Integer.valueOf(i16), Integer.valueOf(iB3), Boolean.valueOf(z16));
            if (1 == i16) {
                n8.g().h(42, System.currentTimeMillis());
                Context context2 = a3.f181960a;
                boolean z18 = 1 == iB3;
                int i17 = PermissionWarningDialog.f68187h;
                Intent intent = new Intent(context2, (Class<?>) PermissionWarningDialog.class);
                intent.putExtra("warning_type", 2);
                intent.putExtra("warning_filter", z18);
                intent.putExtra("warning_due2Exception", z16);
                intent.addFlags(805306368);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/permission/PermissionWarningDialog", "showReportAppListAlert", "(Landroid/content/Context;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context2, "com/tencent/mm/permission/PermissionWarningDialog", "showReportAppListAlert", "(Landroid/content/Context;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        m2.j("MicroMsg.PermissionMgr", "showPermissionDialog cost: " + jVar.a() + ", needShowDlg: " + z17, null);
        return false;
    }

    public static int b(String str, int i16) {
        try {
            return x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d(str), i16);
        } catch (Exception unused) {
            m2.e("MicroMsg.PermissionMgr", "getIntValFromDynamicConfig parseInt failed, val: " + str, null);
            return i16;
        }
    }
}
