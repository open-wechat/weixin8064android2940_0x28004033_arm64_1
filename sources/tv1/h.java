package tv1;

import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.exdevice.model.l3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.dv2;
import wq4.y3;
import wq4.z3;

/* loaded from: classes7.dex */
public class h extends lv1.a {

    /* renamed from: f */
    public final List f367162f;

    /* renamed from: g */
    public ArrayList f367163g;

    /* renamed from: h */
    public final WeakReference f367164h;

    public h(List list, lv1.b bVar) {
        this.f367162f = list;
        this.f367164h = new WeakReference(bVar);
    }

    @Override // lv1.a
    public com.tencent.mm.protobuf.f L() {
        return new y3();
    }

    @Override // lv1.a
    public com.tencent.mm.protobuf.f M() {
        return new z3();
    }

    @Override // lv1.a
    public void N(com.tencent.mm.protobuf.f fVar) {
        y3 y3Var = (y3) fVar;
        Iterator it = this.f367162f.iterator();
        while (it.hasNext()) {
            y3Var.f414865d.add((String) it.next());
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1777;
    }

    @Override // lv1.a
    public String getUri() {
        return "/cgi-bin/mmoc-bin/hardware/addfollow";
    }

    @Override // lv1.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        lv1.b bVar;
        if (i17 == 0 && i18 == 0) {
            z3 z3Var = (z3) K();
            this.f367163g = new ArrayList();
            LinkedList linkedList = z3Var.f415716d;
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    dv2 dv2Var = (dv2) it.next();
                    int i19 = dv2Var.f397673d;
                    this.f367163g.add(dv2Var);
                }
                this.f367163g.toString();
                z3Var.f415716d.size();
            }
            wv1.a aVarSa = l3.sa();
            ArrayList arrayList = this.f367163g;
            aVarSa.getClass();
            if (arrayList != null) {
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    dv2 dv2Var2 = (dv2) it5.next();
                    vv1.c cVar = new vv1.c();
                    cVar.field_rankID = "hardcode_rank_id";
                    cVar.field_step = dv2Var2.f397675f;
                    cVar.field_username = dv2Var2.f397674e;
                    cVar.field_appusername = "hardcode_app_name";
                    aVarSa.S0(cVar);
                }
            }
        }
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        WeakReference weakReference = this.f367164h;
        if (weakReference == null || (bVar = (lv1.b) weakReference.get()) == null) {
            return;
        }
        bVar.a(i17, i18, str, this);
    }
}
