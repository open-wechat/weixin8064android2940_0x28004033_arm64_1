package ji;

import ai.q0;
import ai.s0;
import ai.u0;
import ai.x0;
import android.os.Build;
import com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.File;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import yh.d0;

/* loaded from: classes11.dex */
public abstract class c {

    /* renamed from: d */
    public static volatile boolean f280108d;

    /* renamed from: a */
    public final com.tencent.matrix.resource.watcher.f f280109a;

    /* renamed from: b */
    public ei.e f280110b;

    /* renamed from: c */
    public ei.d f280111c;

    public c(com.tencent.matrix.resource.watcher.f fVar) {
        this.f280109a = fVar;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x006c -> B:55:0x007c). Please report as a decompilation issue!!! */
    public ai.a a(File file, String str) throws InterruptedException {
        ai.a aVarA;
        f280108d = true;
        String str2 = ((com.tencent.matrix.resource.x) pg.d.d().a(com.tencent.matrix.resource.x.class)).f34413h.f211615d;
        int i16 = Build.VERSION.SDK_INT;
        EnumSet enumSetAllOf = EnumSet.allOf(q0.class);
        s0 s0Var = new s0();
        Iterator it = enumSetAllOf.iterator();
        while (it.hasNext()) {
            q0 q0Var = (q0) it.next();
            if (q0Var.a(i16, str2)) {
                q0Var.b(s0Var);
                s0Var.f3601e.f3602a = q0Var.name();
            }
        }
        u0 u0Var = new u0(s0Var);
        try {
            x0 x0Var = new x0(file);
            zh.a aVar = new zh.a(str, u0Var);
            long jNanoTime = System.nanoTime();
            try {
                ub.m mVar = x0Var.f3614a;
                ub.j jVarB = aVar.b(str, mVar);
                aVarA = jVarB == null ? ai.a.b(bi.a.a(jNanoTime)) : aVar.a(jNanoTime, mVar, jVarB);
            } catch (Throwable th6) {
                aVarA = ai.a.a(th6, bi.a.a(jNanoTime));
            }
        } catch (IOException e16) {
            aVarA = ai.a.a(e16, 0L);
        }
        this.f280109a.d();
        f280108d = false;
        return aVarA;
    }

    public abstract boolean b(DestroyedActivityInfo destroyedActivityInfo);

    public final void c(int i16, di.b bVar, String str, String str2, String str3, String str4) throws JSONException {
        d(i16, bVar, str, str2, str3, str4, 0);
    }

    public final void d(int i16, di.b bVar, String str, String str2, String str3, String str4, int i17) throws JSONException {
        e(i16, bVar, str, str2, str3, str4, i17, null);
    }

    public final void e(int i16, di.b bVar, String str, String str2, String str3, String str4, int i17, String str5) throws JSONException {
        d0 d0Var = new d0(i16);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("dump_mode", bVar.name());
            jSONObject.put(EnvConsts.ACTIVITY_MANAGER_SRVNAME, str);
            jSONObject.put("ref_key", str2);
            jSONObject.put("leak_detail", str3);
            jSONObject.put("cost_millis", str4);
            jSONObject.put("retry_count", i17);
            jSONObject.put("hprof_path", str5);
        } catch (JSONException e16) {
            vi.j.d("Matrix.LeakProcessor.Base", e16, "", new Object[0]);
        }
        d0Var.f436679d = jSONObject;
        this.f280109a.f34393e.d(d0Var);
    }
}
