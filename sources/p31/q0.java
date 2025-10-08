package p31;

import android.content.Context;
import com.hilive.mediasdk.MediaSdk;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class q0 {

    /* renamed from: g */
    public static volatile Map f324044g = new HashMap(1);

    /* renamed from: h */
    public static final m0 f324045h = m0.Hardware;

    /* renamed from: a */
    public final q3 f324046a;

    /* renamed from: b */
    public final b f324047b;

    /* renamed from: c */
    public final MediaSdk f324048c = new MediaSdk();

    /* renamed from: d */
    public o0 f324049d = o0.NotInit;

    /* renamed from: e */
    public r0 f324050e = null;

    /* renamed from: f */
    public r0 f324051f = null;

    public q0(t8 t8Var) {
        Context f139119d = t8Var.getF139119d();
        q3 q3Var = new q3("wegame_screen_recorder_worker");
        this.f324046a = q3Var;
        if (f324045h != m0.Software) {
            this.f324047b = new f(t8Var);
        }
        q3Var.postToWorker(new w(this, f139119d));
    }

    public static boolean a(q0 q0Var) {
        o0 o0Var = q0Var.f324049d;
        if (o0Var != o0.NotInit && o0Var != o0.Inited) {
            q0Var.f324047b.getClass();
            r0 r0Var = q0Var.f324050e;
            if (r0Var != null && !x8.K0(((i31.c) r0Var).f266540a)) {
                return true;
            }
        }
        return false;
    }

    public static q0 b(String str, t8 t8Var) {
        if (x8.K0(str)) {
            throw new RuntimeException("Null or nil appid");
        }
        q0 q0Var = null;
        if (!((HashMap) f324044g).containsKey(str)) {
            synchronized (q0.class) {
                if (!((HashMap) f324044g).containsKey(str)) {
                    q0Var = new q0(t8Var);
                    ((HashMap) f324044g).put(str, q0Var);
                }
            }
        }
        return q0Var == null ? (q0) ((HashMap) f324044g).get(str) : q0Var;
    }
}
