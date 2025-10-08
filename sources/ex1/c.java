package ex1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.j0;
import jy1.q;
import wq4.a2;
import wq4.q96;
import yx1.h;

/* loaded from: classes14.dex */
public class c implements jx1.e {
    public void a(a2 a2Var, a2 a2Var2) {
        q96 q96Var;
        if (a2Var == null) {
            return;
        }
        Object[] objArr = new Object[2];
        objArr[0] = a2Var.f394362d.f408147d;
        objArr[1] = a2Var2 == null ? "NULL" : a2Var2.f394362d.f408147d;
        m2.j("HABBYGE-MALI.HellhoundService", "Stack, onPopWithSlience: %s, %s", objArr);
        yx1.a aVar = yx1.a.f440227a;
        q96 q96Var2 = a2Var.f394362d;
        aVar.c(q96Var2.f408147d, q96Var2.f408149f, h.f440234f);
        ay1.c.g().k(null, a2Var, 2, a2Var2);
        q.a().d(3, a2Var.f394362d.f408147d, null);
        tx1.e.f367916a.c(a2Var.f394362d.f408147d, null);
        j0 j0Var = f.f224474d;
        if (j0Var == null || (q96Var = a2Var.f394362d) == null) {
            return;
        }
        j0Var.B(q96Var.f408148e);
    }

    public void b(Activity activity, a2 a2Var, a2 a2Var2) {
        if (a2Var == null) {
            return;
        }
        Object[] objArr = new Object[2];
        objArr[0] = a2Var.f394362d.f408147d;
        objArr[1] = a2Var2 == null ? "NULL" : a2Var2.f394362d.f408147d;
        m2.j("HABBYGE-MALI.HellhoundService", "Stack, onPush: %s, %s", objArr);
        ay1.c.g().k(activity, a2Var, 0, a2Var2);
        j0 j0Var = f.f224474d;
        if (j0Var == null || a2Var.f394362d == null) {
            return;
        }
        j0Var.G(null);
    }

    public void c(a2 a2Var, a2 a2Var2) {
        if (a2Var == null) {
            return;
        }
        Object[] objArr = new Object[3];
        q96 q96Var = a2Var.f394362d;
        objArr[0] = q96Var.f408147d;
        objArr[1] = Long.valueOf(q96Var.f408149f);
        objArr[2] = a2Var2 == null ? "NULL" : a2Var2.f394362d.f408147d;
        m2.j("HABBYGE-MALI.HellhoundService", "onPushStackAsync: %s, %s, %s", objArr);
        ay1.c.g().k(null, a2Var, 0, a2Var2);
        j0 j0Var = f.f224474d;
        if (j0Var == null || a2Var.f394362d == null) {
            return;
        }
        j0Var.G(null);
    }
}
