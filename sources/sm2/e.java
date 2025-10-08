package sm2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dl2.t;
import java.util.HashSet;
import java.util.Iterator;
import wq4.k72;
import wq4.nh2;

/* loaded from: classes2.dex */
public final class e implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f357454d;

    public e(f fVar) {
        this.f357454d = fVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        Object next;
        if (n1Var instanceof p) {
            f fVar = this.f357454d;
            if (fVar.f357459o.contains(n1Var)) {
                HashSet hashSet = fVar.f357459o;
                hashSet.remove(n1Var);
                FinderItem finderItem = fVar.f357455h;
                if (i16 == 0 && i17 == 0) {
                    p pVar = (p) n1Var;
                    com.tencent.mm.protobuf.f fVar2 = pVar.f357493i.f66621b.f66604a;
                    kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPostDraftResponse");
                    FinderObject finderObject = (FinderObject) ((nh2) fVar2).getCustom(1);
                    Iterator<T> it = finderItem.getClipListExt().iterator();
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
                    FinderItem finderItem2 = (FinderItem) next;
                    if (finderItem2 != null) {
                        finderItem2.getFeedObject().setId(finderObject != null ? finderObject.getId() : 0L);
                    }
                    Long lValueOf = Long.valueOf(finderObject != null ? finderObject.getId() : 0L);
                    k72 k72Var = pVar.f357492h;
                    k72Var.set(2, lValueOf);
                    k72Var.set(3, finderObject != null ? finderObject.getObjectNonceId() : null);
                    k72Var.set(4, 0L);
                    t.f214868a.n(finderItem);
                } else {
                    fVar.f357460p = true;
                }
                if (hashSet.isEmpty() && !fVar.f357460p) {
                    fVar.k();
                } else if (hashSet.isEmpty() && fVar.f357460p) {
                    fVar.f357457m = new n(finderItem, 2);
                    fVar.f357458n.countDown();
                }
            }
        }
    }
}
