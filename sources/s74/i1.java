package s74;

import android.graphics.Bitmap;
import b94.f5;
import com.tencent.mm.sdk.platformtools.w1;
import f74.o3;
import f74.r3;
import gf5.oc0;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class i1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f353606d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f353607e;

    /* renamed from: f */
    public final /* synthetic */ w1 f353608f;

    /* renamed from: g */
    public final /* synthetic */ qa0.x f353609g;

    public i1(String str, Bitmap bitmap, w1 w1Var, qa0.x xVar) {
        this.f353606d = str;
        this.f353607e = bitmap;
        this.f353608f = w1Var;
        this.f353609g = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = m1.f353628a;
        HashMap map2 = m1.f353628a;
        String str = this.f353606d;
        Object arrayList = map2.get(str);
        qa0.x xVar = this.f353609g;
        if (arrayList != null) {
            ArrayList arrayList2 = (ArrayList) arrayList;
            if (!arrayList2.isEmpty()) {
                if (xVar != null) {
                    arrayList2.add(xVar);
                    return;
                }
                return;
            }
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (xVar != null) {
            ((ArrayList) arrayList).add(xVar);
        }
        map2.put(str, arrayList);
        r3 r3Var = r3.f226935a;
        k1 k1Var = new k1(str, this.f353608f);
        Bitmap bitmap = this.f353607e;
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        oh5.l lVarC = r3Var.c(bitmap);
        if (lVarC == null) {
            k1Var.invoke(null);
            return;
        }
        ((f5) r3.f226936b).g0((byte[]) lVarC.f319907d, (oc0) lVarC.f319908e, new o3(k1Var));
    }
}
