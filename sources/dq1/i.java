package dq1;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import bv4.w;
import com.tencent.mm.plugin.zero.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rd5.t0;

@cv4.b(dependencies = {n1.class, gw1.i.class})
/* loaded from: classes8.dex */
public class i extends w {

    /* renamed from: d, reason: collision with root package name */
    public List f215459d;

    public final void aa(Handler handler) {
        m2.j("MicroMsg.SystemCrashFixPatch", "api level :" + Build.VERSION.SDK_INT, null);
        if (this.f215459d == null) {
            ArrayList arrayList = new ArrayList();
            this.f215459d = arrayList;
            arrayList.add(new gq1.f());
            ((ArrayList) this.f215459d).add(new hq1.a());
            ((ArrayList) this.f215459d).add(new com.tencent.mm.plugin.crashfix.patch.killself.b());
            ((ArrayList) this.f215459d).add(new com.tencent.mm.plugin.crashfix.patch.phonestateoverflow.e());
            ((ArrayList) this.f215459d).add(new fq1.c());
            ((ArrayList) this.f215459d).add(new eq1.b());
        }
        Iterator it = ((ArrayList) this.f215459d).iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (fVar.a(Build.VERSION.SDK_INT)) {
                if (fVar instanceof e) {
                    handler.postDelayed(new h(this, (e) fVar, fVar), 0L);
                } else {
                    m2.j("MicroMsg.SystemCrashFixPatch", fVar.getClass().getCanonicalName() + " : " + fVar.b(), null);
                }
            }
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        Handler handler = new Handler(Looper.myLooper());
        if (!a3.m()) {
            aa(handler);
            return;
        }
        ((t0) t0.f344539d).g(new g(this, handler));
    }
}
