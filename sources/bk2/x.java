package bk2;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final long f16806d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f16807e;

    public x(long j16, WeakReference rMiniviewPlugin) {
        kotlin.jvm.internal.o.g(rMiniviewPlugin, "rMiniviewPlugin");
        this.f16806d = j16;
        this.f16807e = rMiniviewPlugin;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        Activity activity;
        y yVar;
        b0 b0Var = (b0) this.f16807e.get();
        boolean zYa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a);
        Context context = b0Var != null ? b0Var.R0().getContext() : null;
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
            WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
            activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
        }
        m2.j("ReplayMiniViewPlugin", "isTopApp context:" + context + ",topActivity:" + activity, null);
        boolean zB = kotlin.jvm.internal.o.b(context, activity);
        xj2.u0 u0Var = xj2.k1.f424159r;
        boolean z16 = u0Var.a().f424166e != null;
        StringBuilder sb6 = new StringBuilder("excute delay task,liveId:");
        long j16 = this.f16806d;
        sb6.append(j16);
        sb6.append(",permission:");
        sb6.append(zYa);
        sb6.append(",isTopApp:");
        sb6.append(zB);
        sb6.append(",replayFullViewShow:");
        sb6.append(z16);
        sb6.append('!');
        m2.j("ReplayMiniViewPlugin", sb6.toString(), null);
        dk2.j jVar = b0Var != null ? (dk2.j) b0Var.P0(dk2.j.class) : null;
        if (jVar != null) {
            jVar.M3(false);
        }
        if (b0Var != null && (yVar = (y) ((oh5.n) b0Var.f16670q).getValue()) != null) {
            ((g70.f) ((h70.i) bv4.n0.c(h70.i.class))).Ba(yVar);
        }
        if (zYa || zB) {
            return;
        }
        if (b0Var != null) {
            b0Var.R0().finish();
        }
        if (z16) {
            return;
        }
        u0Var.a().l(10, j16, true);
    }
}
