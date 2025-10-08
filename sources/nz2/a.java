package nz2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.h3;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kz2.r;
import wq4.t3;
import wq4.u3;
import wq4.yu3;
import yy0.k;

/* loaded from: classes.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public final o f315581d;

    /* renamed from: e */
    public u0 f315582e;

    /* renamed from: f */
    public final LinkedList f315583f;

    /* renamed from: g */
    public final LinkedList f315584g;

    public a(String str) {
        LinkedList linkedList = new LinkedList();
        this.f315583f = linkedList;
        this.f315584g = new LinkedList();
        l lVar = new l();
        lVar.f66574a = new t3();
        lVar.f66575b = new u3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/addcontactlabel";
        lVar.f66577d = g61.c.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f315581d = lVar.a();
        if (x8.K0(str)) {
            return;
        }
        yu3 yu3Var = new yu3();
        yu3Var.f415538d = str;
        linkedList.add(yu3Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f315582e = u0Var;
        o oVar = this.f315581d;
        t3 t3Var = (t3) oVar.f66620a.f66594a;
        LinkedList linkedList = this.f315583f;
        if (linkedList == null || linkedList.size() <= 0) {
            m2.e("MicroMsg.Label.NetSceneAddContactLabel", "cpan[doScene] label list is null.", null);
            u0Var.onSceneEnd(3, -1, "[doScene]empty contact list.", this);
            return 0;
        }
        t3Var.f410431e = linkedList;
        t3Var.f410430d = linkedList.size();
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return g61.c.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u3 u3Var = (u3) this.f315581d.f66621b.f66604a;
        if (u3Var != null) {
            LinkedList linkedList = u3Var.f411271e;
            LinkedList linkedList2 = this.f315584g;
            linkedList2.clear();
            linkedList2.addAll(linkedList);
            ArrayList arrayList = new ArrayList();
            int size = linkedList.size();
            for (int i19 = 0; i19 < size; i19++) {
                yu3 yu3Var = (yu3) linkedList.get(i19);
                h3 h3Var = new h3();
                h3Var.field_labelID = yu3Var.f415539e;
                String str2 = yu3Var.f415538d;
                h3Var.field_labelName = str2;
                h3Var.field_labelPYFull = k.a(str2);
                h3Var.field_labelPYShort = k.b(yu3Var.f415538d);
                h3Var.field_isTemporary = false;
                arrayList.add(h3Var);
            }
            r.aa().d1(arrayList);
            r.aa().D2(arrayList);
        }
        this.f315582e.onSceneEnd(i17, i18, str, this);
    }

    public a(List list) {
        this.f315583f = new LinkedList();
        this.f315584g = new LinkedList();
        l lVar = new l();
        lVar.f66574a = new t3();
        lVar.f66575b = new u3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/addcontactlabel";
        lVar.f66577d = g61.c.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f315581d = lVar.a();
        if (list == null || list.size() <= 0) {
            return;
        }
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            yu3 yu3Var = new yu3();
            yu3Var.f415538d = (String) list.get(i16);
            this.f315583f.add(yu3Var);
        }
    }
}
