package k42;

import android.os.Message;
import android.util.SparseArray;
import b32.l1;
import b32.m1;
import b32.n1;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import g32.m6;
import java.util.List;
import rg0.j1;

/* loaded from: classes9.dex */
public final class g0 implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f286193d;

    public g0(i0 i0Var) {
        this.f286193d = i0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        oh5.o oVar;
        kotlin.jvm.internal.o.g(it, "it");
        if (j1.a()) {
            int i16 = it.what;
            i0 i0Var = this.f286193d;
            if (i16 == i0Var.f286205i && i0Var.f286202f == 0 && (!i0Var.f286200d.isEmpty()) && (oVar = (oh5.o) i0Var.f286200d.peek()) != null) {
                i0Var.f286202f = ((Number) oVar.f319915d).intValue();
                r2 r2VarD = j1.u().d();
                y2 y2Var = y2.USERINFO_FINDER_CLEAN_FINDER_SYNC_VERSION_INT_SYNC;
                int iR = r2VarD.r(y2Var, 0);
                a20 a20Var = a20.f118939a;
                int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.Y6).getValue()).p()).intValue();
                if (iIntValue > iR) {
                    SparseArray sparseArray = i0.f286197p;
                    m2.s("Finder.SyncExtension", "clean keybuf. svrCleanVersion=" + iIntValue + " cleanVersion=" + iR, null);
                    j1.u().d().x(y2.USERINFO_FINDER_SYNC_KEYBUF2_STRING_SYNC, "");
                    j1.u().d().x(y2Var, Integer.valueOf(iIntValue));
                    ql3.f.INSTANCE.idkeyStat(1292L, 30L, 1L, true);
                }
                Object objM = j1.u().d().m(y2.USERINFO_FINDER_SYNC_KEYBUF2_STRING_SYNC, "");
                kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
                byte[] bArrH = x8.h((String) objM);
                k12.b bVar = k12.b.f285577e;
                List listZ3 = bVar.z3(true);
                String strM0 = bVar.m0();
                l1 l1Var = n1.f11587f0;
                int i17 = i0Var.f286202f;
                l1Var.getClass();
                j1.d().g(new m6(strM0, listZ3, bArrH, 4194304 | i17 | 8388608, ((Number) oVar.f319916e).intValue(), (m1) oVar.f319917f));
            }
        } else {
            SparseArray sparseArray2 = i0.f286197p;
            m2.e("Finder.SyncExtension", "Account no ready!", null);
        }
        return false;
    }
}
