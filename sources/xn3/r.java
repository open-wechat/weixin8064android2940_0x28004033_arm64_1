package xn3;

import com.tencent.mm.plugin.scanner.model.ScanProductInfo;
import com.tencent.mm.plugin.scanner.model.i1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class r implements i1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f425581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f425582e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f425583f;

    public r(d0 d0Var, w wVar, di5.l lVar) {
        this.f425581d = d0Var;
        this.f425582e = wVar;
        this.f425583f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zContains;
        d0 d0Var = this.f425581d;
        c0 c0VarA = d0Var != null ? d0Var.a() : null;
        ScanProductInfo scanProductInfo = c0VarA != null ? c0VarA.f425509a : null;
        StringBuilder sb6 = new StringBuilder("onAddScanProductResultForFullImage source: ");
        sb6.append(d0Var != null ? Integer.valueOf(d0Var.f425522a) : null);
        sb6.append(", session: ");
        sb6.append(d0Var != null ? Long.valueOf(d0Var.f425523b) : null);
        sb6.append(", trackId: ");
        sb6.append(scanProductInfo != null ? Integer.valueOf(scanProductInfo.getId()) : null);
        sb6.append(", detectByServer: ");
        sb6.append(c0VarA != null ? Boolean.valueOf(c0VarA.f425510b) : null);
        sb6.append(", scanProductInfo: %s");
        String string = sb6.toString();
        Object[] objArr = new Object[1];
        objArr[0] = scanProductInfo != null ? Integer.valueOf(scanProductInfo.hashCode()) : null;
        m2.j("MicroMsg.NewAiImageHandler", string, objArr);
        di5.l lVar = this.f425583f;
        if (scanProductInfo == null) {
            jn3.n nVar = jn3.q.f281506u.f281512d;
            if (nVar != null) {
                nVar.f281496k++;
            }
            lVar.invoke(Boolean.FALSE);
            return;
        }
        jn3.n nVar2 = jn3.q.f281506u.f281512d;
        if (nVar2 != null) {
            int i16 = nVar2.f281497l;
            if (!(i16 > 0)) {
                nVar2.f281498m = nVar2.f281495j;
            }
            nVar2.f281497l = i16 + 1;
        }
        int id6 = scanProductInfo.getId();
        w wVar = this.f425582e;
        o oVarF = wVar.f();
        synchronized (oVarF.f425570c) {
            zContains = oVarF.f425570c.contains(Integer.valueOf(id6));
        }
        if (zContains) {
            lVar.invoke(Boolean.FALSE);
            return;
        }
        wVar.d(scanProductInfo.getId());
        boolean zB = wVar.f425591g.b(d0Var);
        if (zB) {
            c0 c0VarA2 = d0Var.a();
            com.tencent.mm.plugin.scanner.model.i.a(2, c0VarA2 != null ? c0VarA2.f425519k : null);
        }
        if (zB) {
            wVar.d(scanProductInfo.getId());
            lVar.invoke(Boolean.TRUE);
        } else {
            m2.s("MicroMsg.NewAiImageHandler", "onAddScanProductResultForFullImage addScanProduct failed", null);
            lVar.invoke(Boolean.FALSE);
        }
    }
}
