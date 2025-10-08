package xn3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.scanner.model.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import go3.d2;
import java.util.ArrayList;
import ph5.n0;

/* loaded from: classes13.dex */
public final class s implements ao3.a {

    /* renamed from: a */
    public final /* synthetic */ w f425584a;

    public s(w wVar) {
        this.f425584a = wVar;
    }

    @Override // ao3.m
    public void a(a0 result) {
        b0 b0Var;
        z zVar;
        kotlin.jvm.internal.o.g(result, "result");
        w wVar = this.f425584a;
        wVar.getClass();
        ArrayList arrayList = result.f425491d;
        c0 c0Var = (arrayList == null || (zVar = (z) n0.X(arrayList)) == null) ? null : zVar.f425602d;
        if (c0Var != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            b0 b0Var2 = c0Var.f425518j;
            b0Var2.f425504k = jCurrentTimeMillis - b0Var2.f425495b;
        }
        StringBuilder sb6 = new StringBuilder("onUploadSuccess source: ");
        sb6.append(result.f425488a);
        sb6.append(", session: ");
        sb6.append(result.f425489b);
        sb6.append(", scanImageType: ");
        sb6.append(result.f425490c);
        sb6.append(", uploadDuration: ");
        sb6.append((c0Var == null || (b0Var = c0Var.f425518j) == null) ? null : Long.valueOf(b0Var.f425504k));
        m2.j("MicroMsg.NewAiImageHandler", sb6.toString(), null);
        g0.INSTANCE.y(1259, 251);
        wVar.f425591g.e(result);
    }

    @Override // ao3.m
    public void b(a0 result, int i16, long j16, int i17, int i18, String str) {
        kotlin.jvm.internal.o.g(result, "result");
        StringBuilder sb6 = new StringBuilder("onUploadFailed source: ");
        sb6.append(result.f425488a);
        sb6.append(", session: ");
        sb6.append(result.f425489b);
        sb6.append(", scanImageType: ");
        int i19 = result.f425490c;
        sb6.append(i19);
        sb6.append(", errType: ");
        sb6.append(i17);
        sb6.append(", errCode: ");
        sb6.append(i18);
        sb6.append(", errMsg: ");
        sb6.append(str);
        m2.e("MicroMsg.NewAiImageHandler", sb6.toString(), null);
        g0.INSTANCE.y(1259, ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR);
        this.f425584a.f425591g.d(result, i18, str);
        jn3.n nVar = jn3.q.f281506u.f281512d;
        boolean z16 = true;
        if (nVar != null) {
            nVar.f281496k++;
        }
        com.tencent.mm.plugin.scanner.model.h hVar = result.f425492e;
        if (hVar != null) {
            hVar.f149553e = result.f425493f;
        }
        if (i19 == 1) {
            com.tencent.mm.plugin.scanner.model.i.a(13, hVar);
            return;
        }
        if (i16 == 3) {
            com.tencent.mm.plugin.scanner.model.i.a(23, hVar);
            return;
        }
        if (i16 != 4) {
            return;
        }
        if (i18 != 1003) {
            ArrayList arrayList = result.f425491d;
            if (arrayList != null && !arrayList.isEmpty()) {
                z16 = false;
            }
            if (!z16) {
                return;
            }
        }
        com.tencent.mm.plugin.scanner.model.i.a(43, result.f425492e);
    }

    @Override // ao3.k
    public void c(ao3.l task) {
        kotlin.jvm.internal.o.g(task, "task");
        if (task instanceof ao3.f) {
            ((ao3.f) task).f8275d.f425571f.f425518j.f425494a = System.currentTimeMillis();
        }
    }

    @Override // ao3.g
    public void d(a0 result) {
        int i16;
        z zVar;
        kotlin.jvm.internal.o.g(result, "result");
        StringBuilder sb6 = new StringBuilder("onRetrievalSuccess source: ");
        sb6.append(result.f425488a);
        sb6.append(", session: ");
        long j16 = result.f425489b;
        sb6.append(j16);
        sb6.append(", scanImageType: ");
        int i17 = result.f425490c;
        sb6.append(i17);
        c0 c0Var = null;
        m2.j("MicroMsg.NewAiImageHandler", sb6.toString(), null);
        g0 g0Var = g0.INSTANCE;
        g0Var.y(1259, 252);
        this.f425584a.f425591g.c(result);
        ArrayList arrayList = result.f425491d;
        if (arrayList != null && (zVar = (z) n0.X(arrayList)) != null) {
            c0Var = zVar.f425602d;
        }
        if (c0Var != null) {
            String strValueOf = String.valueOf(j16);
            b0 b0Var = c0Var.f425518j;
            b0Var.getClass();
            kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
            b0Var.f425497d = strValueOf;
            b0Var.f425505l = System.currentTimeMillis() - b0Var.f425496c;
            if (i17 == 1) {
                b0Var.f425498e = 1;
            } else if (i17 == 2) {
                b0Var.f425498e = 2;
            } else if (i17 == 3) {
                b0Var.f425498e = 3;
            }
            b0Var.f425507n = d2.a();
            r4 r4Var = lc5.c.f297475a;
            r4 r4Var2 = lc5.c.f297475a;
            int i18 = r4Var2 != null ? r4Var2.getInt("scan_code_last_frame_cost", 0) : 0;
            b0Var.getClass();
            String str = b0Var.f425497d;
            int i19 = b0Var.f425498e;
            long j17 = b0Var.f425499f;
            long j18 = b0Var.f425500g;
            long j19 = b0Var.f425501h;
            int i26 = b0Var.f425502i;
            long j26 = b0Var.f425503j;
            long j27 = b0Var.f425504k;
            long j28 = b0Var.f425505l;
            i16 = i17;
            int i27 = b0Var.f425506m;
            int i28 = b0Var.f425507n;
            Object[] objArr = new Object[16];
            objArr[0] = 0;
            objArr[1] = str;
            objArr[2] = Integer.valueOf(i19);
            objArr[3] = Long.valueOf(j17);
            objArr[4] = Long.valueOf(j18);
            objArr[5] = Long.valueOf(j19);
            objArr[6] = Integer.valueOf(i26);
            objArr[7] = Long.valueOf(j26);
            objArr[8] = Long.valueOf(j27);
            objArr[9] = Long.valueOf(j28);
            objArr[10] = Integer.valueOf(i27);
            objArr[11] = "";
            objArr[12] = Integer.valueOf(i18);
            objArr[13] = Integer.valueOf(i28);
            objArr[14] = 0;
            objArr[15] = Integer.valueOf(h1.f149582x ? 1 : 2);
            g0Var.c(24129, objArr);
        } else {
            i16 = i17;
        }
        if (i16 == 1) {
            com.tencent.mm.plugin.scanner.model.i.a(19, result.f425492e);
        } else {
            com.tencent.mm.plugin.scanner.model.i.a(34, result.f425492e);
        }
    }

    @Override // ao3.g
    public void e(n request) {
        kotlin.jvm.internal.o.g(request, "request");
        request.f425566f.f425518j.f425496c = System.currentTimeMillis();
    }

    @Override // ao3.m
    public void f(p request) {
        kotlin.jvm.internal.o.g(request, "request");
        request.f425571f.f425518j.f425495b = System.currentTimeMillis();
    }

    @Override // ao3.k
    public void g(ao3.l task) {
        kotlin.jvm.internal.o.g(task, "task");
        m2.j("MicroMsg.NewAiImageHandler", "getProductTask onTaskFinish %d", Integer.valueOf(task.hashCode()));
    }

    @Override // ao3.k
    public void h(ao3.l task) {
        kotlin.jvm.internal.o.g(task, "task");
        if (task instanceof ao3.f) {
            p pVar = ((ao3.f) task).f8275d;
            b0 b0Var = pVar.f425571f.f425518j;
            if (b0Var.f425494a > 0) {
                b0Var.f425503j = System.currentTimeMillis() - pVar.f425571f.f425518j.f425494a;
            }
        }
    }

    @Override // ao3.a
    public void i(d0 d0Var, di5.l addResultCallback) {
        kotlin.jvm.internal.o.g(addResultCallback, "addResultCallback");
        jn3.q.e(new r(d0Var, this.f425584a, addResultCallback));
    }

    @Override // ao3.k
    public void j(ao3.l task) {
        kotlin.jvm.internal.o.g(task, "task");
        if (task instanceof ao3.f) {
            p pVar = ((ao3.f) task).f8275d;
            m2.s("MicroMsg.NewAiImageHandler", "getProductTask onTaskCancel %s", Integer.valueOf(pVar.f425572g));
            if (pVar.f425572g == 1) {
                com.tencent.mm.plugin.scanner.model.i.a(16, pVar.f425571f.f425519k);
            } else {
                com.tencent.mm.plugin.scanner.model.i.a(27, pVar.f425571f.f425519k);
            }
        }
    }

    @Override // ao3.g
    public void k(a0 result, int i16, long j16, int i17, String str) {
        kotlin.jvm.internal.o.g(result, "result");
        StringBuilder sb6 = new StringBuilder("onRetrievalFailed source: ");
        sb6.append(result.f425488a);
        sb6.append(", session: ");
        sb6.append(result.f425489b);
        sb6.append(", scanImageType: ");
        int i18 = result.f425490c;
        sb6.append(i18);
        sb6.append(", errCode: ");
        sb6.append(i17);
        sb6.append(", errMsg: ");
        sb6.append(str);
        m2.e("MicroMsg.NewAiImageHandler", sb6.toString(), null);
        g0.INSTANCE.y(1259, 254);
        this.f425584a.f425591g.a(result, i17, str);
        if (i18 == 1) {
            com.tencent.mm.plugin.scanner.model.i.a(15, result.f425492e);
        } else {
            com.tencent.mm.plugin.scanner.model.i.a(26, result.f425492e);
        }
    }
}
