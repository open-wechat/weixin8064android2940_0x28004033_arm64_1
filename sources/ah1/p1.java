package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3445d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3446e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f3447f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t1 f3448g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(long j16, ArrayList arrayList, boolean z16, t1 t1Var) {
        super(0);
        this.f3445d = j16;
        this.f3446e = arrayList;
        this.f3447f = z16;
        this.f3448g = t1Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("[+] getRoamFileEncKeyAsync taskId = ");
        long j16 = this.f3445d;
        sb6.append(j16);
        sb6.append(", encIds = ");
        ArrayList arrayList = this.f3446e;
        sb6.append(arrayList);
        sb6.append(", createNew = ");
        boolean z16 = this.f3447f;
        sb6.append(z16);
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", sb6.toString(), null);
        o1 o1Var = new o1(j16, z16, this.f3448g);
        if (z16) {
            ug1.d dVar = new ug1.d();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 8246;
            lVar.f66576c = "/cgi-bin/micromsg-bin/chatrecordenckeygen";
            lVar.f66574a = dVar;
            lVar.f66575b = new ug1.e();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            iVar.k(oVarA);
            ma5.g gVarJ = iVar.j();
            gVarJ.K(new m1(o1Var));
            return gVarJ;
        }
        ug1.f fVar = new ug1.f();
        kotlin.jvm.internal.o.d(arrayList);
        fVar.f372786d = new LinkedList(arrayList);
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66577d = 11799;
        lVar2.f66576c = "/cgi-bin/micromsg-bin/chatrecordenckeysget";
        lVar2.f66574a = fVar;
        lVar2.f66575b = new ug1.g();
        com.tencent.mm.modelbase.o oVarA2 = lVar2.a();
        com.tencent.mm.modelbase.i iVar2 = new com.tencent.mm.modelbase.i();
        iVar2.k(oVarA2);
        ma5.g gVarJ2 = iVar2.j();
        gVarJ2.K(new n1(o1Var));
        return gVarJ2;
    }
}
