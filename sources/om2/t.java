package om2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;
import wq4.k72;
import wq4.nh2;

/* loaded from: classes2.dex */
public final class t implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f321003d;

    public t(u uVar) {
        this.f321003d = uVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        Object next;
        if (n1Var instanceof sm2.p) {
            u uVar = this.f321003d;
            if (uVar.f321009p.contains(n1Var)) {
                m2.j(uVar.f321005i, "clip cgi errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                HashSet hashSet = uVar.f321009p;
                hashSet.remove(n1Var);
                e30 e30Var = uVar.f321004h;
                if (i16 == 0 && i17 == 0) {
                    sm2.p pVar = (sm2.p) n1Var;
                    com.tencent.mm.protobuf.f fVar = pVar.f357493i.f66621b.f66604a;
                    kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPostDraftResponse");
                    FinderObject finderObject = (FinderObject) ((nh2) fVar).getCustom(1);
                    Iterator<T> it = uVar.f321006m.getClipListExt().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (kotlin.jvm.internal.o.b(((FinderItem) next).getObjectNonceId(), pVar.f357491g.getObjectNonceId())) {
                                break;
                            }
                        }
                    }
                    FinderItem finderItem = (FinderItem) next;
                    if (finderItem != null) {
                        finderItem.getFeedObject().setId(finderObject != null ? finderObject.getId() : 0L);
                    }
                    Long lValueOf = Long.valueOf(finderObject != null ? finderObject.getId() : 0L);
                    k72 k72Var = pVar.f357492h;
                    k72Var.set(2, lValueOf);
                    k72Var.set(3, finderObject != null ? finderObject.getObjectNonceId() : null);
                    k72Var.set(4, 0L);
                    dl2.n.f214857a.b(e30Var);
                } else {
                    uVar.f321010q = true;
                }
                if (hashSet.isEmpty() && !uVar.f321010q) {
                    uVar.k();
                } else if (hashSet.isEmpty() && uVar.f321010q) {
                    uVar.f321007n = new c(e30Var, 2);
                    uVar.f321008o.countDown();
                }
            }
        }
    }
}
