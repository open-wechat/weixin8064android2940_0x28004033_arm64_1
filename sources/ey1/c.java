package ey1;

import android.app.Activity;
import com.tencent.mm.plugin.expt.hellhound.ext.session.config.f;
import cy1.g;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wq4.ap5;
import wq4.bp5;
import wq4.js4;
import wq4.ks4;
import wq4.sm3;

/* loaded from: classes14.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f224512a = new HashMap();

    public static void a(Object obj, ks4 ks4Var, boolean z16) {
        f.a().getClass();
        ap5 ap5VarA = g.a();
        if (ap5VarA == null || ap5VarA.f394988d) {
            return;
        }
        Iterator it = ap5VarA.f394989e.iterator();
        while (it.hasNext()) {
            bp5 bp5Var = (bp5) it.next();
            if (bp5Var != null) {
                Iterator it5 = bp5Var.f395808e.iterator();
                while (it5.hasNext()) {
                    js4 js4Var = (js4) it5.next();
                    if (js4Var != null) {
                        h65.b bVarE = dy1.b.e(ks4Var.f403407d, obj.getClass().getSimpleName());
                        if (bVarE == null) {
                            return;
                        }
                        sm3 sm3Var = (sm3) bVarE.a(0);
                        b.a(obj, js4Var, sm3Var, true, z16);
                        dy1.b.i(sm3Var, ((Integer) bVarE.a(1)).intValue());
                        return;
                    }
                }
                return;
            }
        }
    }

    public static synchronized void b(int i16) {
        Activity activity;
        WeakReference weakReference = (WeakReference) ((HashMap) f224512a).get(Integer.valueOf(i16));
        if (weakReference != null && (activity = (Activity) weakReference.get()) != null) {
            if (activity.isDestroyed()) {
                return;
            }
            ks4 ks4VarE = cy1.c.e();
            if (ks4VarE != null) {
                a(activity, ks4VarE, false);
            }
        }
    }

    public static synchronized void c(int i16) {
        Activity activity;
        WeakReference weakReference = (WeakReference) ((HashMap) f224512a).get(Integer.valueOf(i16));
        if (weakReference != null && (activity = (Activity) weakReference.get()) != null) {
            if (activity.isDestroyed()) {
                return;
            }
            ks4 ks4VarE = cy1.c.e();
            if (ks4VarE != null) {
                a(activity, ks4VarE, true);
            }
        }
    }
}
