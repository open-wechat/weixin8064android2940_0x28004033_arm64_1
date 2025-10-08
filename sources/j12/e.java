package j12;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import dz0.u3;
import dz0.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import pp2.f5;
import rd5.t0;
import sf2.f4;

/* loaded from: classes9.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final e f275994d = new e();

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        boolean z16;
        boolean z17 = false;
        try {
            LinkedList linkedListX0 = ((w6) n0.c(w6.class)).Ad().x0();
            m2.j("Finder.AccountLogicHandler", "checkAccountDeletingTask size:" + linkedListX0.size(), null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedListX0) {
                if (((f4) obj).systemRowid != -1) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                f4 f4Var = (f4) it.next();
                m2.j("Finder.AccountLogicHandler", "checkAccountDeletingTask del username = " + f4Var.field_username + ", type:" + f4Var.field_type, null);
                int i16 = f4Var.field_type;
                if (i16 == 1) {
                    k12.b bVar = k12.b.f285577e;
                    String field_username = f4Var.field_username;
                    kotlin.jvm.internal.o.f(field_username, "field_username");
                    bVar.s0(field_username, q12.j.f332244z);
                } else if (i16 != 2) {
                    m2.j("Finder.AccountLogicHandler", "checkAccountDeletingTask unknown type:" + f4Var.field_type, null);
                } else {
                    w6 w6Var = (w6) ((f5) n0.c(f5.class));
                    w6Var.getClass();
                    ((t0) t0.f344539d).p(new u3(f4Var, "checkAccountDeletingTask", w6Var));
                }
            }
        } catch (Exception e16) {
            m2.j("Finder.AccountLogicHandler", "checkAccountDeletingTask Exception:" + e16.getMessage(), null);
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str2 = z.f182616a;
            }
            if (z17) {
                throw e16;
            }
        }
    }
}
