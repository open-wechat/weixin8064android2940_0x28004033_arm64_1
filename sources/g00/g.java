package g00;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.model.app.a3;
import com.tencent.mm.pluginsdk.model.app.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import cs.q0;
import hs.a0;
import hs.y;
import hu0.g2;
import hu0.m0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import jp1.t;
import kotlin.jvm.internal.o;
import oh5.f0;
import ph5.h0;
import r53.i3;
import rg0.j1;
import s53.d0;
import sn0.g0;
import vr.w1;
import vr.x1;
import we3.x;

/* loaded from: classes7.dex */
public final class g {

    /* renamed from: a */
    public h00.b f234494a;

    /* renamed from: b */
    public g2 f234495b;

    /* renamed from: c */
    public String f234496c;

    /* renamed from: d */
    public com.tencent.mm.pluginsdk.model.app.d f234497d;

    /* renamed from: e */
    public i8 f234498e;

    /* renamed from: f */
    public String f234499f;

    /* renamed from: g */
    public String f234500g;

    /* renamed from: h */
    public boolean f234501h;

    /* renamed from: i */
    public boolean f234502i;

    /* renamed from: j */
    public final ArrayList f234503j;

    /* renamed from: k */
    public m0 f234504k;

    /* renamed from: l */
    public WeakReference f234505l;

    public g(h00.b downloadFromScene) {
        o.g(downloadFromScene, "downloadFromScene");
        this.f234494a = downloadFromScene;
        this.f234499f = "";
        this.f234500g = "";
        this.f234503j = new ArrayList();
        this.f234495b = new c(this);
    }

    public final void a(i00.a aVar) {
        if (aVar != null) {
            ArrayList arrayList = this.f234503j;
            boolean z16 = false;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (o.b(((WeakReference) it.next()).get(), aVar)) {
                        z16 = true;
                        break;
                    }
                }
            }
            if (z16) {
                m2.j("MicroMsg.FileMsgDownloadHelper", "callback: isExist", null);
            } else {
                arrayList.add(new WeakReference(aVar));
            }
        }
    }

    public final void b(int i16, int i17, String str) {
        String str2;
        m2.j("MicroMsg.FileMsgDownloadHelper", "callbackSceneEnd: errType:" + i16 + " errCode:" + i17 + " errMsg:" + str, null);
        if (this.f234497d == null) {
            return;
        }
        boolean z16 = true;
        if (!(i16 == 0 && i17 == 0)) {
            i8 i8Var = this.f234498e;
            if (i8Var != null) {
                ((x) ((t) n0.c(t.class))).aa(false, String.valueOf(i8Var.getMsgId()), i8Var.P0(), false, false, i8Var.V0());
            }
            g(i16, i17, str, null);
            return;
        }
        i8 i8Var2 = this.f234498e;
        if (i8Var2 != null) {
            ((x) ((t) n0.c(t.class))).aa(false, String.valueOf(i8Var2.getMsgId()), i8Var2.P0(), true, false, i8Var2.V0());
        }
        d();
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f234497d;
        if (dVar != null && (str2 = dVar.field_fileFullPath) != null) {
            if (!(!x8.K0(str2))) {
                str2 = null;
            }
            if (str2 != null) {
                ((at1.a) ((mx.e) n0.c(mx.e.class))).Ca(str2, 6, null, null);
            }
        }
        StringBuilder sb6 = new StringBuilder("notifyDownloadSucceed, fileDownloadCallbacks.size: ");
        ArrayList arrayList = this.f234503j;
        sb6.append(arrayList.size());
        m2.j("MicroMsg.FileMsgDownloadHelper", sb6.toString(), null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i00.a aVar = (i00.a) ((WeakReference) it.next()).get();
            if (aVar != null) {
                aVar.f();
            }
        }
        i8 i8Var3 = this.f234498e;
        if (i8Var3 != null) {
            com.tencent.mm.pluginsdk.model.app.d dVar2 = this.f234497d;
            String strO = w6.o(dVar2 != null ? dVar2.field_fileFullPath : null);
            if (strO != null && strO.length() != 0) {
                z16 = false;
            }
            if (z16) {
                m2.e("MicroMsg.FileMsgDownloadHelper", "reportDownloadSucceed " + i8Var3.getMsgId() + ", " + i8Var3.V0() + ", " + i8Var3.P0() + ", ext is empty", null);
            } else {
                m2.j("MicroMsg.FileMsgDownloadHelper", "reportDownloadSucceed " + i8Var3.getMsgId() + ", " + i8Var3.V0() + ", " + i8Var3.P0() + ", downloadFromScene: " + this.f234494a.f257194d, null);
                x1 x1Var = (x1) n0.c(x1.class);
                o.d(strO);
                ((a3) x1Var).da(i8Var3, strO, this.f234494a.f257194d, "");
            }
        }
        h0.A(arrayList, f.f234493d);
    }

    public final void c(i00.b bVar) {
        if (bVar != null) {
            this.f234505l = new WeakReference(bVar);
        }
        this.f234504k = new a(this);
        xv.x xVar = (xv.x) n0.c(xv.x.class);
        String str = this.f234496c;
        if (str == null) {
            str = "";
        }
        ((wv.f) xVar).aa(str, new WeakReference(this.f234504k));
        d();
    }

    public final void d() {
        i8 i8Var = this.f234498e;
        if (i8Var != null) {
            ((x2) ((w1) n0.c(w1.class))).getClass();
            ep4.h.f223017a.a(i8Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x01df A[PHI: r17
  0x01df: PHI (r17v8 oh5.f0) = (r17v3 oh5.f0), (r17v3 oh5.f0), (r17v9 oh5.f0) binds: [B:331:0x046b, B:339:0x047a, B:230:0x01d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x046d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(com.tencent.mm.storage.i8 r32, java.lang.String r33, i00.a r34, kotlin.coroutines.Continuation r35) {
        /*
            Method dump skipped, instructions count: 1201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g00.g.e(com.tencent.mm.storage.i8, java.lang.String, i00.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void f(com.tencent.mm.pluginsdk.model.app.d dVar) {
        dVar.field_status = 198L;
        ((com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa()).update(dVar, new String[0]);
        i8 i8VarN = g0.U0.n(dVar.field_msgInfoTalker, dVar.field_msgInfoId);
        if (i8VarN != null) {
            ((gs.e) ((y) n0.c(y.class))).Ma(i8VarN, dVar, 4, false);
            ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8VarN.getMsgId(), i8VarN, true);
        }
        b(3, -5103087, "filename too long");
    }

    public final void g(int i16, int i17, String str, h00.d dVar) {
        f0 f0Var;
        hu0.j1 j1Var;
        dm.g gVar;
        hu0.j1 j1Var2;
        dm.g gVar2;
        hu0.j1 j1Var3;
        dm.g gVar3;
        StringBuilder sb6 = new StringBuilder("notifyDownloadFailed, fileDownloadCallbacks.size: ");
        ArrayList arrayList = this.f234503j;
        sb6.append(arrayList.size());
        m2.j("MicroMsg.FileMsgDownloadHelper", sb6.toString(), null);
        boolean z16 = true;
        if (!((dVar == null || (j1Var3 = dVar.f257204b) == null || (gVar3 = j1Var3.f264998f) == null || gVar3.field_retCode != -5103059) ? false : true)) {
            if (!((dVar == null || (j1Var2 = dVar.f257204b) == null || (gVar2 = j1Var2.f264998f) == null || gVar2.field_retCode != -5103017) ? false : true)) {
                z16 = false;
            }
        }
        if (dVar != null && (j1Var = dVar.f257204b) != null && (gVar = j1Var.f264998f) != null) {
            i17 = gVar.field_retCode;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i00.a aVar = (i00.a) ((WeakReference) it.next()).get();
            if (aVar != null) {
                aVar.b(i16, i17, str, z16);
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var != null) {
                arrayList2.add(f0Var);
            }
        }
        h0.A(arrayList, f.f234493d);
    }

    public final void h(long j16, long j17) {
        StringBuilder sb6 = new StringBuilder("notifyProcessUpdate, fileDownloadCallbacks.size: ");
        ArrayList arrayList = this.f234503j;
        sb6.append(arrayList.size());
        m2.j("MicroMsg.FileMsgDownloadHelper", sb6.toString(), null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i00.a aVar = (i00.a) ((WeakReference) it.next()).get();
            if (aVar != null) {
                aVar.a(j16, j17);
            }
        }
        h0.A(arrayList, f.f234493d);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(com.tencent.mm.storage.i8 r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof g00.d
            if (r0 == 0) goto L13
            r0 = r6
            g00.d r0 = (g00.d) r0
            int r1 = r0.f234491f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f234491f = r1
            goto L18
        L13:
            g00.d r0 = new g00.d
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f234489d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f234491f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r4.f234501h
            if (r6 == 0) goto L39
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L39:
            java.lang.Class<hs.a0> r6 = hs.a0.class
            bv4.m r6 = bv4.n0.c(r6)
            hs.a0 r6 = (hs.a0) r6
            r0.f234491f = r3
            ww.h r6 = (ww.h) r6
            java.lang.Object r6 = r6.Ma(r5, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            ns.a r6 = (ns.a) r6
            boolean r5 = r6.f313964a
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: g00.g.i(com.tencent.mm.storage.i8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String j(String str) {
        if (w6.k(str)) {
            a0 a0Var = (a0) n0.c(a0.class);
            String strR = w6.r(str);
            o.f(strR, "getNameWithoutExt(...)");
            String strO = w6.o(str);
            o.f(strO, "getFileExt(...)");
            str = ((ww.h) a0Var).Ka(strR, strO);
            com.tencent.mm.pluginsdk.model.app.d dVar = this.f234497d;
            if (dVar != null) {
                dVar.field_fileFullPath = str;
            }
        }
        return str;
    }

    public final void k(com.tencent.mm.pluginsdk.model.app.d dVar, long j16) {
        dVar.field_status = 199L;
        dVar.field_offset = j16;
        dVar.field_totalLen = j16;
        ((com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa()).update(dVar, new String[0]);
    }

    public final void l(com.tencent.mm.pluginsdk.model.app.d dVar) {
        i8 i8VarN = g0.U0.n(dVar.field_msgInfoTalker, dVar.field_msgInfoId);
        if (i8VarN != null) {
            if (i8VarN.S0() == 5) {
                i8VarN.C1(3);
                ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8VarN.getMsgId(), i8VarN, true);
            } else {
                ((u1) ((i3) j1.s(i3.class))).Ka().e0(new d0(i8VarN.V0(), "update", i8VarN, 0));
            }
        }
        b(0, 0, "");
    }
}
