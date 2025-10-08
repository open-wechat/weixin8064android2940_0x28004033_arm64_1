package rb2;

import g32.i4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.kd;
import wq4.ks2;
import wq4.ls2;
import wq4.oh5;

/* loaded from: classes.dex */
public final class l2 extends y {

    /* renamed from: u */
    public final JSONObject f344006u;

    /* renamed from: v */
    public final ks2 f344007v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(ArrayList arrayList, long j16, long j17, long j18, String userName, k2 k2Var, int i16, kotlin.jvm.internal.i iVar) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f344006u = new JSONObject();
        ks2 ks2Var = new ks2();
        this.f344007v = ks2Var;
        ks2Var.set(1, i4.f235504a.b(5891, this.f338750n));
        LinkedList linkedList = new LinkedList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                linkedList.add((String) it.next());
            }
        }
        this.f344007v.set(2, linkedList);
        this.f344007v.set(4, Long.valueOf(j17));
        this.f344007v.set(5, Long.valueOf(j18));
        this.f344007v.set(6, userName);
        this.f344007v.set(3, Long.valueOf(j16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = this.f344007v;
        ls2 ls2Var = new ls2();
        ls2Var.set(0, new kd());
        kd kdVar = (kd) ls2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ls2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderupdatelivesonglist";
        lVar.f66577d = 5891;
        k(lVar.a());
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f344006u;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ls2 resp = (ls2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderUpdateLiveSongList", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
