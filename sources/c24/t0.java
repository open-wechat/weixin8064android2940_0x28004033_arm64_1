package c24;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j1 f19237d;

    /* renamed from: e */
    public final /* synthetic */ int f19238e;

    /* renamed from: f */
    public final /* synthetic */ int f19239f;

    public t0(j1 j1Var, int i16, int i17) {
        this.f19237d = j1Var;
        this.f19238e = i16;
        this.f19239f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j1 j1Var = this.f19237d;
        int i16 = this.f19238e;
        j1Var.f19179p = i16;
        int i17 = this.f19239f;
        j1Var.f19180q = i17;
        Object obj = ((ArrayList) j1Var.f19175i.get(i16)).get(i17);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        z14.f fVar = (z14.f) obj;
        v14.v vVar = v14.w.f377876t;
        e24.j jVarR0 = vVar.i().R0(fVar.f441069e.f441075a);
        e24.l lVarI = vVar.i();
        StringBuilder sb6 = new StringBuilder();
        z14.h hVar = fVar.f441069e;
        sb6.append(hVar.f441075a);
        sb6.append('_');
        sb6.append(hVar.f441077c);
        String localId = sb6.toString();
        kotlin.jvm.internal.o.g(localId, "localId");
        lVarI.f218066i.add(localId);
        if (jVarR0 != null) {
            StringBuilder sb7 = new StringBuilder("LogStory: deleteItem2 storyinfo ");
            sb7.append(fVar);
            sb7.append(" deleteItemRow ");
            sb7.append(j1Var.f19179p);
            sb7.append(" deleteItemCol ");
            sb7.append(j1Var.f19180q);
            sb7.append(" localid ");
            int i18 = hVar.f441075a;
            sb7.append(i18);
            sb7.append(' ');
            sb7.append(jVarR0.field_storyID);
            m2.j(j1Var.f19174h, sb7.toString(), null);
            long j16 = jVarR0.field_storyID;
            if (j16 == 0) {
                v14.e0.f377849a.a(i18);
                ah0.v.V(new w0(true, j1Var));
            } else if (j1Var.f19179p != -1 && j1Var.f19180q != -1) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                arrayList.add(new w14.p(j16, 1));
                arrayList2.add(Integer.valueOf(i18));
                rg0.j1.n().f345592b.g(new w14.e(arrayList, arrayList2));
            }
        }
        if (hVar.a()) {
            vVar.l().post(new s0(j1Var, fVar));
        }
    }
}
