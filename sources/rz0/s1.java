package rz0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.eh6;
import wq4.fc4;
import wq4.fh6;
import wq4.j34;

/* loaded from: classes7.dex */
public class s1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f351007d;

    /* renamed from: e */
    public final List f351008e;

    /* renamed from: f */
    public final List f351009f;

    /* renamed from: g */
    public final String f351010g = (String) rg0.j1.u().d().l(6, null);

    /* renamed from: i */
    public int f351012i = 0;

    /* renamed from: h */
    public int f351011h = 0;

    /* renamed from: m */
    public final int f351013m = 1;

    public s1(List list, List list2) {
        this.f351008e = list;
        this.f351009f = list2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f351007d = u0Var;
        List list = this.f351009f;
        List list2 = this.f351008e;
        if ((list2 == null || list2.size() == 0) && (list == null || list.size() == 0)) {
            m2.j("MicroMsg.NetSceneUploadMContact", "listMobile or listEmile is null or zero", null);
            return -1;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new eh6();
        lVar.f66575b = new fh6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadmcontact";
        lVar.f66577d = 133;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        eh6 eh6Var = (eh6) oVarA.f66620a.f66594a;
        eh6Var.f398212f = this.f351010g;
        eh6Var.f398210d = nt0.w1.s();
        eh6Var.f398211e = this.f351013m;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        int i16 = 200;
        while (i16 > 0) {
            if (list2 != null && this.f351011h < list2.size()) {
                if (list2.get(this.f351011h) != null) {
                    fc4 fc4Var = new fc4();
                    fc4Var.f398967d = (String) list2.get(this.f351011h);
                    linkedList.add(fc4Var);
                }
                this.f351011h++;
                i16--;
            }
            if (list != null && this.f351012i < list.size()) {
                if (list.get(this.f351012i) != null) {
                    j34 j34Var = new j34();
                    j34Var.f402070d = (String) list.get(this.f351012i);
                    linkedList2.add(j34Var);
                }
                this.f351012i++;
                i16--;
            }
            if (list == null || this.f351012i >= list.size()) {
                if (list2 == null || this.f351011h >= list2.size()) {
                    break;
                }
            }
        }
        eh6Var.f398214h = linkedList;
        eh6Var.f398213g = linkedList.size();
        eh6Var.f398216m = linkedList2;
        eh6Var.f398215i = linkedList2.size();
        if (list != null) {
            list.size();
        }
        if (list2 != null) {
            list2.size();
        }
        eh6Var.f398216m.size();
        eh6Var.f398214h.size();
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 133;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        List list;
        m2.j("MicroMsg.NetSceneUploadMContact", "onSceneEnd: errType = " + i17 + " errCode = " + i18 + " errMsg = " + str, null);
        updateDispatchId(i16);
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneUploadMContact", "onGYNetEnd  errType:" + i17 + " errCode:" + i18, null);
            this.f351007d.onSceneEnd(i17, i18, str, this);
            return;
        }
        eh6 eh6Var = (eh6) ((com.tencent.mm.modelbase.o) v0Var).f66620a.f66594a;
        LinkedList linkedList = eh6Var.f398216m;
        ArrayList arrayList = new ArrayList();
        if (linkedList == null || linkedList.size() == 0) {
            m2.j("MicroMsg.NetSceneUploadMContact", "the req emai list is empty", null);
        } else {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(((j34) it.next()).f402070d);
            }
        }
        p0.k(arrayList);
        LinkedList linkedList2 = eh6Var.f398214h;
        ArrayList arrayList2 = new ArrayList();
        if (linkedList2 == null || linkedList2.size() == 0) {
            m2.j("MicroMsg.NetSceneUploadMContact", "the req mobile list is empty", null);
        } else {
            Iterator it5 = linkedList2.iterator();
            while (it5.hasNext()) {
                arrayList2.add(rj.k.g(qo4.b.a(((fc4) it5.next()).f398967d).getBytes()));
            }
        }
        p0.k(arrayList2);
        List list2 = this.f351009f;
        if ((list2 == null || this.f351012i >= list2.size()) && ((list = this.f351008e) == null || this.f351011h >= list.size())) {
            this.f351007d.onSceneEnd(i17, i18, str, this);
        } else if (doScene(dispatcher(), this.f351007d) < 0) {
            this.f351007d.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 10;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        eh6 eh6Var = (eh6) ((com.tencent.mm.modelbase.o) v0Var).f66620a.f66594a;
        int size = eh6Var.f398216m.size() + eh6Var.f398214h.size();
        com.tencent.mm.modelbase.p1 p1Var = com.tencent.mm.modelbase.p1.EFailed;
        if (size == 0 || size > 200) {
            m2.e("MicroMsg.NetSceneUploadMContact", "security checked failed : exceed max send count", null);
            return p1Var;
        }
        String str = eh6Var.f398212f;
        if (str == null || str.length() <= 0) {
            m2.e("MicroMsg.NetSceneUploadMContact", "security checked failed : moblie null", null);
            return p1Var;
        }
        String str2 = eh6Var.f398210d;
        if (str2 != null && str2.length() > 0) {
            return com.tencent.mm.modelbase.p1.EOk;
        }
        m2.e("MicroMsg.NetSceneUploadMContact", "security checked failed : username null", null);
        return p1Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean uniqueInNetsceneQueue() {
        return true;
    }
}
