package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.ni2;
import wq4.r11;
import wq4.rq0;
import wq4.s11;

/* loaded from: classes2.dex */
public final class m5 extends qp2.w {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235561g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235562h;

    /* renamed from: i, reason: collision with root package name */
    public final String f235563i;

    /* renamed from: m, reason: collision with root package name */
    public List f235564m;

    /* renamed from: n, reason: collision with root package name */
    public final int f235565n;

    /* renamed from: o, reason: collision with root package name */
    public final String f235566o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f235567p;

    /* renamed from: q, reason: collision with root package name */
    public final int f235568q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(long j16, com.tencent.mm.protobuf.g gVar, int i16, String targetUsername, al2 al2Var, int i17, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        super(al2Var);
        i16 = (i18 & 4) != 0 ? 0 : i16;
        targetUsername = (i18 & 8) != 0 ? "" : targetUsername;
        i17 = (i18 & 32) != 0 ? 0 : i17;
        z16 = (i18 & 64) != 0 ? true : z16;
        kotlin.jvm.internal.o.g(targetUsername, "targetUsername");
        this.f235563i = "Finder.NetSceneFinderGetLikedList";
        this.f235566o = "";
        this.f235567p = true;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3965;
        this.f235565n = i16;
        this.f235566o = targetUsername;
        this.f235567p = z16;
        r11 r11Var = new r11();
        r11Var.set(1, Long.valueOf(j16));
        r11Var.set(3, gVar);
        r11Var.set(2, np2.c.f(al2Var));
        if (!kotlin.jvm.internal.o.b(targetUsername, nt0.w1.s())) {
            r11Var.set(5, targetUsername);
        }
        r11Var.set(6, Integer.valueOf(i17));
        i4 i4Var = i4.f235504a;
        r11Var.set(7, i4Var.m());
        this.f235568q = i17;
        r11Var.set(4, i4Var.b(3965, al2Var));
        lVar.f66574a = r11Var;
        lVar.f66577d = 3965;
        lVar.f66575b = new s11();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetlikedlist";
        this.f235561g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetLikedList", "NetSceneFinderGetLikedList init: " + j16 + ' ' + r11Var.getString(2) + "\uff0c targetUsername\uff1a" + targetUsername, null);
    }

    @Override // qp2.w, qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        super.N(i16, i17, i18, str, v0Var, bArr);
        String str2 = this.f235563i;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.modelbase.o oVar = this.f235561g;
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListResponse");
            kotlin.jvm.internal.o.f(((s11) fVar).getList(1), "getLiked_list(...)");
            com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListResponse");
            s11 s11Var = (s11) fVar2;
            zi2.a aVar = zi2.a.f445003a;
            ni2 ni2Var = (ni2) s11Var.getCustom(8);
            LinkedList list = s11Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getLiked_list(...)");
            aVar.b(ni2Var, list, 3965);
            LinkedList list2 = s11Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getLiked_list(...)");
            boolean z16 = false;
            if (list2.size() > 0) {
                Object obj = list2.get(0);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                com.tencent.mm.sdk.platformtools.m2.j(str2, "onGYNetEnd list:" + list2.size() + " firstItem:" + ah0.b0.g((FinderObject) obj), null);
            }
            StringBuilder sb6 = new StringBuilder("onGYNetEnd list:");
            sb6.append(list2.size());
            sb6.append(", continueFlag:");
            sb6.append(s11Var.getInteger(3));
            sb6.append(", maxId:");
            FinderObject finderObject = (FinderObject) ph5.n0.i0(list2);
            sb6.append(finderObject != null ? Long.valueOf(finderObject.getDisplayId()) : null);
            sb6.append(' ');
            com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
            if (this.f235565n != 2 && x8.K0(this.f235566o)) {
                z16 = true;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (j42.i0.x((FinderObject) obj2)) {
                    arrayList.add(obj2);
                }
            }
            dl2.s sVar = dl2.t.f214868a;
            List listJ = sVar.j(arrayList, 4, this.f338769d);
            this.f235564m = listJ;
            if (z16 && this.f235568q != 1 && this.f235567p) {
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(listJ, 10));
                Iterator it = ((ArrayList) listJ).iterator();
                while (it.hasNext()) {
                    arrayList2.add(dl2.t.f214868a.p((FinderItem) it.next()));
                }
                sVar.m(arrayList2, 4, "", z16);
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235562h;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // qp2.w
    public List O(com.tencent.mm.network.v0 v0Var) {
        com.tencent.mm.protobuf.f fVar = this.f235561g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListResponse");
        LinkedList list = ((s11) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getLiked_list(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(o30.b(FinderItem.Companion, (FinderObject) it.next(), 0, 2, null));
        }
        return arrayList;
    }

    @Override // qp2.w
    public long P() {
        com.tencent.mm.protobuf.f fVar = this.f235561g.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListRequest");
        rq0 rq0Var = (rq0) ((r11) fVar).getCustom(4);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235562h = u0Var;
        return dispatch(sVar, this.f235561g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3965;
    }
}
