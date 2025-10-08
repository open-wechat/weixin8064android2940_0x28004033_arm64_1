package ik2;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import ph5.c1;
import wq4.al2;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static final d f270569b = c.f270568a;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f270570a = new ConcurrentHashMap();

    public d() {
        Context applicationContext = a3.f181960a.getApplicationContext();
        o.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new b(this));
    }

    public final int a(Activity activity) {
        Intent intent = activity.getIntent();
        if (intent != null) {
            return intent.getIntExtra("KEY_FINDER_PROCESS_ID", 0);
        }
        return 0;
    }

    public final void b(String str, a aVar, String str2) {
        StringBuilder sb6 = new StringBuilder("reportData activity:");
        sb6.append(str);
        sb6.append(" processId:");
        sb6.append(aVar.f270563a);
        sb6.append(" inTime:");
        long j16 = aVar.f270564b;
        sb6.append(j16);
        sb6.append(" outTime:");
        sb6.append(aVar.f270565c);
        sb6.append(" source:");
        sb6.append(str2);
        m2.j("FinderProcessOutReporter", sb6.toString(), null);
        v vVar = (v) n0.c(v.class);
        al2 al2Var = aVar.f270566d;
        ((kq1.a) vVar).hc("finder_process_out", null, c1.j(new l("comment_scene", Integer.valueOf(al2Var.getInteger(5))), new l("finder_context_id", al2Var.getString(1)), new l("finder_tab_context_id", al2Var.getString(2)), new l("in_time", Long.valueOf(j16)), new l("out_time", Long.valueOf(aVar.f270565c)), new l("finder_process_id", Integer.valueOf(aVar.f270563a))), 25496);
    }
}
