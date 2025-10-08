package b6;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.foreground.SystemForegroundService;
import d6.n;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import t5.a0;
import t5.o;
import u5.w;

/* loaded from: classes11.dex */
public class d implements y5.c, u5.b {

    /* renamed from: q */
    public static final String f12733q = a0.e("SystemFgDispatcher");

    /* renamed from: d */
    public final Context f12734d;

    /* renamed from: e */
    public final w f12735e;

    /* renamed from: f */
    public final f6.a f12736f;

    /* renamed from: g */
    public final Object f12737g = new Object();

    /* renamed from: h */
    public String f12738h;

    /* renamed from: i */
    public final Map f12739i;

    /* renamed from: m */
    public final Map f12740m;

    /* renamed from: n */
    public final Set f12741n;

    /* renamed from: o */
    public final y5.d f12742o;

    /* renamed from: p */
    public c f12743p;

    public d(Context context) {
        this.f12734d = context;
        w wVarC = w.c(context);
        this.f12735e = wVarC;
        f6.a aVar = wVarC.f369967d;
        this.f12736f = aVar;
        this.f12738h = null;
        this.f12739i = new LinkedHashMap();
        this.f12741n = new HashSet();
        this.f12740m = new HashMap();
        this.f12742o = new y5.d(context, aVar, this);
        wVarC.f369969f.a(this);
    }

    public static Intent b(Context context, String str, o oVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", oVar.f361507a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", oVar.f361508b);
        intent.putExtra("KEY_NOTIFICATION", oVar.f361509c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str, o oVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", oVar.f361507a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", oVar.f361508b);
        intent.putExtra("KEY_NOTIFICATION", oVar.f361509c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @Override // y5.c
    public void a(List list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            a0.c().a(f12733q, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            w wVar = this.f12735e;
            ((f6.c) wVar.f369967d).a(new n(wVar, str, true));
        }
    }

    @Override // u5.b
    public void d(String str, boolean z16) {
        Map.Entry entry;
        synchronized (this.f12737g) {
            c6.w wVar = (c6.w) ((HashMap) this.f12740m).remove(str);
            if (wVar != null ? ((HashSet) this.f12741n).remove(wVar) : false) {
                this.f12742o.b(this.f12741n);
            }
        }
        o oVar = (o) this.f12739i.remove(str);
        if (str.equals(this.f12738h) && this.f12739i.size() > 0) {
            Iterator it = ((LinkedHashMap) this.f12739i).entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f12738h = (String) entry.getKey();
            if (this.f12743p != null) {
                o oVar2 = (o) entry.getValue();
                c cVar = this.f12743p;
                SystemForegroundService systemForegroundService = (SystemForegroundService) cVar;
                systemForegroundService.f8173e.post(new e(systemForegroundService, oVar2.f361507a, oVar2.f361509c, oVar2.f361508b));
                SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.f12743p;
                systemForegroundService2.f8173e.post(new g(systemForegroundService2, oVar2.f361507a));
            }
        }
        c cVar2 = this.f12743p;
        if (oVar == null || cVar2 == null) {
            return;
        }
        a0.c().a(f12733q, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(oVar.f361507a), str, Integer.valueOf(oVar.f361508b)), new Throwable[0]);
        SystemForegroundService systemForegroundService3 = (SystemForegroundService) cVar2;
        systemForegroundService3.f8173e.post(new g(systemForegroundService3, oVar.f361507a));
    }

    public final void e(Intent intent) {
        int i16 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        a0.c().a(f12733q, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.f12743p == null) {
            return;
        }
        o oVar = new o(intExtra, notification, intExtra2);
        Map map = this.f12739i;
        map.put(stringExtra, oVar);
        if (TextUtils.isEmpty(this.f12738h)) {
            this.f12738h = stringExtra;
            SystemForegroundService systemForegroundService = (SystemForegroundService) this.f12743p;
            systemForegroundService.f8173e.post(new e(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.f12743p;
        systemForegroundService2.f8173e.post(new f(systemForegroundService2, intExtra, notification));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i16 |= ((o) ((Map.Entry) it.next()).getValue()).f361508b;
        }
        o oVar2 = (o) linkedHashMap.get(this.f12738h);
        if (oVar2 != null) {
            SystemForegroundService systemForegroundService3 = (SystemForegroundService) this.f12743p;
            systemForegroundService3.f8173e.post(new e(systemForegroundService3, oVar2.f361507a, oVar2.f361509c, i16));
        }
    }

    @Override // y5.c
    public void f(List list) {
    }
}
